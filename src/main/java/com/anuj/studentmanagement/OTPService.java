package com.anuj.studentmanagement;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * In-memory one-time passwords for the demo password-recovery flow.
 * Each OTP is six digits, expires after five minutes, can be used
 * once, and is discarded after five failed attempts.
 */
public class OTPService {

    private static final SecureRandom random = new SecureRandom();

    static final int MAX_ATTEMPTS = 5;
    static final long OTP_VALIDITY_SECONDS = 300;

    private static class OTPData {
        final String otp;
        final Instant expiry;
        int attempts;

        OTPData(String otp, Instant expiry) {
            this.otp = otp;
            this.expiry = expiry;
            this.attempts = 0;
        }
    }

    private static final Map<String, OTPData> otpStorage = new HashMap<>();

    public static synchronized String generateOTP(String email) {
        return generateOTP(email, Instant.now(), OTP_VALIDITY_SECONDS);
    }

    /** Package-private so tests can control the clock. */
    static synchronized String generateOTP(
            String email, Instant now, long validitySeconds) {

        String otp = String.format("%06d", random.nextInt(1_000_000));

        otpStorage.put(Validation.normalizeEmail(email),
                new OTPData(otp, now.plusSeconds(validitySeconds)));

        return otp;
    }

    public static synchronized boolean verifyOTP(
            String email, String enteredOTP) {
        return verifyOTP(email, enteredOTP, Instant.now());
    }

    /** Package-private so tests can control the clock. */
    static synchronized boolean verifyOTP(
            String email, String enteredOTP, Instant now) {

        String key = keyOrNull(email);
        if (key == null || enteredOTP == null) {
            return false;
        }

        OTPData data = otpStorage.get(key);
        if (data == null) {
            return false;
        }

        if (now.isAfter(data.expiry) || data.attempts >= MAX_ATTEMPTS) {
            otpStorage.remove(key);
            return false;
        }

        if (MessageDigest.isEqual(
                data.otp.getBytes(StandardCharsets.UTF_8),
                enteredOTP.trim().getBytes(StandardCharsets.UTF_8))) {
            otpStorage.remove(key);
            return true;
        }

        data.attempts++;
        if (data.attempts >= MAX_ATTEMPTS) {
            otpStorage.remove(key);
        }
        return false;
    }

    public static synchronized boolean isOTPActive(String email) {
        return isOTPActive(email, Instant.now());
    }

    /** Package-private so tests can control the clock. */
    static synchronized boolean isOTPActive(String email, Instant now) {
        String key = keyOrNull(email);
        if (key == null) {
            return false;
        }

        OTPData data = otpStorage.get(key);
        if (data == null) {
            return false;
        }

        if (now.isAfter(data.expiry)) {
            otpStorage.remove(key);
            return false;
        }
        return true;
    }

    /** Emails are stored normalised so case and spacing do not matter. */
    private static String keyOrNull(String email) {
        try {
            return Validation.normalizeEmail(email);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}

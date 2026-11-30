package com.anuj.studentmanagement;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class OTPService {

    private static final SecureRandom random = new SecureRandom();

    private static final int MAX_ATTEMPTS = 5;
    private static final long OTP_VALIDITY_SECONDS = 300;

    private static class OTPData {
        String otp;
        Instant expiry;
        int attempts;

        OTPData(String otp) {
            this.otp = otp;
            this.expiry = Instant.now().plusSeconds(
                    OTP_VALIDITY_SECONDS);
            this.attempts = 0;
        }
    }

    private static final Map<String, OTPData> otpStorage =
            new HashMap<>();

    public static synchronized String generateOTP(String email) {

        String otp = String.format("%06d",
                random.nextInt(1000000));

        otpStorage.put(email, new OTPData(otp));

        return otp;
    }

    public static synchronized boolean verifyOTP(
            String email, String enteredOTP) {

        OTPData data = otpStorage.get(email);

        if (data == null) {
            return false;
        }

        // Check expiry
        if (Instant.now().isAfter(data.expiry)) {
            otpStorage.remove(email);
            return false;
        }

        // Check maximum attempts
        if (data.attempts >= MAX_ATTEMPTS) {
            otpStorage.remove(email);
            return false;
        }

        // Verify OTP
        if (data.otp.equals(enteredOTP)) {
            otpStorage.remove(email);
            return true;
        }

        // Increase failed attempts
        data.attempts++;

        if (data.attempts >= MAX_ATTEMPTS) {
            otpStorage.remove(email);
        }

        return false;
    }

    public static synchronized boolean isOTPActive(String email) {

        OTPData data = otpStorage.get(email);

        if (data == null) {
            return false;
        }

        if (Instant.now().isAfter(data.expiry)) {
            otpStorage.remove(email);
            return false;
        }

        return true;
    }
}

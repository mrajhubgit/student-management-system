package com.anuj.studentmanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class OTPServiceTest {

    @Test
    void generatedOtpIsSixDigitsAndWorksOnce() {
        String otp = OTPService.generateOTP("once@example.com");

        assertEquals(6, otp.length());
        assertTrue(otp.chars().allMatch(Character::isDigit));
        assertTrue(OTPService.isOTPActive("once@example.com"));

        assertTrue(OTPService.verifyOTP("once@example.com", otp));
        // A used OTP cannot be replayed.
        assertFalse(OTPService.verifyOTP("once@example.com", otp));
        assertFalse(OTPService.isOTPActive("once@example.com"));
    }

    @Test
    void emailMatchingIgnoresCaseAndSpacing() {
        String otp = OTPService.generateOTP("MixedCase@Example.com");

        assertTrue(OTPService.verifyOTP("  mixedcase@example.COM ", otp));
    }

    @Test
    void otpExpiresAfterValidityWindow() {
        Instant issuedAt = Instant.parse("2026-01-01T00:00:00Z");
        String otp = OTPService.generateOTP(
                "expiry@example.com", issuedAt, OTPService.OTP_VALIDITY_SECONDS);

        Instant afterExpiry = issuedAt.plusSeconds(
                OTPService.OTP_VALIDITY_SECONDS + 1);

        assertFalse(OTPService.isOTPActive("expiry@example.com", afterExpiry));
        assertFalse(OTPService.verifyOTP("expiry@example.com", otp, afterExpiry));
    }

    @Test
    void otpIsDiscardedAfterTooManyWrongAttempts() {
        String email = "attempts@example.com";
        String otp = OTPService.generateOTP(email);
        String wrongOtp = otp.equals("000000") ? "111111" : "000000";

        for (int i = 0; i < OTPService.MAX_ATTEMPTS; i++) {
            assertFalse(OTPService.verifyOTP(email, wrongOtp));
        }

        assertFalse(OTPService.isOTPActive(email));
        assertFalse(OTPService.verifyOTP(email, otp));
    }

    @Test
    void unknownOrInvalidEmailNeverVerifies() {
        assertFalse(OTPService.verifyOTP("nobody@example.com", "123456"));
        assertFalse(OTPService.verifyOTP("not-an-email", "123456"));
        assertFalse(OTPService.isOTPActive(null));
    }
}

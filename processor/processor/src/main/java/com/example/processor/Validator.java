package com.example.processor;

import org.springframework.stereotype.Component;
// تشخیص صحبح بودن کد ملی (از اینترنت کدش رو پیدا کردم)
@Component
public class Validator {
    public boolean isValid(String nationalId) {
        if (nationalId == null || nationalId.isEmpty()) {
            return false;
        }
        String trimmed = nationalId.trim();

        int length = trimmed.length();

        if (length < 8 || length > 10 || !trimmed.matches("\\d+")) {
            return false;
        }

        if (Long.parseLong(trimmed) == 0) {
            return false;
        }
        String normalized = ("0000" + trimmed).substring(length + 4 - 10);

        if (Integer.parseInt(normalized.substring(3, 9)) == 0) {
            return false;
        }

        int checkDigit = normalized.charAt(9) - '0';
        int sum = 0;

        for (int i = 0; i < 9; i++) {
            int digit = normalized.charAt(i) - '0';
            sum += digit * (10 - i);
        }

        int remainder = sum % 11;

        return (remainder < 2 && checkDigit == remainder)
                || (remainder >= 2 && checkDigit == (11 - remainder));
    }

}

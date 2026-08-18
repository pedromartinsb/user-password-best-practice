package com.example.password;

public record PasswordPolicy(
        int minLength,
        int maxLength,
        boolean requireLowercase,
        boolean requireUppercase,
        boolean requireDigit,
        boolean requireSymbol,
        boolean allowWhitespace,
        boolean blockBreached
) {
    public PasswordPolicy {
        if (minLength < 1 || minLength > maxLength) {
            throw new IllegalArgumentException("Invalid minLength: " + minLength);
        }
        if (maxLength > 512) {
            throw new IllegalArgumentException("maxLength above safe limit: " + maxLength);
        }
    }
}

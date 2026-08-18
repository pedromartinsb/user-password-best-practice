package com.example.password.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "security.password")
public record PasswordPolicyProperties(
        Integer minLength, Integer maxLength,
        Boolean requireLowercase, Boolean requireUppercase,
        Boolean requireDigit, Boolean requireSymbol,
        Boolean allowWhitespace, Boolean blockBreached
) {
    public PasswordPolicyProperties {
        minLength = minLength != null ? minLength : 12;
        maxLength = maxLength != null ? maxLength : 128;
        requireLowercase = requireLowercase != null && requireLowercase;
        requireUppercase = requireUppercase != null && requireUppercase;
        requireDigit = requireDigit != null && requireDigit;
        requireSymbol = requireSymbol != null && requireSymbol;
        allowWhitespace = allowWhitespace == null || allowWhitespace;
        blockBreached = blockBreached == null || blockBreached;
    }
}

package com.example.password;

import java.util.function.BiPredicate;

public enum PasswordRule {

    MIN_LENGTH((password, policy) -> countChars(password) >= policy.minLength()),
    MAX_LENGTH((password, policy) -> countChars(password) <= policy.maxLength()),
    LOWERCASE((password, policy) -> !policy.requireLowercase()
            || password.codePoints().anyMatch(Character::isLowerCase)),
    UPPERCASE((password, policy) -> !policy.requireUppercase()
            || password.codePoints().anyMatch(Character::isUpperCase)),
    DIGIT((password, policy) -> !policy.requireDigit()
            || password.codePoints().anyMatch(Character::isDigit)),
    SYMBOL((password, policy) -> !policy.requireSymbol()
            || password.codePoints().anyMatch(PasswordRule::isSymbol)),
    NO_WHITESPACE((password, policy) -> policy.allowWhitespace()
            || password.codePoints().noneMatch(Character::isWhitespace)),
    NOT_BREACHED((password, policy) -> true);

    private final BiPredicate<String, PasswordPolicy> predicate;

    PasswordRule(BiPredicate<String, PasswordPolicy> predicate) {
        this.predicate = predicate;
    }

    public boolean isSatisfiedBy(String password, PasswordPolicy policy) {
        return predicate.test(password, policy);
    }

    public String messageKey() {
        return "validation.password." + name().toLowerCase();
    }

    private static int countChars(String password) {
        return password.codePointCount(0, password.length());
    }

    private static boolean isSymbol(int codePoint) {
        return !Character.isLetterOrDigit(codePoint) && !Character.isWhitespace(codePoint);
    }
}

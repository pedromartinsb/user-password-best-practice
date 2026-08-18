package com.example.password;

import java.util.List;

public record PasswordCheckResult(List<PasswordRule> violations) {

    public PasswordCheckResult {
        violations = List.copyOf(violations);
    }

    public boolean valid() {
        return violations.isEmpty();
    }
}

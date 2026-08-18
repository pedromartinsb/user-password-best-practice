package com.example.password.service;

import com.example.password.PasswordCheckResult;
import com.example.password.PasswordPolicy;
import com.example.password.PasswordRule;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class PasswordChecker {

    private final PasswordPolicy policy;
    private final BreachedPasswordClient breachedPasswordClient;

    public PasswordChecker(PasswordPolicy policy, BreachedPasswordClient breachedPasswordClient) {
        this.policy = policy;
        this.breachedPasswordClient = breachedPasswordClient;
    }

    public PasswordCheckResult check(String password) {
        if (password == null || password.isEmpty()) {
            return new PasswordCheckResult(List.of(PasswordRule.MIN_LENGTH));
        }

        List<PasswordRule> violations = new ArrayList<>(
                Arrays.stream(PasswordRule.values())
                        .filter(rule -> rule != PasswordRule.NOT_BREACHED)
                        .filter(rule -> !rule.isSatisfiedBy(password, policy))
                        .toList());

        if (violations.isEmpty() && policy.blockBreached()
                && breachedPasswordClient.isBreached(password)) {
            violations.add(PasswordRule.NOT_BREACHED);
        }

        return new PasswordCheckResult(violations);
    }
}

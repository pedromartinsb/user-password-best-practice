package com.example.password;

import com.example.password.service.PasswordChecker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class PasswordCheckerTest {

    private final PasswordPolicy policy =
            new PasswordPolicy(6, 128, true, true, true, true, false, false);

    private final PasswordChecker checker =
            new PasswordChecker(policy, password -> false);

    @ParameterizedTest
    @ValueSource(strings = { "Abc1!d", "MinhaSenh@2026", "X9$aBcDef" })
    void shouldAcceptCompliantPasswords(String password) {
        assertThat(checker.check(password).valid()).isTrue();
    }

    @Test
    void shouldReportEveryViolationAtOnce() {
        assertThat(checker.check("abc").violations())
                .containsExactlyInAnyOrder(
                        PasswordRule.MIN_LENGTH,
                        PasswordRule.UPPERCASE,
                        PasswordRule.DIGIT,
                        PasswordRule.SYMBOL);
    }

    @Test
    void shouldRejectWhitespaceWhenPolicyForbidsIt() {
        assertThat(checker.check("Abc 1!d").violations())
                .contains(PasswordRule.NO_WHITESPACE);
    }

    @Test
    void shouldFlagBreachedPasswordOnlyAfterLocalRulesPass() {
        PasswordPolicy breachPolicy =
                new PasswordPolicy(6, 128, true, true, true, true, false, true);
        PasswordChecker breachChecker =
                new PasswordChecker(breachPolicy, password -> true);

        assertThat(breachChecker.check("Abc1!d").violations())
                .containsExactly(PasswordRule.NOT_BREACHED);
        assertThat(breachChecker.check("abc").violations())
                .doesNotContain(PasswordRule.NOT_BREACHED);
    }
}

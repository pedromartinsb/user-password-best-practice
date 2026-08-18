package com.example.password.validation;

import com.example.password.PasswordRule;
import com.example.password.service.PasswordChecker;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    private final PasswordChecker passwordChecker;

    public StrongPasswordValidator(PasswordChecker passwordChecker) {
        this.passwordChecker = passwordChecker;
    }

    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        var result = passwordChecker.check(password);
        if (result.valid()) {
            return true;
        }

        context.disableDefaultConstraintViolation();
        for (PasswordRule violation : result.violations()) {
            context.buildConstraintViolationWithTemplate("{" + violation.messageKey() + "}")
                    .addConstraintViolation();
        }
        return false;
    }
}

package com.re.bai4.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Objects;

import com.re.bai4.dto.RegisterRequest;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, RegisterRequest> {

    @Override
    public boolean isValid(RegisterRequest value, ConstraintValidatorContext context) {
        if (value == null) return true;

        // Null-safe: let @NotBlank handle null/blank cases.
        if (value.getPassword() == null || value.getConfirmPassword() == null) return true;

        boolean ok = Objects.equals(value.getPassword(), value.getConfirmPassword());
        if (ok) return true;

        // Attach error to confirmPassword field so UI/API can show correct location.
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                .addPropertyNode("confirmPassword")
                .addConstraintViolation();
        return false;
    }
}

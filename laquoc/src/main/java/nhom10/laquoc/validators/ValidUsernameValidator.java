package nhom10.laquoc.validators;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import nhom10.laquoc.services.UserService;
import nhom10.laquoc.validators.annotations.ValidUsername;

public class ValidUsernameValidator implements ConstraintValidator<ValidUsername, String> {

    @Autowired
    private UserService userService;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        if (userService == null) {
            return true; // Tránh lỗi null khi khởi động

        }
        return userService.findByUsername(username).isEmpty();
    }
}

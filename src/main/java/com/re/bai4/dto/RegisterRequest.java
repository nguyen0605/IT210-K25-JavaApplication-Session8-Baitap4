package com.re.bai4.dto;

import jakarta.validation.constraints.NotBlank;
import com.re.bai4.validator.PasswordMatches;

@PasswordMatches
public class RegisterRequest {
    @NotBlank(message = "username khong duoc de trong")
    private String username;

    @NotBlank(message = "password khong duoc de trong")
    private String password;

    @NotBlank(message = "confirmPassword khong duoc de trong")
    private String confirmPassword;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}

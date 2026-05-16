package com.example.expensetracker.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResetPasswordDto {

    private String password;

    private String confirmPassword;
}
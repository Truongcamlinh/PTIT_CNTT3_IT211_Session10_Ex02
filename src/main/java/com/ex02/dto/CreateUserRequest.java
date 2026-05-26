package com.ex02.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserRequest {

    @NotBlank(message = "username không được để trống")
    private String username;

    @Email(message = "email không đúng định dạng")
    @NotBlank(message = "email không được để trống")
    private String email;
}
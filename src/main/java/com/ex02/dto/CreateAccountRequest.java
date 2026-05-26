package com.ex02.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {

    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "balance không được null")
    @Min(value = 0, message = "balance không được âm")
    private Double balance;
}
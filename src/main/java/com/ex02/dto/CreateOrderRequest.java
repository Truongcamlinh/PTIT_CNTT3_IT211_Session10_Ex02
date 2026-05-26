package com.ex02.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "totalAmount không được null")
    @Min(value = 1, message = "totalAmount phải lớn hơn 0")
    private Double totalAmount;
}
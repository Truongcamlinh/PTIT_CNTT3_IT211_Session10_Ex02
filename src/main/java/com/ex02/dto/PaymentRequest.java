package com.ex02.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    @NotNull(message = "orderId không được null")
    private Long orderId;

    @NotNull(message = "userId không được null")
    private Long userId;

    @NotNull(message = "amount không được null")
    @Min(value = 1, message = "amount phải lớn hơn 0")
    private Double amount;
}
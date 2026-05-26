package com.ex02.service;

import com.ex02.dto.CreateOrderRequest;
import com.ex02.entity.Order;
import com.ex02.entity.User;
import com.ex02.repository.OrderRepository;
import com.ex02.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {
        log.info("Creating order: userId={}, totalAmount={}",
                request.getUserId(), request.getTotalAmount());

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Create order failed. User not found: userId={}", request.getUserId());
                    return new RuntimeException("Không tìm thấy user");
                });

        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        Order savedOrder = orderRepository.save(order);

        log.info("Create order success: orderId={}, userId={}, status={}",
                savedOrder.getId(), user.getId(), savedOrder.getStatus());

        return savedOrder;
    }
}
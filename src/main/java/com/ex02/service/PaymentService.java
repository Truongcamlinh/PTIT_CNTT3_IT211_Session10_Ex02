package com.ex02.service;

import com.ex02.dto.PaymentRequest;
import com.ex02.entity.Order;
import com.ex02.entity.User;
import com.ex02.entity.UserAccount;
import com.ex02.repository.OrderRepository;
import com.ex02.repository.UserAccountRepository;
import com.ex02.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Order pay(PaymentRequest request) {
        try {
            log.info("Payment request received: orderId={}, userId={}, amount={}",
                    request.getOrderId(), request.getUserId(), request.getAmount());

            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Payment failed. User not found: userId={}", request.getUserId());
                        return new RuntimeException("Không tìm thấy người dùng");
                    });

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn("Payment failed. Order not found: orderId={}", request.getOrderId());
                        return new RuntimeException("Không tìm thấy đơn hàng");
                    });

            if (!order.getUser().getId().equals(user.getId())) {
                log.warn("Payment failed. Order does not belong to user: orderId={}, orderUserId={}, requestUserId={}",
                        order.getId(), order.getUser().getId(), user.getId());

                throw new RuntimeException("Đơn hàng không thuộc về người dùng này");
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Payment failed. Order already paid: orderId={}", order.getId());
                throw new RuntimeException("Đơn hàng đã được thanh toán");
            }

            if (!request.getAmount().equals(order.getTotalAmount())) {
                log.warn("Payment failed. Invalid amount: orderId={}, expectedAmount={}, requestAmount={}",
                        order.getId(), order.getTotalAmount(), request.getAmount());

                throw new RuntimeException("Số tiền thanh toán không khớp với tổng đơn hàng");
            }

            UserAccount account = userAccountRepository.findByUserId(user.getId())
                    .orElseThrow(() -> {
                        log.warn("Payment failed. Account not found: userId={}", user.getId());
                        return new RuntimeException("Người dùng chưa có tài khoản thanh toán");
                    });

            if (account.getBalance() < request.getAmount()) {
                log.warn("Payment failed. Insufficient balance: userId={}, balance={}, amount={}",
                        user.getId(), account.getBalance(), request.getAmount());

                throw new RuntimeException("Số dư tài khoản không đủ");
            }

            account.setBalance(account.getBalance() - request.getAmount());
            order.setStatus("PAID");

            userAccountRepository.save(account);
            Order paidOrder = orderRepository.save(order);

            log.info("Payment success: orderId={}, userId={}, amount={}, remainingBalance={}, status={}",
                    paidOrder.getId(), user.getId(), request.getAmount(),
                    account.getBalance(), paidOrder.getStatus());

            return paidOrder;

        } catch (RuntimeException e) {
            if ("Đứt kết nối DB".equals(e.getMessage())) {
                log.error("System error during payment: orderId={}, userId={}, amount={}",
                        request.getOrderId(), request.getUserId(), request.getAmount(), e);
            }

            throw e;
        }
    }
}
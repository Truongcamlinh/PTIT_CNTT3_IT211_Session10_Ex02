package com.ex02.service;

import com.ex02.dto.CreateAccountRequest;
import com.ex02.entity.User;
import com.ex02.entity.UserAccount;
import com.ex02.repository.UserAccountRepository;
import com.ex02.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {
        log.info("Creating account: userId={}, balance={}", request.getUserId(), request.getBalance());

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Create account failed. User not found: userId={}", request.getUserId());
                    return new RuntimeException("Không tìm thấy user");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        UserAccount savedAccount = userAccountRepository.save(account);

        log.info("Create account success: accountId={}, userId={}, balance={}",
                savedAccount.getId(), user.getId(), savedAccount.getBalance());

        return savedAccount;
    }
}
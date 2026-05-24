package com.example.demo.jws_session9_bai1.service;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class FlashSaleService {


    public void applyDiscount(String userId, String code) {
        log.info("Dang xu ly ma giam gia: {} cho user: {}", code, userId);

        try {
            log.info("Ap dung ma giam gia thanh cong. userId={}, code={}", userId, code);
        } catch (Exception e) {
            log.error("Ap dung ma giam gia that bai. userId={}, code={}", userId, code, e);
        }
    }
}

package com.example.demo.jws_session9_bai1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class FlashSaleAspect {

    @Before("execution(* com.example.demo.jws_session9_bai1.service.*.*(..))")
    public void beforeFlashSale() {
        log.info("Bat dau xu ly flash sale");
    }
}

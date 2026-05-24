package com.example.demo.jws_session9_bai1;

import com.example.demo.jws_session9_bai1.service.FlashSaleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy
@SpringBootApplication
public class JwsSession9Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(JwsSession9Bai1Application.class, args);
    }

    @Bean
    public CommandLineRunner testFlashSale(FlashSaleService flashSaleService) {
        return args -> flashSaleService.applyDiscount("user-test-001", "FLASH50");
    }
}

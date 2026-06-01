package com.fintech;

import com.fintech.service.FintechTransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bt3Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt3Application.class, args);
    }

    @Bean
    CommandLineRunner demo(FintechTransactionService service) {
        return args -> {
            System.out.println(service.getBalance());
            System.out.println(service.withdraw(500000, ""));
            System.out.println(service.transfer("user02", 100000, "000000"));
            System.out.println(service.withdraw(200000, "123456"));
        };
    }
}

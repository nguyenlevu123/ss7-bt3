package com.fintech.service;

import com.fintech.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class FintechTransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rut tien thanh cong";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyen khoan thanh cong";
    }

    public String getBalance() {
        return "So du hien tai: 10,000,000 VND";
    }
}

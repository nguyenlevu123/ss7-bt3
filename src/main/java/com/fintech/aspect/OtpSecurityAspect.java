package com.fintech.aspect;

import com.fintech.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    @Around("@annotation(requiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint, RequiresOTP requiresOTP) throws Throwable {
        String otp = findOtp(joinPoint.getArgs());

        if (otp == null || otp.isBlank()) {
            return "Giao dich that bai: OTP khong duoc de trong";
        }

        if (!VALID_OTP.equals(otp)) {
            return "Giao dich that bai: Sai OTP";
        }

        return joinPoint.proceed();
    }

    private String findOtp(Object[] args) {
        return Arrays.stream(args)
                .filter(String.class::isInstance)
                .map(String.class::cast)
                .reduce((first, second) -> second)
                .orElse(null);
    }
}

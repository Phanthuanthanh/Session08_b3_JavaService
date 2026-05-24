package com.example.b3.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.example.b3.exception.SecurityException;

import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
public class SecurityAspect {

    private static final String EXPECTED_OTP = "123456";

    @Before("@annotation(com.example.b3.annotation.RequireOtp)")
    public void checkOtpHeader() {
        ServletRequestAttributes sra = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (sra == null) {
            throw new SecurityException("No request context available for OTP validation");
        }
        HttpServletRequest request = sra.getRequest();
        String otp = request.getHeader("X-OTP");
        if (!EXPECTED_OTP.equals(otp)) {
            throw new SecurityException("Invalid or missing OTP");
        }
    }

    @Before("@annotation(com.example.b3.annotation.RequireManagerApproval)")
    public void checkManagerRole() {
        ServletRequestAttributes sra = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (sra == null) {
            throw new SecurityException("No request context available for role validation");
        }
        HttpServletRequest request = sra.getRequest();
        String role = request.getHeader("X-Role");
        if (role == null || !"MANAGER".equals(role)) {
            throw new SecurityException("Insufficient role for this operation");
        }
    }
}


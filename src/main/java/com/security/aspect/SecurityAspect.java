package com.security.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.nio.file.AccessDeniedException;

@Component
@Aspect
public class SecurityAspect {

    private String currentUserRole = "VIP";

    @Before("execution(* com.security.service.SecurityService.add*(..))")
    public void verifyUser (JoinPoint joinPoint) throws AccessDeniedException {
        String methodName=joinPoint.getSignature().getName();

        if (!"ADMIN".equals(currentUserRole)){
            throw new AccessDeniedException("truy cap bi tu choi, User"+currentUserRole+"khong co quyen thuc hien hanh dong");
        }
    }

}
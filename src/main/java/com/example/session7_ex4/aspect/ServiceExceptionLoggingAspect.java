package com.example.session7_ex4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(ServiceExceptionLoggingAspect.class);

    @AfterThrowing(
            pointcut = "execution(* com.example.session7_ex4.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Exception ex) {
        String method = joinPoint.getSignature().toShortString();
        String args = Arrays.toString(joinPoint.getArgs());
        log.error("Service exception at {} with args {}: {}", method, args, ex.getMessage(), ex);
    }
}

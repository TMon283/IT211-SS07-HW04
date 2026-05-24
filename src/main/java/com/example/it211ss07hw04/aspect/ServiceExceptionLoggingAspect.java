package com.example.it211ss07hw04.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ServiceExceptionLoggingAspect.class);

    @AfterThrowing(pointcut = "execution(* com.example.it211ss07hw04.aspect..*(..))", throwing = "ex")
    public void logServiceExceptions(Exception ex) {
        logger.error("Service Exception: {}", ex.getMessage(), ex);
    }
}

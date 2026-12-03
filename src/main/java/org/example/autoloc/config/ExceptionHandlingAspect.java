package org.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {

    // Intercepte toutes les exceptions levées par les méthodes du package service
    @AfterThrowing(pointcut = "execution(* org.example.autoloc.services.*.*(..))", throwing = "ex")
    public void gererException(JoinPoint joinPoint, Throwable ex) {
        log.error("[EXCEPTION] Méthode concernée : {}", joinPoint.getSignature().getName());
        log.error("[EXCEPTION] Type de l'exception : {}", ex.getClass().getSimpleName());
        log.error("[EXCEPTION] Message d'erreur : {}", ex.getMessage());
    }
}

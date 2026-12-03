package org.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // Avant chaque méthode de la couche service : nom + paramètres
    @Before("execution(* org.example.autoloc.services.*.*(..))")
    public void logAvant(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        String parametres = Arrays.toString(joinPoint.getArgs());
        log.info("[LOGGING] Appel de la méthode : {} | Paramètres : {}", methode, parametres);
    }

    // Après chaque méthode de la couche service : fin d'exécution
    @After("execution(* org.example.autoloc.services.*.*(..))")
    public void logApres(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getName();
        log.info("[LOGGING] Fin d'exécution de la méthode : {}", methode);
    }
}

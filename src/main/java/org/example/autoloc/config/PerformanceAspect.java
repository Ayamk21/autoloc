package org.example.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    // Intercepte toutes les méthodes du package service
    @Around("execution(* org.example.autoloc.services.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        String methode = joinPoint.getSignature().getName();

        long debut = System.currentTimeMillis();
        Object resultat = joinPoint.proceed();          // exécution de la méthode
        long duree = System.currentTimeMillis() - debut;

        log.info("[PERFORMANCE] Méthode {} exécutée en {} ms", methode, duree);

        if (duree > 1000) {
            log.warn("[PERFORMANCE] ATTENTION : la méthode {} est lente ({} ms > 1000 ms)", methode, duree);
        }

        return resultat;                                // retour du résultat
    }
}

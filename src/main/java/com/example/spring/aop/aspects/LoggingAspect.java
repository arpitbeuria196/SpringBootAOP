package com.example.spring.aop.aspects;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

//    @Before("execution(* com.example.spring.aop.service..*(..))")
//    public  void  beforeShipmentService(JoinPoint joinPoint)
//    {
//        log.info("Before ShipmentService");
//        log.info("Getting the kind {}",joinPoint.getKind());
//        log.info("Getting the signature {}",joinPoint.getSignature());
//    }

//    @Before("within(com.example.spring.aop.service..*)")
//    public  void  beforeShimpen1(JoinPoint joinPoint)
//    {
//        log.info("Before ShipmentService");
//        log.info("Getting the kind {}",joinPoint.getKind());
//        log.info("Getting the signature {}",joinPoint.getSignature());
//    }
//
//    @After("execution(* com.example.spring.aop.service.ShipmentService.orderPackage(..))")
//    public void afterShipmentService()
//    {
//        log.info("After ShipmentService calls");
//    }

    @Before("myLoggingAnnotation()")
    public void beforeTransactionalAnnotation()
    {
        log.info("Before ShipmentService");
    }

    @Pointcut("@annotation(com.example.spring.aop.aspects.LoggingDefaultAnnotation) && " + "within(com.example.spring.aop.service..*)")
    public void myLoggingAnnotation()
    {

    }
}

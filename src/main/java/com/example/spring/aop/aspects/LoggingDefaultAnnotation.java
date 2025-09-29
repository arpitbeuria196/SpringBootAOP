package com.example.spring.aop.aspects;

import java.lang.annotation.*;

@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LoggingDefaultAnnotation {
    String value() default "default-action";
}

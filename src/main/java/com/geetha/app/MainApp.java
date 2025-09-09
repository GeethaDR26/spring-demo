package com.geetha.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.geetha.config.AppConfig;
import com.geetha.service.GreetingService;

class MainApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {
            GreetingService greetingService = ctx.getBean(GreetingService.class);
            System.out.println(greetingService.greet("Geetha"));
        }
    }
}


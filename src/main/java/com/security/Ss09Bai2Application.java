package com.security;

import com.security.service.SecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class Ss09Bai2Application implements CommandLineRunner {
    @Autowired
    private SecurityService securityService;

    public static void main(String[] args) {
        SpringApplication.run(Ss09Bai2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        securityService.addSomething();
    }
}

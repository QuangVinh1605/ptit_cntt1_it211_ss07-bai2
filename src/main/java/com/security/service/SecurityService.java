package com.security.service;

import org.springframework.stereotype.Service;

@Service
public class SecurityService {

    public void addSomething() {
        System.out.println("Adding something...");
    }

    public String getSomething() {
        return "Something";
    }
}

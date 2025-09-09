package com.example.nomagic.controller;

import com.example.nomagic.annotation.MyGetMapping;

public class HelloController {
    @MyGetMapping("/hello")
    public String sayHello() {
        return "Hello World";
    }
}

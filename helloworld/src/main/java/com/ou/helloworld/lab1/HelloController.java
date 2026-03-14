package com.ou.helloworld.lab1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping("/hello/param")
    public String helloParam(@RequestParam(defaultValue = "Guest") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/hello/json")
    public Greeting helloJson() {
        return new Greeting("Hello, World!");
    }

    public record Greeting(String message) {
    }

    @GetMapping("/greet")
    public Greeting greet(
            @RequestParam(defaultValue = "Guest") String name,
            @RequestParam(defaultValue = "en") String lang) {

        String message;

        if ("vi".equalsIgnoreCase(lang)) {
            message = "Xin chào, " + name + "!";
        } else if ("fr".equalsIgnoreCase(lang)) {
            message = "Bonjour, " + name + "!";
        } else {
            message = "Hello, " + name + "!";
        }

        return new Greeting(message);
    }
}
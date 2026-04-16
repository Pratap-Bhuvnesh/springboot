package com.example.demo.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("/")
    public String hello() {
        return "Hello Spring Boot!";
    }
    @GetMapping("/name")
    public String name() {
        return "Your Name";
    }
    @PostMapping("/post")
    public String post() {
        return "POST called";
    }
    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return "Hello " + name;
    }
    @GetMapping("/user/{id}")
    public String getUser(@PathVariable int id) {
        return "User ID: " + id;
    }

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }
    @RequestMapping(value = "/multiannotation", method = {RequestMethod.GET, RequestMethod.POST})
    public String checkMultiAnnotation() {
        return "Test multi annotation";
    }
}

package com.gitPractice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api")
public class GreatingController {
    @GetMapping("/printMessage")
    public String printMessage(){
        return "Hello Vaibhav!!!";
    }
    @GetMapping("/do")
    public String doMessage(){
        return "Do Git Practice!!!";
    }
}

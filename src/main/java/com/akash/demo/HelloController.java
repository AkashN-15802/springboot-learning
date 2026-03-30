package com.akash.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello Akash!!";
    }
    @GetMapping("/name")
    public String name(){
        return "Akash";
    }
}

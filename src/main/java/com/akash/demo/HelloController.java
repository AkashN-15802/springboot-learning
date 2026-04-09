package com.akash.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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
    @PostMapping("/users")
    public String user(@RequestBody String name){
        return "User Created:"+name;
    }
    @GetMapping("/age")
    public String age(){
        return "23";
    }
}

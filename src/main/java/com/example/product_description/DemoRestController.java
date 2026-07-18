package com.example.product_description;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {
    @RequestMapping("/")
    public String hello(){
        String msg = "welcome to school" ;
        return msg;
    }
    
}
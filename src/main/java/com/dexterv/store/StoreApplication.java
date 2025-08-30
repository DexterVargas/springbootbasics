package com.dexterv.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//@RestController
public class StoreApplication {


//    final String  word = "Hello shit %s!";

    public static void main(String[] args) { SpringApplication.run(StoreApplication.class, args); }

//    @GetMapping("/hello")
//    public String hello(@RequestParam(value = "name", defaultValue = "World!") String name) {
//        System.out.println(name);
//        return String.format(word, name );
//    }
}

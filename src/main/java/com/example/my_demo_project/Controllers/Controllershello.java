package com.example.my_demo_project.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controllershello {

    @GetMapping("/hello")
    public String sayHello() {
        // return "Hello World from Spring Boot! dimpal chaudhary";
    return "Dimpal is a good girl hii i love coding Thankyou so Much! ";

    }
}

// .\mvnw.cmd spring-boot:run
// ye autometic server pr run krta hai spring boot ko 
// <dependency>
//     <groupId>org.springframework.boot</groupId>
//     <artifactId>spring-boot-devtools</artifactId>
//     <optional>true</optional>
//      </dependency>
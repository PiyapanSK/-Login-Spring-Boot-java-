package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {  // ชื่อต้องเป็น DemoApplication

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

        String separator = "============================================================";
        System.out.println("\n" + separator);
        System.out.println("   Member Login System Started Successfully!");
        System.out.println(separator);
        System.out.println("   Application URL : http://localhost:8080");
        System.out.println("   H2 Console URL  : http://localhost:8080/h2-console");
        System.out.println(separator + "\n");
    }
}
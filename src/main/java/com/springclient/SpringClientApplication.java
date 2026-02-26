package com.springclient;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringClientApplication.class, args);
    }

    @Bean
    CommandLineRunner run(HelloWorldClient helloWorld) {
        return args -> {
            String response = helloWorld.getHelloWorld();
            System.out.println("Response from API: "+response);
        };
    }
}

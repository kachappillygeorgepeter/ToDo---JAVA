package com.example.todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Spring Boot application.
 *
 * @SpringBootApplication is a convenience annotation that combines:
 * 1. @Configuration: Tags the class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Tells Spring Boot to configure beans based on classpath settings.
 * 3. @ComponentScan: Tells Spring to scan for components (@Component, @Controller, @Service, @Repository)
 *    in the current package (`com.example.todo`) and all of its sub-packages.
 */
@SpringBootApplication
public class TodoApplication {

    public static void main(String[] args) {
        // Starts the Spring application context and embedded Tomcat web server
        SpringApplication.run(TodoApplication.class, args);
    }
}

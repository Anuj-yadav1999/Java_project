package com.learn.bookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ============================================================================
// LESSON: THE MAIN CLASS — Where Everything Starts
// ============================================================================
// @SpringBootApplication is a shortcut that combines three annotations:
//
//   @Configuration        → this class can define @Bean methods
//   @EnableAutoConfiguration → Spring auto-configures based on dependencies
//                             (e.g., added H2? auto-configure a DataSource!)
//   @ComponentScan        → scans this package and sub-packages for components
//                           (@Controller, @Service, @Repository, etc.)
//
// When you run this class, Spring Boot:
//   1. Starts an embedded Tomcat web server
//   2. Scans for all annotated classes (controllers, services, repos)
//   3. Creates beans and wires them together (dependency injection)
//   4. Runs database migrations (creates tables from @Entity classes)
//   5. Your API is ready at http://localhost:8080!
// ============================================================================

@SpringBootApplication
public class BookstoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookstoreApplication.class, args);
    }
}

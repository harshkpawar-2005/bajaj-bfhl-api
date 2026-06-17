package com.bajaj.bfhl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry-point for the BFHL REST API.
 *
 * <p>{@code @SpringBootApplication} is a convenience annotation that combines:
 * <ul>
 *   <li>{@code @Configuration}  – marks this class as a source of bean definitions</li>
 *   <li>{@code @EnableAutoConfiguration} – tells Spring Boot to auto-configure beans</li>
 *   <li>{@code @ComponentScan} – scans this package and sub-packages for components</li>
 * </ul>
 */
@SpringBootApplication
public class BfhlApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(BfhlApiApplication.class, args);
    }
}

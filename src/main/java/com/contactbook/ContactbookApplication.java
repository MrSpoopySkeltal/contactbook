package com.contactbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = {
    "com.example",
	"com.controller",
    "com.model",
    "com.service",
    "com.repository"
})
@EnableJpaRepositories("com.repository")
@EntityScan("com.model")
public class ContactbookApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContactbookApplication.class, args);
    }
}

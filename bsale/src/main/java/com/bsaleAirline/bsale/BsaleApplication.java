package com.bsaleAirline.bsale;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(
    scanBasePackages = {
        "com.bsaleAirline.bsale", 
        "com.andesairline"          
    }
)
@EnableJpaRepositories(basePackages = "com.bsaleAirline.bsale.repository")
@EntityScan(basePackages = "com.andesairline.model")
public class BsaleApplication {

    public static void main(String[] args) {
        SpringApplication.run(BsaleApplication.class, args);
    }
}

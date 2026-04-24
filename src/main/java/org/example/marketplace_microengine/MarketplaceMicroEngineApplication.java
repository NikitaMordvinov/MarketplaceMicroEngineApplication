package org.example.marketplace_microengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MarketplaceMicroEngineApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarketplaceMicroEngineApplication.class, args);
    }

}

package org.engozdev;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.engozdev.rabbit.RabbitConfig;

@SpringBootApplication
@Import({CatClientConfiguration.class, OwnerClientWeb.class, RabbitConfig.class})
public class GatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
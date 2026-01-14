package com.pm.messagehistoryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MessageHistoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MessageHistoryServiceApplication.class, args);
    }

}

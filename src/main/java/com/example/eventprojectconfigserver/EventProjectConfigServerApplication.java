package com.example.eventprojectconfigserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class EventProjectConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventProjectConfigServerApplication.class, args);
    }

}

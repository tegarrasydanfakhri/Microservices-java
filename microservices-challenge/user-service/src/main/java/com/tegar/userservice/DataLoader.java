package com.tegar.userservice;

import com.tegar.userservice.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    public CommandLineRunner load(UserService service) {
        return args -> {
            service.create("Seed User");
        };
    }
}

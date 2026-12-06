package com.example.processor;


import org.springframework.amqp.core.Queue;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// ساخت صف نتیجه

@Configuration
public class Rabbit {
    public static final String RESULT = "validation.result.queue";

    @Bean
    public Queue resultQueue() {
        return new Queue(RESULT, true);
    }

}

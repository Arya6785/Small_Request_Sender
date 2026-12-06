package com.example.requester;


import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// صف رو تعریف میکنیم
@Configuration
public class Rabbit {
    public static final String VALIDATION_QUEUE = "student.validation.queue";

    @Bean
    public Queue validationQueue() {
        return new Queue(VALIDATION_QUEUE , true);
    }

}

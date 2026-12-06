package com.example.processor;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
// گرفتن کد ملی و برگردوندن نتیجه
@Component
public class Listener {
    private final Validator validator;
    private final RabbitTemplate rabbitTemplate;

    public Listener(Validator validator , RabbitTemplate rabbitTemplate) {
        this.validator = validator;
        this.rabbitTemplate = rabbitTemplate;
    }



    @RabbitListener(queues = "student.validation.queue")
    public void receiveNationalId(String nationalId){
        String status = validator.isValid(nationalId) ? "VALID" : "INVALID";
        String result = nationalId +":" +status;
        rabbitTemplate.convertAndSend("validation.result.queue", result);
        System.out.println( nationalId + " : " + status );
    }
}

package com.example.requester;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
// نتیجه ی درست بودن یا نبود کد ملی رو میگیره
@Component
public class Listener {
    private final StudentRepository studentRepository;
    public Listener(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @RabbitListener(queues = "validation.result.queue")
    public void receiveResult(String result){
        // result شامل 2 بخش کد ولی و وضعیت کد
        String[] parts = result.split(":");

        String Id = parts[0].trim();
        String Status = parts[1].trim();

        studentRepository.findByNationalId(Id).ifPresent(student -> {
            student.setIdStatus(IdValidation.valueOf(Status));
            studentRepository.save(student);
            System.out.println("Student id status updated successfully");
        });

    }

}

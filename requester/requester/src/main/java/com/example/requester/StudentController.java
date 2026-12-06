package com.example.requester;


import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
// کنترلر برای ثبت و گرفتنن اطلاعات
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository studentRepository;
    private final RabbitTemplate rabbitTemplate;
    public StudentController(StudentRepository studentRepository , RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
        this.studentRepository = studentRepository;
    }
    @GetMapping
    public List<Student> findAll() {
        return studentRepository.findAll();
    }
    @PostMapping
    public ResponseEntity<?> save(@RequestBody Student student) {
        if (studentRepository.existsByNationalId(student.getNationalId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Student with NationalId " + student.getNationalId() + " already exists");

        }
        Student savedStudent = studentRepository.save(student);
        rabbitTemplate.convertAndSend( // کانورت میکنیم که به محتوای قابل خوندناز ربیت تبدیل شه
                Rabbit.VALIDATION_QUEUE, // مقصدمون
                savedStudent.getNationalId() // محتوامون
        ); // با استفاده از ربیت کد ملی رو میفرستیم
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }
}

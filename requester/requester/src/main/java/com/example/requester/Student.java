package com.example.requester;

import jakarta.persistence.*;
// موجودیت دانشجو رو تعریف میکنیم
@Entity
public class Student{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String lastName;
    @Column(unique = true)
    private String nationalId;

    @Enumerated(EnumType.STRING)
    // برای وضعیت کد ملی اینام تعریف کردیم
    private IdValidation idStatus;
    public Student(){
    }
    public Student(String name, String lastName, String nationalId){
        this.name = name;
        this.lastName = lastName;
        this.nationalId = nationalId;
        this.idStatus = IdValidation.NONE;
    }
    // 2 تا کانستراکتر برای ساخت دستی و توسط خود اپ

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getNationalId() {
        return nationalId;
    }
    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }
    public IdValidation getIdStatus() {
        return idStatus;
    }
    public void setIdStatus(IdValidation idStatus) {
        this.idStatus = idStatus;
    }


}

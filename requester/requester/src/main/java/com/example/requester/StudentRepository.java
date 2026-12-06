package com.example.requester;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
// تعریف کویری ها بریا دانشجو
public interface StudentRepository extends JpaRepository<Student , Long> {
    boolean existsByNationalId(String nationalId);
    Optional<Student> findByNationalId(String nationalId);
}

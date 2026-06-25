package com.example.studentcrud.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.studentcrud.entity.Student;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void shouldSaveAndFindStudent() {
        Student student = new Student();
        student.setName("Ethan Wong");
        student.setAddress("Kuala Lumpur");
        student.setGender("M");
        student.setDob(LocalDate.of(2001, 5, 14));
        student.setEmail("ethan.wong@example.com");
        student.setMobile("0123456789");
        student.setPhone("0321456789");

        Student savedStudent = studentRepository.save(student);

        assertThat(savedStudent.getId()).isNotNull();
        assertThat(savedStudent.getName()).isEqualTo("Ethan Wong");
    }
}
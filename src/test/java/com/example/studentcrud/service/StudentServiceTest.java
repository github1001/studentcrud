package com.example.studentcrud.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.example.studentcrud.entity.Student;
import com.example.studentcrud.repository.StudentRepository;

class StudentServiceTest {

    private final StudentRepository repository = mock(StudentRepository.class);
    private final StudentService service = new StudentService(repository);

    @Test
    void shouldReturnAllStudents() {
        Student student = new Student();
        student.setId(1);
        student.setName("Nur Aisyah Ahmad");
        student.setGender("F");
        student.setDob(LocalDate.of(2002, 11, 3));

        when(repository.findAll()).thenReturn(List.of(student));

        List<Student> students = service.findAll();

        assertThat(students).hasSize(1);
        assertThat(students.get(0).getName()).isEqualTo("Nur Aisyah Ahmad");
    }

    @Test
    void shouldFindStudentById() {
        Student student = new Student();
        student.setId(1);
        student.setName("Ethan Wong");

        when(repository.findById(1)).thenReturn(Optional.of(student));

        Student result = service.findById(1);

        assertThat(result.getName()).isEqualTo("Ethan Wong");
    }

    @Test
    void shouldSaveStudent() {
        Student student = new Student();
        student.setName("Ethan Wong");

        service.save(student);

        verify(repository, times(1)).save(student);
    }

    @Test
    void shouldDeleteStudent() {
        service.delete(1);

        verify(repository, times(1)).deleteById(1);
    }
}
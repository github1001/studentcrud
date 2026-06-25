package com.example.studentcrud.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.studentcrud.entity.Student;
import com.example.studentcrud.service.StudentService;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService service;

    @Test
    void shouldShowStudentList() throws Exception {
        Student student = new Student();
        student.setId(1);
        student.setName("Ethan Wong");
        student.setGender("M");
        student.setDob(LocalDate.of(2001, 5, 14));

        when(service.findAll()).thenReturn(List.of(student));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/list"))
                .andExpect(model().attributeExists("students"));
    }

    @Test
    void shouldShowCreateForm() throws Exception {
        mockMvc.perform(get("/students/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/form"))
                .andExpect(model().attributeExists("student"));
    }

    @Test
    void shouldSaveValidStudent() throws Exception {
        mockMvc.perform(post("/students/save")
                        .param("name", "Nur Aisyah Ahmad")
                        .param("address", "Kuala Lumpur")
                        .param("gender", "F")
                        .param("dob", "2002-11-03")
                        .param("email", "nur.aisyah@example.com")
                        .param("mobile", "0177654321")
                        .param("phone", "0378912345"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students"));

        verify(service, times(1)).save(any(Student.class));
    }

    @Test
    void shouldRejectInvalidStudent() throws Exception {
        mockMvc.perform(post("/students/save")
                        .param("name", "")
                        .param("gender", "M")
                        .param("email", "bad-email"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/form"));

        verify(service, never()).save(any(Student.class));
    }
}
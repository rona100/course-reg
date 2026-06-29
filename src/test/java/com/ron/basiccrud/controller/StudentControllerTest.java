package com.ron.basiccrud.controller;

import com.ron.basiccrud.entity.Course;
import com.ron.basiccrud.entity.Student;
import com.ron.basiccrud.entity.Teacher;
import com.ron.basiccrud.exception.ResourceNotFoundException;
import com.ron.basiccrud.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import tools.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentService studentService;

    @Test
    void postStudent_returns201() throws Exception {
        Student student = Student.builder().id(1L).name("Bob").email("bob@test.com").build();
        when(studentService.createStudent(any(Student.class))).thenReturn(student);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Bob"));
    }

    @Test
    void getStudentById_whenNotFound_returns404() throws Exception {
        when(studentService.getStudentById(99L)).thenThrow(new ResourceNotFoundException("Student not found: 99"));

        mockMvc.perform(get("/students/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void enroll_returns204() throws Exception {
        doNothing().when(studentService).registerCourse(1L, 10L);

        mockMvc.perform(post("/students/1/courses/10"))
                .andExpect(status().isNoContent());

        verify(studentService).registerCourse(1L, 10L);
    }

    @Test
    void unenroll_returns204() throws Exception {
        doNothing().when(studentService).unregisterCourse(1L, 10L);

        mockMvc.perform(delete("/students/1/courses/10"))
                .andExpect(status().isNoContent());

        verify(studentService).unregisterCourse(1L, 10L);
    }

    @Test
    void getCoursesForStudent_returns200WithList() throws Exception {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        List<Course> courses = List.of(Course.builder().id(10L).title("Math").teacher(teacher).build());
        when(studentService.getCoursesForStudent(1L)).thenReturn(courses);

        mockMvc.perform(get("/students/1/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Math"));
    }
}

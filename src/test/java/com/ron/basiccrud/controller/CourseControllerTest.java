package com.ron.basiccrud.controller;

import com.ron.basiccrud.dto.CourseRequest;
import com.ron.basiccrud.entity.Course;
import com.ron.basiccrud.entity.Teacher;
import com.ron.basiccrud.exception.ResourceNotFoundException;
import com.ron.basiccrud.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import tools.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CourseController.class)
class CourseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CourseService courseService;

    @Test
    void postCourse_returns201() throws Exception {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        Course course = Course.builder().id(10L).title("Math").description("Calculus").teacher(teacher).build();
        when(courseService.createCourse(any(CourseRequest.class))).thenReturn(course);

        mockMvc.perform(post("/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new CourseRequest("Math", "Calculus", 1L))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Math"))
                .andExpect(jsonPath("$.teacher.name").value("Alice"));
    }

    @Test
    void getAllCourses_returns200WithList() throws Exception {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        when(courseService.getAllCourses()).thenReturn(List.of(
                Course.builder().id(10L).title("Math").teacher(teacher).build()
        ));

        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Math"));
    }

    @Test
    void getCourseById_whenNotFound_returns404() throws Exception {
        when(courseService.getCourseById(99L)).thenThrow(new ResourceNotFoundException("Course not found: 99"));

        mockMvc.perform(get("/courses/99"))
                .andExpect(status().isNotFound());
    }
}

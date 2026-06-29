package com.ron.coursereg.controller;

import com.ron.coursereg.entity.Teacher;
import com.ron.coursereg.exception.ResourceNotFoundException;
import com.ron.coursereg.service.TeacherService;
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

@WebMvcTest(TeacherController.class)
class TeacherControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TeacherService teacherService;

    @Test
    void postTeacher_returns201WithBody() throws Exception {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        when(teacherService.createTeacher(any(Teacher.class))).thenReturn(teacher);

        mockMvc.perform(post("/teachers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(teacher)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Alice"))
                .andExpect(jsonPath("$.email").value("alice@test.com"));
    }

    @Test
    void getTeachers_returns200WithList() throws Exception {
        when(teacherService.getAllTeachers()).thenReturn(List.of(
                Teacher.builder().id(1L).name("Alice").email("alice@test.com").build()
        ));

        mockMvc.perform(get("/teachers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Alice"));
    }

    @Test
    void getTeacherById_returns200() throws Exception {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        when(teacherService.getTeacherById(1L)).thenReturn(teacher);

        mockMvc.perform(get("/teachers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getTeacherById_whenNotFound_returns404() throws Exception {
        when(teacherService.getTeacherById(99L)).thenThrow(new ResourceNotFoundException("Teacher not found: 99"));

        mockMvc.perform(get("/teachers/99"))
                .andExpect(status().isNotFound());
    }
}

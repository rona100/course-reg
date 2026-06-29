package com.ron.coursereg.service;

import com.ron.coursereg.entity.Teacher;
import com.ron.coursereg.exception.ResourceNotFoundException;
import com.ron.coursereg.repository.TeacherRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TeacherServiceTest {

    @Mock
    private TeacherRepository teacherRepository;

    @InjectMocks
    private TeacherService teacherService;

    @Test
    void createTeacher_savesAndReturnsTeacher() {
        Teacher teacher = Teacher.builder().name("Alice").email("alice@test.com").build();
        when(teacherRepository.save(teacher)).thenReturn(teacher);

        Teacher result = teacherService.createTeacher(teacher);

        assertThat(result.getName()).isEqualTo("Alice");
        verify(teacherRepository).save(teacher);
    }

    @Test
    void getTeacherById_whenFound_returnsTeacher() {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));

        Teacher result = teacherService.getTeacherById(1L);

        assertThat(result.getName()).isEqualTo("Alice");
    }

    @Test
    void getTeacherById_whenNotFound_throwsResourceNotFoundException() {
        when(teacherRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> teacherService.getTeacherById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void getAllTeachers_returnsAllTeachers() {
        List<Teacher> teachers = List.of(
                Teacher.builder().name("Alice").email("alice@test.com").build(),
                Teacher.builder().name("Bob").email("bob@test.com").build()
        );
        when(teacherRepository.findAll()).thenReturn(teachers);

        List<Teacher> result = teacherService.getAllTeachers();

        assertThat(result).hasSize(2);
    }
}

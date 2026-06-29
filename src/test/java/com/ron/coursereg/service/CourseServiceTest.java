package com.ron.coursereg.service;

import com.ron.coursereg.dto.CourseRequest;
import com.ron.coursereg.entity.Course;
import com.ron.coursereg.entity.Teacher;
import com.ron.coursereg.exception.ResourceNotFoundException;
import com.ron.coursereg.repository.CourseRepository;
import com.ron.coursereg.repository.TeacherRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private TeacherRepository teacherRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void createCourse_whenTeacherFound_savesAndReturnsCourse() {
        Teacher teacher = Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
        CourseRequest request = new CourseRequest("Math", "Calculus", 1L);
        Course savedCourse = Course.builder().id(10L).title("Math").description("Calculus").teacher(teacher).build();

        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));
        when(courseRepository.save(any(Course.class))).thenReturn(savedCourse);

        Course result = courseService.createCourse(request);

        assertThat(result.getTitle()).isEqualTo("Math");
        assertThat(result.getTeacher().getName()).isEqualTo("Alice");
        verify(courseRepository).save(any(Course.class));
    }

    @Test
    void createCourse_whenTeacherNotFound_throwsResourceNotFoundException() {
        when(teacherRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.createCourse(new CourseRequest("Math", "Calculus", 99L)))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void getCourseById_whenNotFound_throwsResourceNotFoundException() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.getCourseById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }
}

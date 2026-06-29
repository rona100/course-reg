package com.ron.basiccrud.service;

import com.ron.basiccrud.entity.Course;
import com.ron.basiccrud.entity.Student;
import com.ron.basiccrud.entity.Teacher;
import com.ron.basiccrud.exception.ResourceNotFoundException;
import com.ron.basiccrud.repository.CourseRepository;
import com.ron.basiccrud.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    private Teacher teacher() {
        return Teacher.builder().id(1L).name("Alice").email("alice@test.com").build();
    }

    private Course course() {
        return Course.builder().id(10L).title("Math").teacher(teacher()).build();
    }

    private Student student() {
        return Student.builder().id(1L).name("Bob").email("bob@test.com").build();
    }

    @Test
    void registerCourse_whenBothExist_addsCourseAndSavesStudent() {
        Student student = student();
        Course course = course();
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseRepository.findById(10L)).thenReturn(Optional.of(course));
        when(studentRepository.save(student)).thenReturn(student);

        studentService.registerCourse(1L, 10L);

        assertThat(student.getCourses()).contains(course);
        verify(studentRepository).save(student);
    }

    @Test
    void registerCourse_whenStudentNotFound_throwsResourceNotFoundException() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.registerCourse(99L, 10L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void registerCourse_whenCourseNotFound_throwsResourceNotFoundException() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student()));
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.registerCourse(1L, 99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void unregisterCourse_whenBothExist_removesCourseAndSavesStudent() {
        Course course = course();
        Student student = student();
        student.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseRepository.findById(10L)).thenReturn(Optional.of(course));
        when(studentRepository.save(student)).thenReturn(student);

        studentService.unregisterCourse(1L, 10L);

        assertThat(student.getCourses()).doesNotContain(course);
        verify(studentRepository).save(student);
    }

    @Test
    void getCoursesForStudent_returnsCourseListFromStudent() {
        Course course = course();
        Student student = student();
        student.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        List<Course> result = studentService.getCoursesForStudent(1L);

        assertThat(result).containsExactlyInAnyOrder(course);
    }

    @Test
    void getStudentById_whenNotFound_throwsResourceNotFoundException() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.getStudentById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }
}

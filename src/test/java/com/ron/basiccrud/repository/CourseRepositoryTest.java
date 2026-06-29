package com.ron.basiccrud.repository;

import com.ron.basiccrud.entity.Course;
import com.ron.basiccrud.entity.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Test
    void givenCourseWithTeacher_whenSave_thenFindById_returnsCourseWithTeacher() {
        Teacher teacher = teacherRepository.save(Teacher.builder().name("Alice").email("alice@test.com").build());
        Course course = Course.builder().title("Math").description("Calculus").teacher(teacher).build();
        Course saved = courseRepository.save(course);

        Optional<Course> found = courseRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Math");
        assertThat(found.get().getTeacher().getName()).isEqualTo("Alice");
    }

    @Test
    void givenTwoCourses_whenFindAll_thenReturnsBoth() {
        Teacher teacher = teacherRepository.save(Teacher.builder().name("Alice").email("alice@test.com").build());
        courseRepository.save(Course.builder().title("Math").teacher(teacher).build());
        courseRepository.save(Course.builder().title("Physics").teacher(teacher).build());

        List<Course> all = courseRepository.findAll();

        assertThat(all).hasSize(2);
    }
}

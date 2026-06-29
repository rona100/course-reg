package com.ron.coursereg.repository;

import com.ron.coursereg.entity.Course;
import com.ron.coursereg.entity.Student;
import com.ron.coursereg.entity.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Test
    void givenStudent_whenSave_thenFindById_returnsStudent() {
        Student student = Student.builder().name("Bob").email("bob@test.com").build();
        Student saved = studentRepository.save(student);

        Optional<Student> found = studentRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Bob");
    }

    @Test
    void givenStudentWithCourse_whenSave_thenCoursesAreAssociated() {
        Teacher teacher = teacherRepository.save(Teacher.builder().name("Alice").email("alice@test.com").build());
        Course course = courseRepository.save(Course.builder().title("Math").teacher(teacher).build());
        Student student = Student.builder().name("Bob").email("bob@test.com").build();
        student.getCourses().add(course);
        Student saved = studentRepository.save(student);

        Student found = studentRepository.findById(saved.getId()).orElseThrow();

        assertThat(found.getCourses()).hasSize(1);
        assertThat(found.getCourses().iterator().next().getTitle()).isEqualTo("Math");
    }

    @Test
    void givenStudentWithCourse_whenRemoveCourse_thenCoursesEmpty() {
        Teacher teacher = teacherRepository.save(Teacher.builder().name("Alice").email("alice@test.com").build());
        Course course = courseRepository.save(Course.builder().title("Math").teacher(teacher).build());
        Student student = Student.builder().name("Bob").email("bob@test.com").build();
        student.getCourses().add(course);
        student = studentRepository.save(student);

        student.getCourses().remove(course);
        studentRepository.save(student);

        Student found = studentRepository.findById(student.getId()).orElseThrow();
        assertThat(found.getCourses()).isEmpty();
    }
}

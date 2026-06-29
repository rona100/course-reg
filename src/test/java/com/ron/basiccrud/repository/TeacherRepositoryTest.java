package com.ron.basiccrud.repository;

import com.ron.basiccrud.entity.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TeacherRepositoryTest {

    @Autowired
    private TeacherRepository teacherRepository;

    @Test
    void givenTeacher_whenSave_thenFindById_returnsTeacher() {
        Teacher teacher = Teacher.builder().name("Alice").email("alice@test.com").build();
        Teacher saved = teacherRepository.save(teacher);

        Optional<Teacher> found = teacherRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Alice");
        assertThat(found.get().getEmail()).isEqualTo("alice@test.com");
    }

    @Test
    void givenTwoTeachers_whenFindAll_thenReturnsBoth() {
        teacherRepository.save(Teacher.builder().name("Alice").email("alice@test.com").build());
        teacherRepository.save(Teacher.builder().name("Bob").email("bob@test.com").build());

        List<Teacher> all = teacherRepository.findAll();

        assertThat(all).hasSize(2);
    }

    @Test
    void givenTeacher_whenDelete_thenFindById_returnsEmpty() {
        Teacher teacher = teacherRepository.save(Teacher.builder().name("Alice").email("alice@test.com").build());

        teacherRepository.deleteById(teacher.getId());

        assertThat(teacherRepository.findById(teacher.getId())).isEmpty();
    }
}

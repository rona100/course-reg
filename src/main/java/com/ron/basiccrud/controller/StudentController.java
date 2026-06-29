package com.ron.basiccrud.controller;

import com.ron.basiccrud.entity.Course;
import com.ron.basiccrud.entity.Student;
import com.ron.basiccrud.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/{id}/courses")
    public List<Course> getCoursesForStudent(@PathVariable Long id) {
        return studentService.getCoursesForStudent(id);
    }

    @PostMapping("/{id}/courses/{courseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void enroll(@PathVariable Long id, @PathVariable Long courseId) {
        studentService.registerCourse(id, courseId);
    }

    @DeleteMapping("/{id}/courses/{courseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unenroll(@PathVariable Long id, @PathVariable Long courseId) {
        studentService.unregisterCourse(id, courseId);
    }
}

package com.tamal.springjpa;

import com.tamal.springjpa.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/getStudent")
    public List<Student> getStudents() {
        return studentRepository.findAll();

    }

    @PostMapping("/saveStudent")
    public Student saveStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

}

package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Service;

import java.util.List;

// This class will handle practically all the CRUD Operations
@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo=repo;
    }
    // getAll() =  user-defined | findAll() = built-in
    // Display all students
    public List<Student> getAll(){
        return repo.findAll(); // It is same as SELECT * FROM student;
    }
    // To fetch student by id
    public Student getById(Long id){
        // Throwing an exception if an id is not found
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }
    // CREATE | UPDATE
    // To register(add) students [Will save students to the database]
    public void save(Student student){
        repo.save(student);
    }
    // To delete student by id
    public void delete(Long id){
        repo.deleteById(id);
    }
}

package com.snpsu.StudentManagementCRUD;

import org.springframework.data.jpa.repository.JpaRepository;

// Repository is always an interface, not a class
// JPA helps to connect to the database & perform operations
// It helps with lots of built-in methods that are used for CRUD operations
public interface StudentRepository extends JpaRepository<Student, Long> {

}

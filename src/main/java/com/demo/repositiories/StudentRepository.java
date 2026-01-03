package com.demo.repositiories;

import org.springframework.data.repository.CrudRepository;

import com.demo.entities.Student;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends CrudRepository<Student, Long> {

}

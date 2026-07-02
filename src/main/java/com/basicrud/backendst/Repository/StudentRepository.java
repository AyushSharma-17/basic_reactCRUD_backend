package com.basicrud.backendst.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.basicrud.backendst.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}

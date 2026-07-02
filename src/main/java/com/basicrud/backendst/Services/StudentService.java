package com.basicrud.backendst.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.basicrud.backendst.Repository.StudentRepository;
import com.basicrud.backendst.entity.Student;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // create a student record
    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public Optional<Student> getById(Integer id) {
        return repo.findById(id);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

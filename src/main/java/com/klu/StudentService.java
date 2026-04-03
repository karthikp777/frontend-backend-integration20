package com.klu;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // GET ALL
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // GET BY ID
    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // SAVE / ADD
    public Student saveStudent(Student s) {
        return repo.save(s);
    }

    // UPDATE
    public Student updateStudent(Long id, Student s) {
        Student existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(s.getName());
            existing.setCourse(s.getCourse());
            return repo.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}


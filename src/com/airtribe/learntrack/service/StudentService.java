package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        if (InputValidator.isNullOrEmpty(firstName) || InputValidator.isNullOrEmpty(lastName)) {
            throw new InvalidInputException("First name and last name are required.");
        }
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        studentRepository.add(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String batch) {
        return addStudent(firstName, lastName, null, batch);
    }

    public List<Student> viewAllStudents() {
        return studentRepository.findAll();
    }

    public Student searchStudentById(int id) {
        return studentRepository.findById(id);
    }

    public void deactivateStudent(int id) {
        Student student = studentRepository.findById(id);
        student.setActive(false);
    }
}
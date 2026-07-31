package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        // Check student exists and is active
        Student student = studentRepository.findById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll: Student with ID " + studentId + " is inactive.");
        }

        // Check course exists and is active
        Course course = courseRepository.findById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll: Course with ID " + courseId + " is inactive.");
        }

        // Check for duplicate active enrollment
        List<Enrollment> existing = enrollmentRepository.findByStudentId(studentId);
        for (Enrollment e : existing) {
            if (e.getCourseId() == courseId && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("Student " + studentId +
                        " is already actively enrolled in Course " + courseId + ".");
            }
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollmentRepository.add(enrollment);
        return enrollment;
    }

    public List<Enrollment> viewEnrollmentsByStudent(int studentId) {
        // Verify student exists — throws EntityNotFoundException if not
        studentRepository.findById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    public void markAsCompleted(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);

        if (enrollment.getStatus() == EnrollmentStatus.COMPLETED) {
            throw new InvalidInputException("Enrollment " + enrollmentId + " is already completed.");
        }
        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) {
            throw new InvalidInputException("Cannot complete a cancelled enrollment (ID: " + enrollmentId + ").");
        }

        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }

    public void cancelEnrollment(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);

        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) {
            throw new InvalidInputException("Enrollment " + enrollmentId + " is already cancelled.");
        }
        if (enrollment.getStatus() == EnrollmentStatus.COMPLETED) {
            throw new InvalidInputException("Cannot cancel a completed enrollment (ID: " + enrollmentId + ").");
        }

        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }
}
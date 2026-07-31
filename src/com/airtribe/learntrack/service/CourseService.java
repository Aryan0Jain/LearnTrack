package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        if (InputValidator.isNullOrEmpty(courseName)) {
            throw new InvalidInputException("Course name is required.");
        }
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be greater than 0 weeks.");
        }
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courseRepository.add(course);
        return course;
    }

    public List<Course> viewAllCourses() {
        return courseRepository.findAll();
    }

    public void activateCourse(int id) {
        Course course = courseRepository.findById(id);
        if (course.isActive()) {
            throw new InvalidInputException("Course with ID " + id + " is already active.");
        }
        course.setActive(true);
    }

    public void deactivateCourse(int id) {
        Course course = courseRepository.findById(id);
        if (!course.isActive()) {
            throw new InvalidInputException("Course with ID " + id + " is already inactive.");
        }
        course.setActive(false);
    }
}
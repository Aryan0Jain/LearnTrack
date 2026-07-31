package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CourseRepository {
    private final ArrayList<Course> courses = new ArrayList<>();

    public void add(Course course) {
        courses.add(course);
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found.");
    }

    public List<Course> findAll() {
        return Collections.unmodifiableList(courses);
    }

    public boolean existsById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
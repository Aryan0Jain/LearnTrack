package com.airtribe.learntrack.constants;

public final class MenuOptions {
    private MenuOptions() {}
    public static final String MAIN_MENU =
            "\n=== LearnTrack Main Menu ===\n" +
                    "1. Student Management\n" +
                    "2. Course Management\n" +
                    "3. Enrollment Management\n" +
                    "4. Exit\n" +
                    "Choose an option: ";

    public static final String STUDENT_MENU =
            "\n--- Student Management ---\n" +
                    "1. Add New Student\n" +
                    "2. View All Students\n" +
                    "3. Search Student by ID\n" +
                    "4. Deactivate a Student\n" +
                    "5. Back to Main Menu\n" +
                    "Choose an option: ";

    public static final String COURSE_MENU =
            "\n--- Course Management ---\n" +
                    "1. Add New Course\n" +
                    "2. View All Courses\n" +
                    "3. Activate a Course\n" +
                    "4. Deactivate a Course\n" +
                    "5. Back to Main Menu\n" +
                    "Choose an option: ";

    public static final String ENROLLMENT_MENU =
            "\n--- Enrollment Management ---\n" +
                    "1. Enroll Student in Course\n" +
                    "2. View Enrollments by Student\n" +
                    "3. Mark Enrollment as Completed\n" +
                    "4. Cancel Enrollment\n" +
                    "5. Back to Main Menu\n" +
                    "Choose an option: ";
}
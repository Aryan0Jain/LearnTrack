# LearnTrack — Student & Course Management System

A console-based Student & Course Management System built with Core Java.
Demonstrates OOP principles, collections, exception handling, and clean code design.

## Features
- **Student Management:** Add, view, search, and deactivate students.
- **Course Management:** Add, view, activate/deactivate courses.
- **Enrollment Management:** Enroll students in courses, view enrollments,
  mark as completed or cancelled.

## How to Run

### Using IntelliJ IDEA
1. Open the project in IntelliJ IDEA.
2. Navigate to `src/com/airtribe/learntrack/Main.java`.
3. Right-click inside the file → Run 'Main.main()'.
4. Interact with the application in the Run panel.

### Using Terminal
1. Open a terminal in the project root.
2. Compile: `javac -d out src/com/airtribe/learntrack/**/*.java`
3. Run: `java -cp out com.airtribe.learntrack.Main`

## Project Structure
- `entity/` — Data classes (Person, Student, Course, Enrollment)
- `repository/` — In-memory data storage using ArrayList
- `service/` — Business logic layer
- `exception/` — Custom exceptions
- `util/` — Helper utilities (IdGenerator, InputValidator)
- `constants/` — Menu text and app constants
- `enums/` — EnrollmentStatus, CourseStatus
- `docs/` — Setup instructions, JVM basics, design notes
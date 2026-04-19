package edu.its206;

import java.util.ArrayList;

// This class stores information about a course
// It also handles enrolling students and checking prerequisites
public class Course {

    // Course details
    private String courseCode;
    private String courseName;
    private int maxCapacity;

    // List of students who are enrolled
    private ArrayList<Student> enrolledStudents;

    // Prerequisite course - students must complete this first before enrolling
    // This can be null if there is no prerequisite
    private Course prerequisite;

    // Constructor - sets up the course when created (no prerequisite by default)
    public Course(String courseCode, String courseName, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = new ArrayList<>();
        this.prerequisite = null;
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public ArrayList<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public Course getPrerequisite() {
        return prerequisite;
    }

    // Setters
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    // Set a prerequisite course for this course
    public void setPrerequisite(Course prerequisite) {
        this.prerequisite = prerequisite;
    }

    // Checks if the course still has space
    public boolean hasSpace() {
        return enrolledStudents.size() < maxCapacity;
    }

    // Checks if a student is already enrolled in this course
    public boolean isAlreadyEnrolled(Student student) {
        for (Student s : enrolledStudents) {
            if (s.getStudentId().equals(student.getStudentId())) {
                return true;
            }
        }
        return false;
    }

    // PERSONALISED EXTENSION - Prerequisite Check
    // Checks if the student has completed the prerequisite course
    // A student is considered to have completed a course if they are enrolled in it
    public boolean hasCompletedPrerequisite(Student student) {
        // If there is no prerequisite, the student can always enrol
        if (prerequisite == null) {
            return true;
        }

        // Check if the student is enrolled in the prerequisite course
        for (Student s : prerequisite.getEnrolledStudents()) {
            if (s.getStudentId().equals(student.getStudentId())) {
                return true;
            }
        }

        // Student has not completed the prerequisite
        return false;
    }

    // Tries to enrol a student into this course
    // Returns a message explaining the result
    public String enrolStudent(Student student) {

        // Check if the student is already enrolled
        if (isAlreadyEnrolled(student)) {
            return "already enrolled";
        }

        // PERSONALISED EXTENSION - Check prerequisite before enrolling
        if (!hasCompletedPrerequisite(student)) {
            return "prerequisite not met - must complete " + prerequisite.getCourseName() + " first";
        }

        // Check if the course has space
        if (!hasSpace()) {
            return "course is full";
        }

        // All checks passed - enrol the student
        enrolledStudents.add(student);
        return "enrolled";
    }

    // Prints the course details to the screen
    public void displayCourseDetails() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Max Capacity: " + maxCapacity);
        System.out.println("Currently Enrolled: " + enrolledStudents.size() + "/" + maxCapacity);

        // Show prerequisite if there is one
        if (prerequisite != null) {
            System.out.println("Prerequisite: " + prerequisite.getCourseName() + " (" + prerequisite.getCourseCode() + ")");
        } else {
            System.out.println("Prerequisite: None");
        }
    }
}

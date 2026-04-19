package edu.its206;

import java.time.LocalDate;

// This class represents an enrolment record
// It links a student to a course and saves the date
public class Enrolment {

    private Student student;
    private Course course;
    private String enrolmentDate;

    // Constructor - saves the student, course and today's date
    public Enrolment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrolmentDate = LocalDate.now().toString();
    }

    // Getters
    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public String getEnrolmentDate() {
        return enrolmentDate;
    }

    // This method tries to enrol the student into the course
    public String createEnrolment() {
        return course.enrolStudent(student);
    }

    // Prints the enrolment details to the screen
    public void displayEnrolmentDetails() {
        System.out.println("Student: " + student.getName() + " (ID: " + student.getStudentId() + ")");
        System.out.println("Course: " + course.getCourseName() + " (" + course.getCourseCode() + ")");
        System.out.println("Date: " + enrolmentDate);
    }
}

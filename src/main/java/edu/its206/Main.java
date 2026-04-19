package edu.its206;

import java.util.ArrayList;

// Main class - this is where the program starts
// It creates students, courses and enrolments to test the system
// PERSONALISED EXTENSION: Prerequisite check is demonstrated here
// Students must complete CS101 before they can enrol in DB201
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Student Enrolment System ===");
        System.out.println();

        // Create 3 students
        Student student1 = new Student("S100480", "Alice Johnson", "alice@university.edu");
        Student student2 = new Student("S100481", "Bob Smith", "bob@university.edu");
        Student student3 = new Student("S100482", "Carol White", "carol@university.edu");

        // Show student info
        System.out.println("--- Students ---");
        student1.displayStudentInfo();
        System.out.println();
        student2.displayStudentInfo();
        System.out.println();
        student3.displayStudentInfo();
        System.out.println();

        // Create 2 courses
        Course course1 = new Course("CS101", "Introduction to Programming", 5);
        Course course2 = new Course("DB201", "Database Systems", 5);

        // PERSONALISED EXTENSION - Set CS101 as a prerequisite for DB201
        // This means students must be enrolled in CS101 before they can join DB201
        course2.setPrerequisite(course1);

        // Show course info
        System.out.println("--- Courses ---");
        course1.displayCourseDetails();
        System.out.println();
        course2.displayCourseDetails();
        System.out.println();

        // List to keep track of all successful enrolments
        ArrayList<Enrolment> allEnrolments = new ArrayList<>();

        // Enrol students into courses
        System.out.println("--- Processing Enrolments ---");

        // Alice enrols in CS101 first (no prerequisite needed)
        enrolStudent(student1, course1, allEnrolments);

        // Alice tries to enrol in DB201 - she has done CS101 so it should work
        enrolStudent(student1, course2, allEnrolments);

        // Bob enrols in CS101
        enrolStudent(student2, course1, allEnrolments);

        // Carol tries to enrol in DB201 without doing CS101 first - should be blocked
        enrolStudent(student3, course2, allEnrolments);

        // Carol enrols in CS101 first
        enrolStudent(student3, course1, allEnrolments);

        // Carol tries DB201 again - now she has the prerequisite
        enrolStudent(student3, course2, allEnrolments);

        // Try enrolling Alice into CS101 again - already enrolled
        enrolStudent(student1, course1, allEnrolments);

        System.out.println();

        // Show all enrolment records
        System.out.println("--- All Enrolments ---");
        int count = 1;
        for (Enrolment e : allEnrolments) {
            System.out.println("Enrolment #" + count);
            e.displayEnrolmentDetails();
            System.out.println();
            count++;
        }

        // Show final course status
        System.out.println("--- Final Course Status ---");
        System.out.println("Course 1:");
        course1.displayCourseDetails();
        System.out.println();
        System.out.println("Course 2:");
        course2.displayCourseDetails();

        System.out.println();
        System.out.println("=== Program Finished ===");
    }

    // Helper method to enrol a student and print the result
    public static void enrolStudent(Student student, Course course, ArrayList<Enrolment> allEnrolments) {
        Enrolment enrolment = new Enrolment(student, course);
        String result = enrolment.createEnrolment();

        System.out.println(student.getName() + " -> " + course.getCourseName() + ": " + result);

        // Only save the enrolment if the student was successfully enrolled
        if (result.equals("enrolled")) {
            allEnrolments.add(enrolment);
        }
    }
}

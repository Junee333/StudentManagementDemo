
package com.demo;

public class App {

    public static void main(String[] args) {

        String studentName = "Rahul";
        int rollNumber = 101;

        int subject1 = 85;
        int subject2 = 90;
        int subject3 = 80;

        double average = (subject1 + subject2 + subject3) / 3.0;

        System.out.println("================================");
        System.out.println("     STUDENT MANAGEMENT DEMO");
        System.out.println("================================");

        System.out.println("Student Name : " + studentName);
        System.out.println("Roll Number  : " + rollNumber);

        System.out.println("Subject 1    : " + subject1);
        System.out.println("Subject 2    : " + subject2);
        System.out.println("Subject 3    : " + subject3);

        System.out.println("--------------------------------");
        System.out.println("Average Marks: " + average);

        if (average >= 40) {
            System.out.println("Result       : PASS");
        } else {
            System.out.println("Result       : FAIL");
        }

        System.out.println("================================");
    }
}

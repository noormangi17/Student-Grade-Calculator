import java.util.InputMismatchException;
import java.util.Scanner;

public class DecodeLabs_Java_P2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalSubjects = 0;
        double totalMarks = 0;
        double percentage;
        double average;
        char grade;
        String result;
        String remarks;

        System.out.println("==================================================");
        System.out.println("          STUDENT GRADE CALCULATOR");
        System.out.println("==================================================");
        System.out.println(" Calculate Total Marks, Percentage & Grade");
        System.out.println("==================================================");

        // Input Number of Subjects
        while (true) {
            try {
                System.out.print("\nEnter Number of Subjects: ");
                totalSubjects = sc.nextInt();

                if (totalSubjects <= 0) {
                    System.out.println("Number of subjects must be greater than 0.");
                } else {
                    break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid Input! Please enter a valid number.");
                sc.next();
            }
        }

        double[] subjectMarks = new double[totalSubjects];

        // Input Marks
        for (int i = 0; i < totalSubjects; i++) {

            while (true) {

                try {

                    System.out.print("Enter Marks of Subject " + (i + 1) + " (0-100): ");
                    subjectMarks[i] = sc.nextDouble();

                    if (subjectMarks[i] < 0 || subjectMarks[i] > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                    } else {
                        totalMarks += subjectMarks[i];
                        break;
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Invalid Input! Please enter numeric marks.");
                    sc.next();
                }

            }
        }

        average = totalMarks / totalSubjects;
        percentage = average;

        // Grade Calculation
        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Pass / Fail
        if (grade != 'F') {
            result = "PASS";
        } else {
            result = "FAIL";
        }

        // Remarks
        if (grade == 'A') {
            remarks = "Outstanding Performance!";
        } else if (grade == 'B') {
            remarks = "Very Good!";
        } else if (grade == 'C') {
            remarks = "Good Job!";
        } else if (grade == 'D') {
            remarks = "Needs Improvement.";
        } else {
            remarks = "Better Luck Next Time.";
        }

        // Result
        System.out.println("\n==================================================");
        System.out.println("                RESULT SUMMARY");
        System.out.println("==================================================");
        System.out.println("Number of Subjects : " + totalSubjects);
        System.out.printf("Total Marks        : %.0f%n", totalMarks);
        System.out.printf("Average            : %.2f%n", average);
        System.out.printf("Percentage         : %.2f%%%n", percentage);
        System.out.println("Grade              : " + grade);
        System.out.println("Result             : " + result);
        System.out.println("Remarks            : " + remarks);
        System.out.println("==================================================");
        System.out.println("     Thank You for Using the Program!");
        System.out.println("==================================================");

        sc.close();
    }
}
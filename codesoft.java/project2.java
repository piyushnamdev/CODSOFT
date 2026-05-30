//Task 2 - Student Grade Calculator.

import java.util.Scanner;

public class project2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of Subjects : ");

        int numSubjects = sc.nextInt();

        double totalMarks = 0;

        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks for subject" + i + "(out of 100) :");
            double marks = sc.nextDouble();
            totalMarks += marks;
        }

        // Calculate Average Percentage

        double averagePercentage = totalMarks / numSubjects;

        // Grade calculation

        String grade;

        if (averagePercentage >= 90) {
            grade = "A+";
        } else if (averagePercentage >= 80) {
            grade = "A";

        } else if (averagePercentage >= 70) {
            grade = "B";

        } else if (averagePercentage >= 60) {
            grade = "C";

        } else if (averagePercentage >= 80) {
            grade = "D";

        } else {
            grade = "F";
        }

        // Display Results

        System.out.println("-----Result-----");
        System.out.println("Total Marks : " + totalMarks);
        System.out.println("Average Percentage: " + averagePercentage + " %");
        System.out.println("Grade : " + grade);

    }
}

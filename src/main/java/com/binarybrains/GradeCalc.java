package com.binarybrains;
import java.util.Scanner;

public class GradeCalc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        System.out.println();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        String[] subjectName = new String[n];
        int[] marksGot = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter subject name: ");
            subjectName[i] = sc.next();

            System.out.print("Enter marks for " + subjectName[i] + " (out of 100): ");
            marksGot[i] = sc.nextInt();

            // just making sure user doesn't enter wrong marks
            while (marksGot[i] < 0 || marksGot[i] > 100) {
                System.out.print("Invalid! Please enter marks between 0 to 100: ");
                marksGot[i] = sc.nextInt();
            }

            total += marksGot[i];
        }

        double avg = (double) total / n;

        // grade logic
        String grade;
        if (avg >= 90) {
            grade = "A+";
        } else if (avg >= 80) {
            grade = "A";
        } else if (avg >= 70) {
            grade = "B";
        } else if (avg >= 60) {
            grade = "C";
        } else if (avg >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }


        System.out.println();
        System.out.println("-------- Result --------");
        for (int i = 0; i < n; i++) {
            System.out.println(subjectName[i] + " : " + marksGot[i]);
        }
        System.out.println();
        System.out.println("Total Marks     : " + total + " / " + (n * 100));
        System.out.println("Average         : " + String.format("%.2f", avg) + "%");
        System.out.println("Grade           : " + grade);
        System.out.println("------------------------");

        sc.close();
    }
}
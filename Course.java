
import java.util.Scanner;

class Student {

    String[] name = new String[50];
    String[] course = new String[50];
    int[] duration = new int[50];
    double[] fees = new double[50];

    int count = 0;

    Student() {
        System.out.println("Course Enrollment System");
    }

    void enroll() {

        Scanner sc = new Scanner(System.in);

        if (count >= 50) {
            System.out.println("Enrollment Limit Reached!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String n = sc.nextLine();

        System.out.println("\n1. Java - 5000");
        System.out.println("2. Python - 4000");
        System.out.println("3. Web Development - 6000");
        System.out.println("4. AI Development - 8000");
        System.out.println("5. MySQL - 4000");
        System.out.println("6. C Programming - 3500");
        System.out.println("7. C++ - 4000");

        System.out.print("Choose Course: ");
        int ch = sc.nextInt();

        String c = "";
        double fee = 0;

        if (ch == 1) {
            c = "Java";
            fee = 5000;
        }
        else if (ch == 2) {
            c = "Python";
            fee = 4000;
        }
        else if (ch == 3) {
            c = "Web Development";
            fee = 6000;
        }
        else if (ch == 4) {
            c = "AI Development";
            fee = 8000;
        }
        else if (ch == 5) {
            c = "MySQL";
            fee = 4000;
        }
        else if (ch == 6) {
            c = "C Programming";
            fee = 3500;
        }
        else if (ch == 7) {
            c = "C++";
            fee = 4000;
        }
        else {
            System.out.println("Invalid Course!");
            return;
        }

        System.out.print("Enter Duration (Months): ");
        int month = sc.nextInt();

        if (month <= 0) {
            System.out.println("Invalid Duration!");
            return;
        }

        double originalFee = fee * month;
        double discount = 0;

        if (month > 6) {
            discount = originalFee * 15 / 100;
        }

        name[count] = n;
        course[count] = c;
        duration[count] = month;
        fees[count] = originalFee - discount;

        System.out.println("\n----- Fee Details -----");
        System.out.println("Course: " + c);
        System.out.println("Duration: " + month + " Months");
        System.out.println("Per Month Fee: " + fee);
        System.out.println("Original Fee: " + originalFee);
        System.out.println("Discount: " + discount);
        System.out.println("Final Fee: " + fees[count]);

        count++;

        System.out.println("Enrollment Successful!");
    }

    void highLow() {

        if (count == 0) {
            System.out.println("No Student Records!");
            return;
        }

        int max = 0;
        int min = 0;
        int i = 1;

        while (i < count) {

            if (fees[i] > fees[max]) {
                max = i;
            }

            if (fees[i] < fees[min]) {
                min = i;
            }

            i++;
        }

        System.out.println("\nHighest Fee Student: " + name[max]);
        System.out.println("Course: " + course[max]);
        System.out.println("Fee: " + fees[max]);

        System.out.println("\nLowest Fee Student: " + name[min]);
        System.out.println("Course: " + course[min]);
        System.out.println("Fee: " + fees[min]);
    }

    void courseStrength() {

        if (count == 0) {
            System.out.println("No Student Records!");
            return;
        }

        String[] list = {
            "Java", "Python", "Web Development",
            "AI Development", "MySQL",
            "C Programming", "C++"
        };

        System.out.println("\nCourse Strength:");

        for (int i = 0; i < 7; i++) {

            int strength = 0;

            for (int j = 0; j < count; j++) {

                if (course[j].equals(list[i])) {
                    strength++;
                }
            }

            System.out.println(list[i] + ": " + strength + " Students");
        }
    }
}

public class Course {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n1. Student Enrollment");
            System.out.println("2. Highest & Lowest Fee Student");
            System.out.println("3. Course Strength");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine();
                s.enroll();
            }
            else if (choice == 2) {
                s.highLow();
            }
            else if (choice == 3) {
                s.courseStrength();
            }
            else if (choice == 4) {
                System.out.println("Thank You!");
            }
            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}

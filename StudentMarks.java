import java.util.Scanner;

class Student {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;
        float avg;

        System.out.println("Enter 5 subject marks:");

        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        avg = total / 5.0f;

        System.out.println("Total Marks = " + total);
        System.out.println("Average = " + avg);


        sc.close();
    }
}
import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Student Grade Calculator =====");

        int sub1 = getValidMarks(sc, "Subject 1");
        int sub2 = getValidMarks(sc, "Subject 2");
        int sub3 = getValidMarks(sc, "Subject 3");
        int sub4 = getValidMarks(sc, "Subject 4");
        int sub5 = getValidMarks(sc, "Subject 5");

        int total = sub1 + sub2 + sub3 + sub4 + sub5;
        double average = total / 5.0;

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average Percentage: " + average);

        if (average >= 90) {
            System.out.println("Grade: A");
        } 
        else if (average >= 80) {
            System.out.println("Grade: B");
        } 
        else if (average >= 70) {
            System.out.println("Grade: C");
        } 
        else if (average >= 60) {
            System.out.println("Grade: D");
        } 
        else {
            System.out.println("Grade: F");
        }

        sc.close();
    }

    public static int getValidMarks(Scanner sc, String subjectName) {

        int marks;

        while (true) {
            System.out.print("Enter marks for " + subjectName + " (0-100): ");

            if (sc.hasNextInt()) {
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }
            } else {
                System.out.println("Invalid input! Enter numbers only.");
                sc.next();
            }
        }

        return marks;
    }
}

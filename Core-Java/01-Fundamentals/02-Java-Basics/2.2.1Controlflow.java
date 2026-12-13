import java.util.Scanner;

public class Controlflow{
    public static void main(String[] args){
        try(Scanner input = new Scanner(System.in)){
             System.out.print("Enter marks (0-100): ");
            int marks = input.nextInt();

            // 1. if: Reject marks outside the allowed range.
            if(marks<0 || marks >100){
                 System.out.println("Invalid marks");
                return;
            }
            // 2. if-else: Choose between pass and fail.
            if (marks >= 40) {
                System.out.println("Result: Pass");
            } else {
                System.out.println("Result: Fail");
            }

            // 3. Nested if: Check for a perfect score within the distinction range.
            if (marks >= 90) {
                System.out.println("Distinction");
                if (marks == 100) {
                    System.out.println("Perfect score!");
                }
            }

              // 4. if-else if-else ladder: Assign the first matching grade.
            char grade;
            if (marks >= 90) {
                grade = 'A';
            } else if (marks >= 75) {
                grade = 'B';
            } else if (marks >= 60) {
                grade = 'C';
            } else if (marks >= 40) {
                grade = 'D';
            } else {
                grade = 'F';
            }
            System.out.println("Grade: " + grade);

            // 5. switch: Choose feedback based on the grade.
            switch (grade) {
                case 'A':
                    System.out.println("Feedback: Excellent");
                    break;
                case 'B':
                    System.out.println("Feedback: Very good");
                    break;
                case 'C':
                    System.out.println("Feedback: Good");
                    break;
                case 'D':
                    System.out.println("Feedback: Keep practicing");
                    break;
                default:
                    System.out.println("Feedback: Review the basics");
            }
                // 6. Ternary operator: Choose an eligibility label.
            String scholarship = (marks >= 90) ? "Eligible" : "Not eligible";
            System.out.println("Scholarship: " + scholarship);


        

        }
    }
}
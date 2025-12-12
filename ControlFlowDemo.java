import java.util.Scanner;

public class ControlFlowDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        // If-else grading
        if (marks >= 90) 
            System.out.println("A Grade");
        else if (marks >= 75) 
            System.out.println("B Grade");
        else if (marks >= 60) 
            System.out.println("C Grade");
        else 
            System.out.println("Fail");

        // Switch-case grading
        int key = marks / 10;
        switch (key) {
            case 10:
            case 9:
                System.out.println("A");
                break;
            case 8:
                System.out.println("B");
                break;
            case 7:
                System.out.println("C");
                break;
            default:
                System.out.println("Fail");
        }

        sc.close();
    }
}

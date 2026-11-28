import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();

        System.out.print("Enter Student ID: ");
        s1.id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter Department: ");
        s1.department = sc.nextLine();

        System.out.print("Enter Age: ");
        s1.age = sc.nextInt();

        System.out.println("\n--- Student Details ---");

        s1.displayDetails();

        sc.close();
    }
}
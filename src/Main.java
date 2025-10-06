// Main.java
// Entry point - menu-driven console application

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner scanner = new Scanner(System.in);
        int select;

        do {
            System.out.println("==== Employee Management System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your request: ");

            select = scanner.nextInt();

            switch (select) {
                case 1 -> service.addEmployee();
                case 2 -> service.viewEmployees();
                case 3 -> service.updateEmployee();
                case 4 -> service.deleteEmployee();
                case 5 -> System.out.println("Exiting, Goodbye!");
                default -> System.out.println("Invalid request, please try again.");
            }
        } while (select != 5);
    }
}

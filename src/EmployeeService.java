import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeService {
    private ArrayList<Employee> employees = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private final String FILE_NAME = "employees.txt"; // file to save/load employees

    // Constructor: load employees when the program starts
    public EmployeeService() {
        loadFromFile();
    }

    // Add a new employee
    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();

        employees.add(new Employee(id, name, department, salary));
        System.out.println("Employee added successfully!");

        saveToFile(); // save after adding
    }

    // View all employees
    public void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("--- Employee List ---");
            for (Employee emp : employees) {
                System.out.println(emp);
            }
            System.out.println();
        }
    }

    // Update employee details (except ID)
    public void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                System.out.print("Enter new Name (press Enter to keep unchanged): ");
                String newName = scanner.nextLine();
                if (!newName.isEmpty()) {
                    emp.setName(newName); // update only if user typed something
                }

                System.out.print("Enter new Department (press Enter to keep unchanged): ");
                String newDept = scanner.nextLine();
                if (!newDept.isEmpty()) {
                    emp.setDepartment(newDept); // update only if user typed something
                }

                System.out.print("Enter new Salary (0 to keep unchanged): ");
                double newSalary = scanner.nextDouble();
                if (newSalary != 0) {
                    emp.setSalary(newSalary); // update only if user typed a value
                }

                System.out.println("Employee updated successfully!");
                saveToFile(); // save changes
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    // Delete employee
    public void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = scanner.nextInt();

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                employees.remove(emp);
                System.out.println("Employee deleted successfully!");
                saveToFile(); // save after deletion
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    // Save all employees to file
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                String line = emp.getId() + "," + emp.getName() + "," + emp.getDepartment() + "," + emp.getSalary();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    // Load all employees from file
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String department = parts[2];
                    double salary = Double.parseDouble(parts[3]);
                    employees.add(new Employee(id, name, department, salary));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading from file: " + e.getMessage());
        }
    }
}

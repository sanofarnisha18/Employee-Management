package in.kce.main;

import java.util.List;
import java.util.Scanner;
import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();  // 👈 create once

        System.out.println("Employee Management\n"
                + "1. Store Employee\n"
                + "2. Update Employee\n"
                + "3. Fetch one Employee\n"
                + "4. Fetch All Employee\n"
                + "5. Delete Employee");
        int option = sc.nextInt();

        switch (option) {
            case 1: {
                System.out.print("Enter EmpId: ");
                int empId = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter EmpName: ");
                String empName = sc.nextLine();
                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                boolean result = service.saveEmployee(empId, empName, designation);
                System.out.println(result ? "Employee saved successfully!" : "Failed");
                break;
            }
            case 2: {
                System.out.print("Enter EmpId to update: ");
                int empId = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter new EmpName: ");
                String empName = sc.nextLine();
                System.out.print("Enter new Designation: ");
                String designation = sc.nextLine();

                boolean result = service.updateEmployee(empId, empName, designation);
                System.out.println(result ? "Employee updated successfully!" : "Failed to update");
                break;
            }
            case 3: {
                System.out.print("Enter EmpId to fetch: ");
                int empId = sc.nextInt();
                Employee emp = service.getEmployeeById(empId);
                if (emp != null) {
                    System.out.println("ID: " + emp.getEmpId());
                    System.out.println("Name: " + emp.getEmpName());
                    System.out.println("Designation: " + emp.getDesignation());
                } else {
                    System.out.println("Employee not found.");
                }
                break;
            }
            case 4: {
                List<Employee> employees = service.getAllEmployees(); 
                if (employees.isEmpty()) {
                    System.out.println("No employees found.");
                } else {
                    for (Employee emp : employees) {
                        System.out.println(emp.getEmpId() + " " + emp.getEmpName() + " " + emp.getDesignation());
                    }
                }
                break;
            }
            case 5: {
                System.out.print("Enter EmpId to delete: ");
                int empId = sc.nextInt();
                boolean result = service.deleteEmployee(empId);
                System.out.println(result ? "Employee deleted successfully!" : "Failed to delete");
                break;
            }
            default:
                System.out.println("Invalid option!");
        }

        sc.close();
    }
}

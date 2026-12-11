package employee;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    	DBConnection.getConnection();

        ArrayList<Employee> employees = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search by Department");
            System.out.println("7. Highest Salary");
            System.out.println("8. Total Employees");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                if (id <= 0) {
                    System.out.println("Employee ID must be greater than 0!");
                    break;
                }

                System.out.print("Enter Employee Name: ");
                sc.nextLine();
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.next();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                if (salary <= 0) {
                    System.out.println("Salary must be greater than 0!");
                    break;
                }

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "INSERT INTO employees " +
                                   "(employee_id, employee_name, department, salary) " +
                                   "VALUES (?, ?, ?, ?)";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, department);
                    ps.setDouble(4, salary);

                    ps.executeUpdate();

                    System.out.println("Employee added successfully to database!");

                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while adding employee!");
                    e.printStackTrace();
                }

                break;
               

            case 2:

                System.out.println("\n===== ALL EMPLOYEES =====");

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM employees";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    java.sql.ResultSet rs = ps.executeQuery();

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println("Employee ID: " + rs.getInt("employee_id"));
                        System.out.println("Employee Name: " + rs.getString("employee_name"));
                        System.out.println("Department: " + rs.getString("department"));
                        System.out.println("Salary: " + rs.getDouble("salary"));

                        System.out.println("----------------------");
                    }

                    if (!found) {
                        System.out.println("No employees found!");
                    }

                    rs.close();
                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while fetching employees!");
                    e.printStackTrace();
                }

                break;

            case 3:

                System.out.print("Enter Employee ID to search: ");
                int searchId = sc.nextInt();

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM employees WHERE employee_id = ?";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    ps.setInt(1, searchId);

                    java.sql.ResultSet rs = ps.executeQuery();

                    if (rs.next()) {

                        System.out.println("\n===== EMPLOYEE FOUND =====");

                        System.out.println("Employee ID: " + rs.getInt("employee_id"));
                        System.out.println("Employee Name: " + rs.getString("employee_name"));
                        System.out.println("Department: " + rs.getString("department"));
                        System.out.println("Salary: " + rs.getDouble("salary"));

                    } else {

                        System.out.println("Employee not found!");

                    }

                    rs.close();
                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while searching employee!");
                    e.printStackTrace();
                }

                break;
            case 4:

                System.out.print("Enter Employee ID to update: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Name: ");
                sc.nextLine();
                String newName = sc.nextLine();

                System.out.print("Enter New Department: ");
                String newDepartment = sc.next();

                System.out.print("Enter New Salary: ");
                double newSalary = sc.nextDouble();

                if (newSalary <= 0) {
                    System.out.println("Salary must be greater than 0!");
                    break;
                }

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "UPDATE employees " +
                                   "SET employee_name = ?, department = ?, salary = ? " +
                                   "WHERE employee_id = ?";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, newName);
                    ps.setString(2, newDepartment);
                    ps.setDouble(3, newSalary);
                    ps.setInt(4, updateId);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Employee updated successfully!");
                    } else {
                        System.out.println("Employee not found!");
                    }

                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while updating employee!");
                    e.printStackTrace();
                }

                break;
             
            case 5:

                System.out.print("Enter Employee ID to delete: ");

                int deleteId = sc.nextInt();

                boolean deleteFound = false;

                for (Employee e : employees) {

                    if (e.employeeId == deleteId) {

                        employees.remove(e);

                        System.out.println("Employee deleted successfully!");

                        deleteFound = true;

                        break;
                    }
                }

                if (!deleteFound) {

                    System.out.println("Employee not found!");
                }

                break;

            case 6:

                System.out.print("Enter Department: ");
                String searchDepartment = sc.next();

                System.out.println(
                    "\n===== EMPLOYEES IN " + searchDepartment + " ====="
                );

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM employees " +
                                   "WHERE department = ?";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, searchDepartment);

                    java.sql.ResultSet rs = ps.executeQuery();

                    boolean departmentFound = false;

                    while (rs.next()) {

                        departmentFound = true;

                        System.out.println("Employee ID: "
                                + rs.getInt("employee_id"));

                        System.out.println("Employee Name: "
                                + rs.getString("employee_name"));

                        System.out.println("Department: "
                                + rs.getString("department"));

                        System.out.println("Salary: "
                                + rs.getDouble("salary"));

                        System.out.println("----------------------");
                    }

                    if (!departmentFound) {
                        System.out.println(
                            "No employees found in this department!"
                        );
                    }

                    rs.close();
                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while searching department!");
                    e.printStackTrace();
                }

                break;
          
            
            case 7:

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "SELECT * FROM employees " +
                                   "ORDER BY salary DESC LIMIT 1";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    java.sql.ResultSet rs = ps.executeQuery();

                    if (rs.next()) {

                        System.out.println(
                            "\n===== HIGHEST SALARY EMPLOYEE ====="
                        );

                        System.out.println("Employee ID: "
                                + rs.getInt("employee_id"));

                        System.out.println("Employee Name: "
                                + rs.getString("employee_name"));

                        System.out.println("Department: "
                                + rs.getString("department"));

                        System.out.println("Salary: "
                                + rs.getDouble("salary"));

                    } else {

                        System.out.println("No employees available!");

                    }

                    rs.close();
                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while finding highest salary!");
                    e.printStackTrace();
                }

                break;

            case 8:

                try {

                    java.sql.Connection con = DBConnection.getConnection();

                    String query = "SELECT COUNT(*) AS total_employees FROM employees";

                    java.sql.PreparedStatement ps = con.prepareStatement(query);

                    java.sql.ResultSet rs = ps.executeQuery();

                    if (rs.next()) {

                        int total = rs.getInt("total_employees");

                        System.out.println("\n===== TOTAL EMPLOYEES =====");
                        System.out.println("Total Employees: " + total);

                    }

                    rs.close();
                    ps.close();
                    con.close();

                } catch (java.sql.SQLException e) {

                    System.out.println("Error while counting employees!");
                    e.printStackTrace();
                }

                break;
                
            case 9:

                System.out.println("Thank you!");
                break;
              

            default:

                System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
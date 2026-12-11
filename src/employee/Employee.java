package employee;

public class Employee {
	


    int employeeId;
    String employeeName;
    String department;
    double salary;

    Employee(int employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }
}
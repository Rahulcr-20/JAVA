class StaffMember {
    public static int totalEmployees = 0;

    public int employeeId;
    public String name;
    public double salary;

    public StaffMember(String name, double salary) {
        employeeId = 1001 + totalEmployees;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    public void displayDetails() {
        System.out.println("ID: " + employeeId
                + ", Name: " + name
                + ", Salary: $" + salary);
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        StaffMember employee1 = new StaffMember("Aarav", 45000);
        StaffMember employee2 = new StaffMember("Diya", 52000);
        StaffMember employee3 = new StaffMember("Kabir", 48000);
        StaffMember employee4 = new StaffMember("Mira", 60000);
        StaffMember employee5 = new StaffMember("Neha", 55000);

        employee1.displayDetails();
        employee2.displayDetails();
        employee3.displayDetails();
        employee4.displayDetails();
        employee5.displayDetails();

        System.out.println("Total employees: " + StaffMember.totalEmployees);
    }
}
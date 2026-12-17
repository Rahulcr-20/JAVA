class UniversityStudent {
    public static int totalRegistrations = 0;

    public int studentId;
    public String name;

    public UniversityStudent(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalRegistrations++;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId + ", Name: " + name);
    }
}

public class UniversityRegistration {
    public static void main(String[] args) {
        UniversityStudent student1 = new UniversityStudent(101, "Aarav");
        UniversityStudent student2 = new UniversityStudent(102, "Diya");
        UniversityStudent student3 = new UniversityStudent(103, "Kabir");
        UniversityStudent student4 = new UniversityStudent(104, "Mira");

        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
        student4.displayDetails();

        System.out.println("Total registrations: "
                + UniversityStudent.totalRegistrations);
    }
}
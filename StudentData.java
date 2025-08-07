import java.util.*;

public class StudentData{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Colle> studentList = new ArrayList<>();

        // Taking input for multiple students
        System.out.print("Enter the number of students to add: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");

            System.out.print("Name: ");
            String stuName = sc.nextLine();

            System.out.print("Reg No: ");
            int regno = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Department: ");
            String department = sc.nextLine();

            Colle student = new Colle(stuName, regno, department);
            studentList.add(student);
        }

        // Search by student name
        System.out.print("\nEnter a name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (Colle c : studentList) {
            if (c.getStuName().equalsIgnoreCase(searchName)) {
                System.out.println("\nStudent Found:");
                System.out.println("Name: " + c.getStuName());
                System.out.println("Reg No: " + c.getRegno());
                System.out.println("Department: " + c.getDepartment());
                found = true;
            }
        }

        if (!found) {
            System.out.println("\nName not found in the list.");
        }
    }
}

// Student Class
class Colle {
    private String stuName;
    private int regno;
    private String department;

    Colle(String stuName, int regno, String department) {
        this.stuName = stuName;
        this.regno = regno;
        this.department = department;
    }

    public String getStuName() {
        return stuName;
    }

    public int getRegno() {
        return regno;
    }

    public String getDepartment() {
        return department;
    }
}

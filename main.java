import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Employee ID : ");
        emp.empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name : ");
        emp.empName = sc.nextLine();

        System.out.println("Monthly Salaries:");
        for (int i = 0; i < 3; i++) {
            emp.monthlySalary[i] = sc.nextDouble();
        }

        emp.displayDetails();

        sc.close();
    }
}
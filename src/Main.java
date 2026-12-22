import EmployeeManagement.Employee;
import EmployeeManagement.EmployeeService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter id, name, department, salary");

                    service.addEmployee(new Employee(
                            sc.nextInt(),
                            sc.next(),
                            sc.next(),
                            sc.nextDouble()
                    ));
                    break;

                case 2:
                    service.viewEmployees();
                    break;

                case 3:
                    System.out.println("Enter ID");
                    System.out.println(
                            service.searchEmployee(sc.nextInt())
                    );
                    break;

                case 4:
                    System.out.println("Enter id, name, department, salary");

                    service.updateEmployee(
                            sc.nextInt(),
                            sc.next(),
                            sc.next(),
                            sc.nextDouble()
                    );
                    break;

                case 5:
                    System.out.println("Enter ID");
                    service.deleteEmployee(sc.nextInt());
                    break;

                case 6:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
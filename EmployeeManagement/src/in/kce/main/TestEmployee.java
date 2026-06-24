package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;
import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n===== Employee Management =====");
            System.out.println("1. Store Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Fetch One Employee");
            System.out.println("4. Fetch All Employees");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            int option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.println("Enter ID:");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.println("Enter Name:");
                    String name = sc.nextLine();

                    System.out.println("Enter Designation:");
                    String desig = sc.nextLine();

                    System.out.println(service.saveEmployee(id, name, desig));
                    break;

                case 2:
                    System.out.println("Enter ID:");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter New Name:");
                    String uname = sc.nextLine();

                    System.out.println("Enter New Designation:");
                    String udesig = sc.nextLine();

                    System.out.println(service.updateEmployee(uid, uname, udesig));
                    break;

                case 3:
                    System.out.println("Enter ID:");
                    int sid = sc.nextInt();

                    Employee emp = service.getEmployee(sid);
                    if (emp != null) {
                        System.out.println(emp.getEmpId() + " " +
                                emp.getEmpName() + " " +
                                emp.getDesignation());
                    } else {
                        System.out.println("Not Found");
                    }
                    break;

                case 4:
                    ArrayList<Employee> list = service.getAllEmployees();

                    for (Employee e : list) {
                        System.out.println(e.getEmpId() + " " +
                                e.getEmpName() + " " +
                                e.getDesignation());
                    }
                    break;

                case 5:
                    System.out.println("Enter ID:");
                    int did = sc.nextInt();

                    System.out.println(service.deleteEmployee(did));
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}
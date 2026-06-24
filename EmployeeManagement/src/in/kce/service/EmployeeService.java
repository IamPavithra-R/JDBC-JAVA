package in.kce.service;

import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    public boolean saveEmployee(int id, String name, String desig) {

        Employee emp = new Employee();
        emp.setEmpId(id);
        emp.setEmpName(name);
        emp.setDesignation(desig);

        return dao.saveEmployee(emp);
    }

    public boolean updateEmployee(int id, String name, String desig) {

        Employee emp = new Employee();
        emp.setEmpId(id);
        emp.setEmpName(name);
        emp.setDesignation(desig);

        return dao.updateEmployee(emp);
    }

    public boolean deleteEmployee(int id) {
        return dao.deleteEmployee(id);
    }

    public Employee getEmployee(int id) {
        return dao.getEmployee(id);
    }

    public ArrayList<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }
}
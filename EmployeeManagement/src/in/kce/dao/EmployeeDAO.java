package in.kce.dao;

import java.sql.*;
import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {

    // INSERT
    public boolean saveEmployee(Employee emp) {

        Connection con = DBUtil.getConnection();
        String sql = "INSERT INTO employee2 VALUES(?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getEmpName());
            ps.setString(3, emp.getDesignation());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // UPDATE
    public boolean updateEmployee(Employee emp) {

        Connection con = DBUtil.getConnection();
        String sql = "UPDATE employee2 SET empname=?, designation=? WHERE empid=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getDesignation());
            ps.setInt(3, emp.getEmpId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // DELETE
    public boolean deleteEmployee(int empId) {

        Connection con = DBUtil.getConnection();
        String sql = "DELETE FROM employee2 WHERE empid=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // FETCH ONE
    public Employee getEmployee(int empId) {

        Connection con = DBUtil.getConnection();
        String sql = "SELECT * FROM employee2 WHERE empid=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpId(rs.getInt(1));
                emp.setEmpName(rs.getString(2));
                emp.setDesignation(rs.getString(3));
                return emp;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // FETCH ALL
    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> list = new ArrayList<>();

        Connection con = DBUtil.getConnection();
        String sql = "SELECT * FROM employee2";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setEmpId(rs.getInt(1));
                emp.setEmpName(rs.getString(2));
                emp.setDesignation(rs.getString(3));

                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
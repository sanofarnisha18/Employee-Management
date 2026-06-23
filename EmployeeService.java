package in.kce.service;

import java.util.List;
import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {
    private EmployeeDAO empdao;

    public EmployeeService() {
        this.empdao = new EmployeeDAO();  // initialize once
    }

    public boolean saveEmployee(int empId, String empName, String designation) {
        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(designation);
        return empdao.saveEmployee(emp);
    }

    public boolean updateEmployee(int empId, String empName, String designation) {
        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(designation);
        return empdao.updateEmployee(emp);
    }

    public Employee getEmployeeById(int empId) {
        return empdao.getEmployee(empId);
    }

    public boolean deleteEmployee(int empId) {
        return empdao.deleteEmployee(empId);
    }

    public List<Employee> getAllEmployees() {
        return empdao.getAllEmployees();
    }
}

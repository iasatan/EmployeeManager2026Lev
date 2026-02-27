package uni.miskolc.java.halado.EmployeeManager.service.interfaces;

import uni.miskolc.java.halado.EmployeeManager.model.Employee;
import uni.miskolc.java.halado.EmployeeManager.model.exceptions.EmployeeNotFoundException;

import java.util.List;

public interface EmployeeService {
    void addEmployee(Employee employee);
    List<Employee> getEmployees();
    Employee GetEmployee(int id) throws EmployeeNotFoundException;
}

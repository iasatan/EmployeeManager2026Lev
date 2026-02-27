package uni.miskolc.java.halado.EmployeeManager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uni.miskolc.java.halado.EmployeeManager.model.Employee;
import uni.miskolc.java.halado.EmployeeManager.model.exceptions.EmployeeNotFoundException;
import uni.miskolc.java.halado.EmployeeManager.persist.EmployeeManager;
import uni.miskolc.java.halado.EmployeeManager.persist.interfaces.EmployeeRepository;
import uni.miskolc.java.halado.EmployeeManager.service.interfaces.EmployeeService;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    @Override
    public void addEmployee(Employee employee) {
        employeeRepository.addEmployee(employee);

    }

    @Override
    public List<Employee> getEmployees() {
        List<Employee> employees = employeeRepository.getEmployees();
        return employees;
    }

    @Override
    public Employee GetEmployee(int id) throws EmployeeNotFoundException {
        Employee employee = employeeRepository.GetEmployee(id);
        return employee;
    }
}

package uni.miskolc.java.halado.EmployeeManager.persist;

import org.springframework.stereotype.Service;
import uni.miskolc.java.halado.EmployeeManager.model.Employee;
import uni.miskolc.java.halado.EmployeeManager.model.exceptions.EmployeeNotFoundException;
import uni.miskolc.java.halado.EmployeeManager.persist.interfaces.EmployeeRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeManager implements EmployeeRepository {
    private List<Employee> employees;

    public EmployeeManager() {
        this.employees = new ArrayList<>();
        employees.add(new Employee(1,"Jüska", 50, 20));
    }

    @Override
    public void addEmployee(Employee employee) {

    }

    @Override
    public List<Employee> getEmployees() {
        return List.of();
    }

    @Override
    public Employee GetEmployee(int id) throws EmployeeNotFoundException {
        for (Employee employeeLombok :employees) {
            if (employeeLombok.getId() == id) {
                return employeeLombok;
            }
        }
        throw new EmployeeNotFoundException();
    }
}

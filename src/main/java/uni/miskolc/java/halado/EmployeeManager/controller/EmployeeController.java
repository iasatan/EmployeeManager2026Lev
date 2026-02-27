package uni.miskolc.java.halado.EmployeeManager.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import uni.miskolc.java.halado.EmployeeManager.model.Employee;
import uni.miskolc.java.halado.EmployeeManager.model.exceptions.EmployeeNotFoundException;
import uni.miskolc.java.halado.EmployeeManager.service.interfaces.EmployeeService;

@RestController
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @RequestMapping(value = "getEmployee", method = RequestMethod.GET)
    public Employee getEmployee(int id) throws EmployeeNotFoundException {
        System.out.println("employee id: "+id);
        return employeeService.GetEmployee(id);
    }

}

package t2311e.sem4.t2311ecswexam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import t2311e.sem4.t2311ecswexam.dto.EmployeeDTO;
import t2311e.sem4.t2311ecswexam.entity.Employee;
import t2311e.sem4.t2311ecswexam.repository.EmployeeRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    @Autowired
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeDTO> getEmployees() {
        return employeeRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Employee::getId))
                .map(emp -> new EmployeeDTO(emp.getId(), emp.getName(), emp.getSalary()))
                .collect(Collectors.toList());
    }


    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        employee.setName(employeeDTO.getName());
        employee.setSalary(employeeDTO.getSalary());
        Employee saved = employeeRepository.save(employee);
        return new EmployeeDTO(saved.getId(), saved.getName(), saved.getSalary());
    }

    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO) {
        Employee existing = employeeRepository.findById(employeeDTO.getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        existing.setName(employeeDTO.getName());
        existing.setSalary(employeeDTO.getSalary());
        Employee updated = employeeRepository.save(existing);
        return new EmployeeDTO(updated.getId(), updated.getName(), updated.getSalary());
    }
}


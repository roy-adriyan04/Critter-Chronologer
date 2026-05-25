package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeSkill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee getEmployee(long employeeId) {
        java.util.Optional<Employee> optionalEmp = employeeRepository.findById(employeeId);
        if (optionalEmp.isEmpty()) {
            throw new UnsupportedOperationException("Employee not found");
        }
        return optionalEmp.get();
    }

    public void setAvailability(Set<DayOfWeek> daysAvailable, long employeeId) {
        Employee employee = getEmployee(employeeId);
        employee.setDaysAvailable(daysAvailable);
        employeeRepository.save(employee);
    }

    public List<Employee> findEmployeesForService(Set<EmployeeSkill> skills, DayOfWeek date) {
        List<Employee> availableEmployees = new java.util.ArrayList<>();
        for (Employee emp : employeeRepository.findAll()) {
            if (emp.getDaysAvailable() != null && emp.getDaysAvailable().contains(date)) {
                if (emp.getSkills() != null && emp.getSkills().containsAll(skills)) {
                    availableEmployees.add(emp);
                }
            }
        }
        return availableEmployees;
    }
}

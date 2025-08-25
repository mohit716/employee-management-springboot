package com.example.employeemanagement.service;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public Employee create(Employee e) {
        if (repo.existsByEmail(e.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        return repo.save(e);
    }

    public List<Employee> findAll() { return repo.findAll(); }

    public Employee findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Employee not found"));
    }

    public Employee update(Long id, Employee payload) {
        Employee existing = findById(id);
        if (!existing.getEmail().equalsIgnoreCase(payload.getEmail())
                && repo.existsByEmail(payload.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        existing.setName(payload.getName());
        existing.setEmail(payload.getEmail());
        existing.setRole(payload.getRole());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new IllegalArgumentException("Employee not found");
        repo.deleteById(id);
    }
}

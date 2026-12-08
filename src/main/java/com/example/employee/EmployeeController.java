package com.example.employee;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Small API so we can call the repository from Postman / the browser. */
@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeJdbcRepository repository;
    private final RawJdbcEmployeeDao rawDao;

    public EmployeeController(EmployeeJdbcRepository repository, RawJdbcEmployeeDao rawDao) {
        this.repository = repository;
        this.rawDao = rawDao;
    }

    @GetMapping
    public List<Employee> getAll() {
        return repository.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return repository.getEmployee(id);
    }

    /** Same result as /employees/{id}, but through the raw JDBC code. */
    @GetMapping("/raw/{id}")
    public Employee getByIdRaw(@PathVariable int id) {
        return rawDao.getEmployee(id);
    }

    @PostMapping
    public String add(@RequestParam int empId, @RequestParam String empName, @RequestParam int addressId) {
        int rows = repository.addEmployee(empId, empName, addressId);
        return rows + " row(s) inserted";
    }
}

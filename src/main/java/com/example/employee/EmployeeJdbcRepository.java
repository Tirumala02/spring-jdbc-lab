package com.example.employee;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Spring JDBC version. Compare with RawJdbcEmployeeDao:
 * no Connection, no PreparedStatement, no ResultSet loop, no close() -- Spring does that.
 * We still write the SQL ourselves (explicit and predictable).
 */
@Repository
public class EmployeeJdbcRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public EmployeeJdbcRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String SELECT_EMP =
            "SELECT * FROM EMPLOYEE " +
            "INNER JOIN ADDRESS " +
            "ON EMPLOYEE.ADDRESSID = ADDRESS.ADDRESSID";

    /** :empId is a NAMED parameter, filled from the map. */
    public Employee getEmployee(int empId) {

        Map<String, Object> params = new HashMap<>();
        params.put("empId", empId);

        return jdbcTemplate.queryForObject(
                SELECT_EMP + " WHERE empId = :empId",
                params,
                new EmployeeRowMapper()
        );
    }

    public List<Employee> getAllEmployees() {
        return jdbcTemplate.query(SELECT_EMP, new EmployeeRowMapper());
    }

    /** INSERT with named parameters. Returns the number of rows changed. */
    public int addEmployee(int empId, String empName, int addressId) {
        return jdbcTemplate.update(
                "INSERT INTO EMPLOYEE (empId, empName, addressId) VALUES (:id, :name, :addr)",
                Map.of("id", empId, "name", empName, "addr", addressId)
        );
    }
}

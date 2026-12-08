package com.example.employee;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * RowMapper = "how do I turn ONE database row into ONE Java object?"
 * Spring calls mapRow(..) once for every row in the result.
 */
public class EmployeeRowMapper implements RowMapper<Employee> {

    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {

        Address address = new Address(
                rs.getInt("addressId"),
                rs.getString("alias"),
                rs.getString("houseNo"),
                rs.getString("streetName"),
                rs.getString("pincode")
        );

        return new Employee(
                rs.getInt("empId"),
                rs.getString("empName"),
                address
        );
    }
}

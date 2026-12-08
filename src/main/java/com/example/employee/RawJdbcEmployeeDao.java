package com.example.employee;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * "BEFORE" picture: plain JDBC with all the boilerplate.
 * Show this first, then EmployeeJdbcRepository, so students SEE what Spring JDBC removes.
 */
@Component
public class RawJdbcEmployeeDao {

    private final DataSource dataSource;

    public RawJdbcEmployeeDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Employee getEmployee(int empId) {
        String sql = "SELECT * FROM EMPLOYEE INNER JOIN ADDRESS "
                + "ON EMPLOYEE.ADDRESSID = ADDRESS.ADDRESSID WHERE empId = ?";

        // 1. open connection  2. prepare statement  3. execute  4. map manually  5. close (try-with-resources)
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Address address = new Address(rs.getInt("addressId"), rs.getString("alias"),
                        rs.getString("houseNo"), rs.getString("streetName"), rs.getString("pincode"));
                return new Employee(rs.getInt("empId"), rs.getString("empName"), address);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error", e);
        }
    }
}

# LAB 03: Spring JDBC: RowMapper + NamedParameterJdbcTemplate

**Goal:** see the evolution from **raw JDBC boilerplate** to **Spring JDBC**.

## Files
| File | Role |
|---|---|
| `schema.sql` / `data.sql` | Create the `ADDRESS` + `EMPLOYEE` tables and sample rows (run automatically) |
| `Employee.java`, `Address.java` | Plain Java objects |
| `RawJdbcEmployeeDao.java` | **Before:** connection, statement, result set and manual mapping by hand |
| `EmployeeRowMapper.java` | **How one row becomes one `Employee` object** |
| `EmployeeJdbcRepository.java` | **After:** `NamedParameterJdbcTemplate` + RowMapper (`:empId` named parameters) |
| `EmployeeController.java` | Endpoints to try it |

## Run and test
| Request | What it shows |
|---|---|
| `GET http://localhost:8080/employees` | all employees (RowMapper called once per row) |
| `GET http://localhost:8080/employees/101` | one employee via Spring JDBC |
| `GET http://localhost:8080/employees/raw/101` | the **same** result via raw JDBC (compare the code!) |
| `POST http://localhost:8080/employees?empId=104&empName=Asha&addressId=2` | insert with named parameters → `1 row(s) inserted` |

Example response:
```json
{"empId":101,"empName":"John Doe","address":{"addressId":1,"alias":"Home","houseNo":"123","streetName":"Main Street","pincode":"12345"}}
```
One SQL row (EMPLOYEE joined to ADDRESS) becomes an **object graph**: Employee → Address.

## H2 console (LIVE CODING)
Open http://localhost:8080/h2-console · JDBC URL `jdbc:h2:mem:employeedb` · user `sa` · empty password.
Run: `SELECT * FROM EMPLOYEE INNER JOIN ADDRESS ON EMPLOYEE.ADDRESSID = ADDRESS.ADDRESSID;`

## Compare
| Raw JDBC | Spring JDBC |
|---|---|
| open/close connection yourself | Spring manages it |
| `PreparedStatement`, `?` placeholders | named parameters `:empId` |
| loop over `ResultSet` | `RowMapper` once, reused everywhere |
| catch `SQLException` | Spring converts it to `DataAccessException` |

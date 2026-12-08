package com.example.employee;

/** Plain Java object: one EMPLOYEE row + its ADDRESS (an object graph, not a flat row). */
public class Employee {

    private Integer empId;
    private String empName;
    private Address address;

    public Employee() {}

    public Employee(Integer empId, String empName, Address address) {
        this.empId = empId;
        this.empName = empName;
        this.address = address;
    }

    public Integer getEmpId() { return empId; }
    public void setEmpId(Integer empId) { this.empId = empId; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
}

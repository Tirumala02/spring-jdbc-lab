package com.example.employee;

/** Plain Java object for one ADDRESS row. */
public class Address {

    private Integer addressId;
    private String alias;
    private String houseNo;
    private String streetName;
    private String pincode;

    public Address() {}

    public Address(Integer addressId, String alias, String houseNo, String streetName, String pincode) {
        this.addressId = addressId;
        this.alias = alias;
        this.houseNo = houseNo;
        this.streetName = streetName;
        this.pincode = pincode;
    }

    public Integer getAddressId() { return addressId; }
    public void setAddressId(Integer addressId) { this.addressId = addressId; }
    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }
    public String getHouseNo() { return houseNo; }
    public void setHouseNo(String houseNo) { this.houseNo = houseNo; }
    public String getStreetName() { return streetName; }
    public void setStreetName(String streetName) { this.streetName = streetName; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
}

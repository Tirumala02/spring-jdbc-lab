-- Spring Boot runs this automatically at start-up for the embedded H2 database.
CREATE TABLE Address (
    addressId  INT PRIMARY KEY,
    alias      VARCHAR(100),
    houseNo    VARCHAR(50),
    streetName VARCHAR(200),
    pincode    VARCHAR(10)
);

CREATE TABLE Employee (
    empId     INT PRIMARY KEY,
    empName   VARCHAR(100) NOT NULL,
    addressId INT,
    FOREIGN KEY (addressId) REFERENCES Address(addressId)
);

package com.example.employee.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "employee")
public class XmlEmployee {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Double salary;
    private String department;

    @XmlElement public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    @XmlElement public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    @XmlElement public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @XmlElement public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @XmlElement public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    @XmlElement public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}

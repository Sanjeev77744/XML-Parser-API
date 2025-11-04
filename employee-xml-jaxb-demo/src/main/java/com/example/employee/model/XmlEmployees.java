package com.example.employee.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement(name = "employees")
public class XmlEmployees {

    private List<XmlEmployee> employees;

    @XmlElement(name = "employee")
    public List<XmlEmployee> getEmployees() { return employees; }

    public void setEmployees(List<XmlEmployee> employees) { this.employees = employees; }
}

package com.example.employee.xml;

import com.example.employee.model.Employee;
import com.example.employee.model.XmlEmployee;
import com.example.employee.model.XmlEmployees;
import com.example.employee.repo.EmployeeRepository;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class XmlEmployeeImporter {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public XmlEmployeeImporter(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Imports employees from employees.xml and saves them into the database.
     */
    public void importEmployees() {
        try {
            // Load XML file from resources folder
            InputStream xmlStream = new ClassPathResource("employees.xml").getInputStream();

            // Set up JAXB
            JAXBContext jaxbContext = JAXBContext.newInstance(XmlEmployees.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

            // Unmarshal XML → Java objects
            XmlEmployees xmlEmployees = (XmlEmployees) unmarshaller.unmarshal(xmlStream);
            List<XmlEmployee> employeeList = xmlEmployees.getEmployees();

            // Convert to JPA entity and save
            for (XmlEmployee xmlEmp : employeeList) {
                Employee emp = new Employee();
                emp.setFirstName(xmlEmp.getFirstName());
                emp.setLastName(xmlEmp.getLastName());
                emp.setEmail(xmlEmp.getEmail());
                emp.setSalary(xmlEmp.getSalary());
                emp.setDepartment(xmlEmp.getDepartment());

                // Optional: prevent duplicate emails
                if (!employeeRepository.existsByEmail(emp.getEmail())) {
                    employeeRepository.save(emp);
                }
            }

        } catch (JAXBException e) {
            throw new RuntimeException("Error parsing XML file", e);
        } catch (Exception e) {
            throw new RuntimeException("Error importing employees", e);
        }
    }
}

package com.example.employee;

import com.example.employee.model.Employee;
import com.example.employee.repo.EmployeeRepository;
import com.example.employee.xml.XmlEmployeeImporter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class XmlEmployeeImporterTest {

    @Autowired
    private XmlEmployeeImporter xmlEmployeeImporter;

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void cleanDatabase() {
        employeeRepository.deleteAll();
    }

    @Test
    void shouldImportEmployeesFromXmlFile() {
        // when
        xmlEmployeeImporter.importEmployees();

        // then
        List<Employee> allEmployees = employeeRepository.findAll();
        assertThat(allEmployees).isNotEmpty();
        assertThat(allEmployees.size()).isGreaterThanOrEqualTo(2);

        Employee first = allEmployees.get(0);
        assertThat(first.getFirstName()).isNotBlank();
        assertThat(first.getEmail()).contains("@");
    }

    @Test
    void shouldNotDuplicateDataWhenRunTwice() {
        // given
        xmlEmployeeImporter.importEmployees();

        // when
        xmlEmployeeImporter.importEmployees();

        // then
        long count = employeeRepository.count();
        assertThat(count).isEqualTo(4); // assuming employees.xml has 2 records
    }
}

package com.example.employee;

import com.example.employee.xml.XmlEmployeeImporter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeeXmlJaxbDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeeXmlJaxbDemoApplication.class, args);
    }
    @Bean
    CommandLineRunner init(XmlEmployeeImporter importer) { return args -> {
        importer.importEmployees();
    };}
}

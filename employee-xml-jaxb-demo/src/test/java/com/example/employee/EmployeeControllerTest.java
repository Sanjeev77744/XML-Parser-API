package com.example.employee;

import com.example.employee.controller.EmployeeController;
import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class EmployeeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController employeeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(employeeController).build();
    }

    @Test
    void testGetAllEmployees() throws Exception {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Alice", "Brown", "alice@example.com", 80000.0, "HR"),
                new Employee(2L, "Bob", "Smith", "bob@example.com", 90000.0, "IT")
        );
        when(employeeService.getAllEmployees()).thenReturn(employees);

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].firstName").value("Alice"));
    }

    @Test
    void testGetEmployeeById() throws Exception {
        Employee emp = new Employee(1L, "Alice", "Brown", "alice@example.com", 80000.0, "HR");
        when(employeeService.getEmployeeById(1L)).thenReturn(emp);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Alice"));
    }

    @Test
    void testGetEmployeeByInvalidId() throws Exception {
        when(employeeService.getEmployeeById(999L)).thenThrow(new RuntimeException("Not Found"));

        mockMvc.perform(get("/api/employees/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateEmployee() throws Exception {
        Employee emp = new Employee(1L, "Charlie", "Jones", "charlie@example.com", 70000.0, "Finance");
        when(employeeService.createEmployee(any(Employee.class))).thenReturn(emp);

        String json = """
                {
                  "firstName": "Charlie",
                  "lastName": "Jones",
                  "email": "charlie@example.com",
                  "salary": 70000,
                  "department": "Finance"
                }
                """;

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Charlie"));
    }

    @Test
    void testCreateEmployeeWithInvalidJson() throws Exception {
        String invalidJson = "firstName=Invalid&lastName=Person";
        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testUpdateEmployee() throws Exception {
        Employee updated = new Employee(1L, "Updated", "Brown", "updated@example.com", 90000.0, "HR");
        when(employeeService.updateEmployee(eq(1L), any(Employee.class))).thenReturn(updated);

        String json = """
                {
                  "firstName": "Updated",
                  "lastName": "Brown",
                  "email": "updated@example.com",
                  "salary": 90000,
                  "department": "HR"
                }
                """;

        mockMvc.perform(put("/api/employees/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Updated"));
    }

    @Test
    void testUpdateEmployeeInvalidId() throws Exception {
        when(employeeService.updateEmployee(eq(999L), any(Employee.class)))
                .thenThrow(new RuntimeException("Not Found"));

        String json = """
                {
                  "firstName": "Ghost",
                  "lastName": "Person",
                  "email": "ghost@example.com",
                  "salary": 99999,
                  "department": "None"
                }
                """;

        mockMvc.perform(put("/api/employees/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isNotFound());
    }

    @Test
    void testDeleteEmployee() throws Exception {
        doNothing().when(employeeService).deleteEmployee(1L);

        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testDeleteEmployeeInvalidId() throws Exception {
        doThrow(new RuntimeException("Not Found")).when(employeeService).deleteEmployee(999L);

        mockMvc.perform(delete("/api/employees/999"))
                .andExpect(status().isNotFound());
    }
}

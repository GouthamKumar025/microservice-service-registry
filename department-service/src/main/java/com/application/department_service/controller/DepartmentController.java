package com.application.department_service.controller;


import com.application.department_service.client.EmployeeClient;
import com.application.department_service.model.Department;
import com.application.department_service.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeClient employeeClient;

    private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);

    @GetMapping
    private List<Department> getDepartments() {
        LOGGER.info("Department find");
        return departmentRepository.findAll();
    }

    @PostMapping
    private Department addDepartments(@RequestBody Department department) {
        LOGGER.info("Department add: {}", department);
        departmentRepository.addDepartment(department);
        return department;
    }

    @GetMapping("/{id}")
    private Department findById(@PathVariable Long id) {
        LOGGER.info("Department findById: id= {}", id);
        return departmentRepository.findDepartmentById(id);
    }

    @GetMapping("/with-employees")
    public List<Department> findAllWithEmployees() {
        LOGGER.info("Department find");
        List<Department> departments
                = departmentRepository.findAll();
        departments.forEach(department ->
                department.setEmployees(
                        employeeClient.findByDepartment(department.getId())));
        return departments;
    }


}

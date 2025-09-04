package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
// @RequestMapping(method = RequestMethod.PUT
public class DemoController {

    private Map<Integer, Employee> employeeMap = new HashMap<>();
    // CRUD

    // Create resource
    // POST
    @PostMapping
    public String postData() { // handler method for post URI "/"
        return "posted data";
    }

    // Read
    @GetMapping // handle get requests URL: localhost:8080
    public String greeting() {
        return "Welcome to my first spring boot application !";
    }

    // Update
    @PutMapping //
    public String updateData() {
        return "Update data requested";
    }

    // partial update
    @PatchMapping
    public String patiallyUpdateData() {
        return "Patch data requested";
    }

    // delete
    @DeleteMapping
    public String deleteData() {
        return "Delete data requested";
    }

    // CRUD on Employee
    @PostMapping("/employee")
    public Employee addnNewEmployee(@RequestBody Employee employee) {// JAKSON lib converted incoming JSOn to Employee object
        System.out.println("Name:" + employee.getName());
        // logic to persist employee resource/data
        this.employeeMap.put(employee.getId(), employee);
        return this.employeeMap.get(employee.getId());
    }

    // GET
    // get the data resource
    @GetMapping("/employee/{id}") // id is called as path variable
    public Employee getEmployeeById(@PathVariable Integer id) {
        // JAKSON library will convert objects to JSON
        System.out.println("id :" + id);
        //return new Employee(1, "Ford USA", 50000.0);
        return this.employeeMap.get(id);
    }
//
//    @GetMapping("/employee/{id}/adhar/{adharNo}") // id is called as path variable
//    public Employee getEmployee(@PathVariable Integer id, @PathVariable("adharNo") String aadharNo) {
//        // JAKSON library will convert objects to JSON
//        System.out.println("id :" + id);
//        System.out.println("Aadhar no:" + aadharNo);
//        return new Employee(1, "Ford India", 50000.0);
//    }

    @PutMapping("/employee")
    public Employee replaceEmployee(@RequestBody Employee employee) {// JAKSON lib converted incoming JSOn to Employee object
        System.out.println("Name:" + employee.getName());
        // logic to persist employee resource/data
        this.employeeMap.put(employee.getId(), employee); // replace existing key:value
        return this.employeeMap.get(employee.getId());
    }

    @PatchMapping("/employee")
    public Employee updateEmployeeName(@RequestBody Employee employee) {// JAKSON lib converted incoming JSOn to Employee object
        System.out.println("Name:" + employee.getName());
        // modify existing employee name
        Employee foundEmployee = this.employeeMap.get(employee.getId());
        foundEmployee.setName(employee.getName()); // modify / partially update employee (name)
        return this.employeeMap.get(employee.getId());
    }

    @DeleteMapping("/employee/{id}")
    public Employee deleteEmployeeById(@PathVariable Integer id) {
        return this.employeeMap.remove(id);
    }


}

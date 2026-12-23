package com.rfsyhmmm.hrapp;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class HrApp {

    public static void main(String[] args) {

        System.out.println("HR App is Starting");
        Department department = new Department("Education");
        System.out.println("Department: " + department);

        Employee[] employees = {
            new Employee(101, "Ann", 1234.56),
            new Employee(102, "Bob", 1200.34),
            new Employee(103, "Ray", 1122.33)
        };

        department.setEmployees(employees);

        System.out.println("\n Find employee by ID 102:");
        Employee found = department.getEmployeeById(102);
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("There is no Employee with given ID");
        }


        System.out.println("\n Employee List:");
        System.out.println(department.getEmployeesList());


        System.out.println("Total Department Salary: "+department.getTotalSalary());
        System.out.println("Average Department Salary: " +department.getAverageSalary());


        // SpringApplication.run(HrApp.class, args);
    }

}

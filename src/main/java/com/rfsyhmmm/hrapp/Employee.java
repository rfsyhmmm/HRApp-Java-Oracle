package com.rfsyhmmm.hrapp;

public class Employee {
    private int id;
    private String name;
    private double salary;

    Employee(){
        System.out.println("Empty Employee initialized");
    }
    Employee(int id){
        this.id = id;
    }
    Employee(int id, String name){
        this.id = id;
        this.name = name;
    }
    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Getter

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee: " + getId() + " "+ getName() + " " + getSalary();
    }
}

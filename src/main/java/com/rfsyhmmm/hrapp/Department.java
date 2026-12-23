package com.rfsyhmmm.hrapp;

public class Department {
    private String name;
    private int capacity = 10;
    private Employee[] employees;
    private int employeeCount = 0;

    public Department(){
        this.employees = new Employee[this.capacity];
        System.out.println("Empty com.rfsyhmmm.hrapp.Department initialized");
    }
    public Department(String name){
        this.employees = new Employee[this.capacity];
        this.name = name;
    }
    public Department(String name, int capacity){
        this.name = name;
        this.capacity = capacity;
        this.employees = new Employee[this.capacity];
    }
    public Department(String name, int capacity, Employee[] employees){
        this.name = name;
        this.capacity = capacity;
        this.employees = employees;
    }

    // setter
    public void setName(String name) {
        this.name = name;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }
    public void addEmployee(Employee employee){
        if(employees.length<capacity && employees.length != 0){
            this.employees[getCountEmployees()] = employee;
        }
    }

    // getter


    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public String getEmployeesList(){
        StringBuilder sb = new StringBuilder();
        for(Employee employee:employees){
            sb.append(employee.toString() + "\n");
        }
        return sb.toString();
    }

    public int getCountEmployees() {
        for(Employee employee : employees){
            this.employeeCount++;
        }
        return this.employeeCount;
    }

    public Employee getEmployeeById(int id){
        for(Employee employee: employees){
            if(employee != null && employee.getId() == id){
                return employee;
            }
        }
        return null;  // Find workaround to prevent null return | dont use try catch for this method in Main class
    }

    public double getTotalSalary(){
        double totalSalary = 0;
        for(Employee employee : employees){
            totalSalary += employee.getSalary();
        }
        return totalSalary;
    }

    public double getAverageSalary(){
        int count = getCountEmployees();
        if(count == 0){
            return 0.0;
        }
        return (double) getTotalSalary()/count;
    }

    @Override
    public String toString() {
        return "Department " + getName();
    }
}

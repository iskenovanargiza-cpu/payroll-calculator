package com.pluralsight.file;

public class Employee {
    private int employeeId;
    private String name;
    private float hoursWorked;
    private double payRate;

    public Employee(int employeeId, String name, float hoursWorked, double payRate) {
        this.employeeId = employeeId;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;
    } //GETTER
    public int getEmployeeId() {
        return employeeId;
    }
    public double getGrossPay() {
        return hoursWorked * payRate;
    }
    public String getName() {
        return name;
    }
    public float getHoursWorked() {
        return hoursWorked;
    }
    public double getPayRate() {
        return payRate;

    } //SETTER
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setHoursWorked(float hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }
}

package com.pluralsight.file;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class main {
    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("src/main/java/com/pluralsight/file/employees.csv");
            BufferedReader bufReader = new BufferedReader(file);
            String list;
            while ((list = bufReader.readLine()) != null) {
                String [] employeeSplit  = list.split("\\|");

                int id = Integer.parseInt(employeeSplit[0]);
                String name = employeeSplit[1];
                float hoursEmployee = Float.parseFloat(employeeSplit[2]);
                double payEmployee = Double.parseDouble(employeeSplit[3]);

                Employee employee = new Employee(id,name,hoursEmployee,payEmployee);
                System.out.printf("Id: %d , Name: %s, Gross pay: %.2f'" , employee.getEmployeeId(),employee.getName(), employee.getGrossPay());
            }
            bufReader.close();

        } catch (IOException err) {
            err.printStackTrace();
        }






    }
}

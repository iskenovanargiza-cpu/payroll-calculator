package com.pluralsight.file;

import java.io.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        try {
            Scanner userInput = new Scanner(System.in);
            System.out.print("Enter the name of the file employee file to process: ");
            String employeesFile = userInput.nextLine();
            System.out.println("Enter the name of the payroll file to create: ");
            String payrollFile = userInput.nextLine();

            FileReader file = new FileReader("src/main/java/com/pluralsight/file/"+ employeesFile);
            BufferedReader bufReader = new BufferedReader(file);
            bufReader.readLine();
            FileWriter fileWriter = new FileWriter("src/main/java/com/pluralsight/file/"+ payrollFile);
            BufferedWriter bufWriter = new BufferedWriter(fileWriter);

            String list;

            while ((list = bufReader.readLine()) != null) {
                String [] employeeSplit  = list.split("\\|");

                int id = Integer.parseInt(employeeSplit[0]);
                String name = employeeSplit[1];
                float hoursEmployee = Float.parseFloat(employeeSplit[2]);
                double payEmployee = Double.parseDouble(employeeSplit[3]);

                Employee employee = new Employee(id,name,hoursEmployee,payEmployee);

                bufWriter.write( employee.getEmployeeId() + "|" + employee.getName() + "|" + employee.getGrossPay());
                bufWriter.newLine();

            }
            bufReader.close();
            bufWriter.close();

        } catch (IOException err) {
            System.out.println(err.getMessage());
        }
    }
}

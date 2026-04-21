package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayrollCalculator {
    public static void main(String[] args) {
        try {
            FileReader filereader = new FileReader("src/main/resources/employees.csv");
            BufferedReader bufferedReader = new BufferedReader(filereader);
            bufferedReader.readLine();

            String fileLine;
            while ((fileLine = bufferedReader.readLine()) != null){
                String[] employeeInfo = fileLine.split("\\|");
                Employee employee = new Employee(
                        Integer.parseInt(employeeInfo[0]),
                        employeeInfo[1],
                        Double.parseDouble(employeeInfo[2]),
                        Double.parseDouble(employeeInfo[3])
                );
                System.out.printf("\n====Employee Info====\nEmployee ID: %d\nEmployee Name: %s\nEmployee Gross Pay: %.2f", employee.getEmployeeId(), employee.getName(), employee.getGrossPay());
            }
        } catch (IOException e){
            System.err.println("This file is not accessible!");
            System.err.println(e);
        }
    }
}

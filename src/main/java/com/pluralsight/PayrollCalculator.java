package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.Scanner;
import java.io.IOException;

public class PayrollCalculator {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Enter the name of the file employee file to process: ");
            String processerFile = scanner.nextLine();

            System.out.println("Enter the name of the payroll file to create: ");
            String createdFile = scanner.nextLine();

            BufferedWriter buffWriter = new BufferedWriter(new FileWriter(createdFile));

            BufferedReader bufferedReader = new BufferedReader(new FileReader("src/main/resources/" + processerFile));
            bufferedReader.readLine();

            String fileLine;
            String newLine = "";
            while ((fileLine = bufferedReader.readLine()) != null){
                String[] employeeInfo = fileLine.split("\\|");
                Employee employee = new Employee(
                        Integer.parseInt(employeeInfo[0]),
                        employeeInfo[1],
                        Double.parseDouble(employeeInfo[2]),
                        Double.parseDouble(employeeInfo[3])
                );
                if (createdFile.contains(".csv")){
                    newLine = String.format("\n%d|%s|%.2f", employee.getEmployeeId(), employee.getName(), employee.getGrossPay());
                } else if (createdFile.contains(".json")) {
                    newLine = String.format("\n{'id': %d, 'name': %s, 'grossPay' : %.2f},", employee.getEmployeeId(), employee.getName(), employee.getGrossPay());
                }
                buffWriter.write(newLine);

            }
            buffWriter.close();
        } catch (IOException e){
            System.err.println("This file is not accessible!");
            System.err.println(e);
        }
    }
}

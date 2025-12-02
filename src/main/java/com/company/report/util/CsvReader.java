package com.company.report.util;

import com.company.report.model.Employee;

import java.io.*;
import java.util.*;

/**
 * Util class to read CSV and return as Employees list
 */
public class CsvReader {

    public static List<Employee> readEmployees(File file) throws IOException {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); 

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                Integer managerId = parts[2].trim().isEmpty()
                        ? null
                        : Integer.parseInt(parts[2].trim());
                double salary = Double.parseDouble(parts[3].trim());

                employees.add(new Employee(id, name, managerId, salary));
            }
        }
        return employees;
    }
}

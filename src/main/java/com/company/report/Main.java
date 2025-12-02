package com.company.report;

import com.company.report.model.Employee;
import com.company.report.repository.EmployeeRepository;
import com.company.report.service.OrgAnalyzerService;
import com.company.report.service.OrgAnalyzerService.SalaryIssue;
import com.company.report.util.CsvReader;

import java.io.File;
import java.util.List;
import java.util.Map;

public class Main {

    /** Service that reports salary issues and hierarchial depth issues in 4 steps
     * 1) Read from CSV and transform to Employees list
     * 2) Transform Employees list into a hierarchial structure with manager as parent node & reportees as child nodes
     * 3) Identify Salary Issues - Overpaid and Underpaid
     * 4) Identify employees with hierarchial depth issues
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {

    	//Reads the file with employees data from CSV
        File file = new File("src/main/resources/employees.csv");

        List<Employee> employees = CsvReader.readEmployees(file);

        Employee ceo = EmployeeRepository.buildHierarchy(employees);

        OrgAnalyzerService service = new OrgAnalyzerService();

        List<SalaryIssue> salaryIssues = service.checkSalaryRules(ceo);
        System.out.println("----------------Salary Issues----------------");
        salaryIssues.forEach(i ->
                System.out.println(i.type + ": " + i.manager.getName() +
                        " (delta: " + i.delta + ")")
        );

        Map<Employee, Integer> depthIssues = service.checkReportingDepth(ceo);
        System.out.println("\n");
        System.out.println("----------------Reporting Depth Issues----------------");
        if(depthIssues.isEmpty()) {
        	System.out.println("No Reporting issues identified");
        	
        }else {
        	depthIssues.forEach((emp, delta) ->
            	System.out.println(emp.getName() +
                    " is " + delta + " levels deeper than allowed"));
        }
        
    }
}

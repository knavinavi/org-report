package com.company.report.repository;

import com.company.report.model.Employee;

import java.util.*;

/**
 * Employees list is constructed as org hierarchy chart with CEO as root node and rest of the employees falling as child nodes
 */
public class EmployeeRepository {

    public static Employee buildHierarchy(List<Employee> employees) {
        Map<Integer, Employee> map = new HashMap<>();
        employees.forEach(e -> map.put(e.getId(), e));

        Employee ceo = null;

        for (Employee e : employees) {
            if (e.getManagerId() == null) {
                ceo = e;
            } else {
                map.get(e.getManagerId()).addSubordinate(e);
            }
        }

        return ceo;
    }
}

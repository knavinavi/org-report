package com.company.report.service;

import com.company.report.model.Employee;

import java.util.*;

/**
 * Core service to recursively iterate and identify salary issues & reporting depth issues
 */
public class OrgAnalyzerService {

    public static class SalaryIssue {
        public final Employee manager;
        public final double delta;
        public final String type;
        public SalaryIssue(Employee m, double delta, String type) {
            this.manager = m; this.delta = delta; this.type = type;
        }
    }

    /** Identifies and returns the list of employees with underpaid and overpaid salaries
     * @param root ceo/manager
     * @return underpaid and overpaid employees list
     */
    public List<SalaryIssue> checkSalaryRules(Employee root) {
        List<SalaryIssue> issues = new ArrayList<>();
        searchSalary(root, issues);
        return issues;
    }

    private void searchSalary(Employee manager, List<SalaryIssue> issues) {
        if (!manager.getSubordinates().isEmpty()) {
            double avg = manager.getSubordinates().stream()
                    .mapToDouble(Employee::getSalary).average().orElse(0);

            double minAllowed = avg * 1.2;
            double maxAllowed = avg * 1.5;

            if (manager.getSalary() < minAllowed) {
                issues.add(new SalaryIssue(manager, minAllowed - manager.getSalary(), "UNDERPAID"));
            }
            if (manager.getSalary() > maxAllowed) {
                issues.add(new SalaryIssue(manager, manager.getSalary() - maxAllowed, "OVERPAID"));
            }
        }

        manager.getSubordinates().forEach(e -> searchSalary(e, issues));
    }

    /** Identifies and returns the employees with more than 4 levels of managers between employee and ceo
     * @param managers
     * @return map of employees with more 4 levels of managers and the hierarchy depth
     */
    public Map<Employee, Integer> checkReportingDepth(Employee root) {
        Map<Employee, Integer> result = new LinkedHashMap<>();
        setReportingDepth(root, 0, result);
        return result;
    }

    private void setReportingDepth(Employee employee, int depth, Map<Employee, Integer> result) {
        if (depth > 4) {
            result.put(employee, depth - 4);
        }
        for (Employee sub : employee.getSubordinates()) {
        	setReportingDepth(sub, depth + 1, result);
        }
    }
}

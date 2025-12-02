package com.company.report;

import com.company.report.model.Employee;
import com.company.report.repository.EmployeeRepository;
import com.company.report.service.OrgAnalyzerService;
import com.company.report.service.OrgAnalyzerService.SalaryIssue;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class OrgAnalyzerServiceTest {

    @Test
    public void testSalaryRules() {
        Employee ceo = new Employee(1, "CEO", null, 300);
        Employee mgr = new Employee(2, "Mgr", 1, 100);
        Employee s1 = new Employee(3, "S1", 2, 100);
        Employee s2 = new Employee(4, "S2", 2, 100);

        ceo.addSubordinate(mgr);
        mgr.addSubordinate(s1);
        mgr.addSubordinate(s2);

        OrgAnalyzerService service = new OrgAnalyzerService();
        List<SalaryIssue> issues = service.checkSalaryRules(ceo);

        assertEquals(1, issues.size());
        assertEquals("UNDERPAID", issues.get(0).type);
    }

    @Test
    public void testDepthRules() {
        Employee ceo = new Employee(1, "CEO", null, 100);
        Employee a = new Employee(2, "A", 1, 100);
        Employee b = new Employee(3, "B", 2, 100);
        Employee c = new Employee(4, "C", 3, 100);
        Employee d = new Employee(5, "D", 4, 100);
        Employee e = new Employee(6, "E", 5, 100);

        ceo.addSubordinate(a);
        a.addSubordinate(b);
        b.addSubordinate(c);
        c.addSubordinate(d);
        d.addSubordinate(e);

        OrgAnalyzerService service = new OrgAnalyzerService();
        Map<Employee, Integer> result = service.checkReportingDepth(ceo);

        assertEquals(1, result.size());
        assertTrue(result.containsKey(e));
    }
}

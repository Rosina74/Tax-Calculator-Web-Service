package com.cct.Tax.Calculator.Web.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/tax")
public class TaxCalculatorController {

    @Autowired
    private TaxCalculatorservice taxCalculatorService;

    /**
     * Endpoint: http://localhost:8080/tax/calculate?salary=50000&deduction=5000
     */
    @GetMapping("/calculate")
    public Map<String, Object> calculateTax(
            @RequestParam double salary,
            @RequestParam(defaultValue = "0") double deduction
    ) {
        double taxAmount = taxCalculatorService.calculateTax(salary, deduction);
        double netIncome = salary - taxAmount;

        Map<String, Object> response = new HashMap<>();
        response.put("salary", salary);

        response.put("taxableIncome", salary - deduction);
        response.put("taxAmount", taxAmount);
        response.put("netIncome", netIncome);

        return response;
    }
}

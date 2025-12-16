package com.cct.Tax.Calculator.Web.Service;

import org.springframework.stereotype.Service;

@Service
public class TaxCalculatorservice {

    /**
     * Calculate tax based on salary, deduction, and progressive brackets
     */
    public double calculateTax(double salary, double deduction) {
        double taxableIncome = salary - deduction;
        if (taxableIncome <= 0) return 0;

        double tax = 0;

        // Simple progressive tax brackets
        if (taxableIncome <= 10000) {
            tax = taxableIncome * 0.1; // 10%
        } else if (taxableIncome <= 30000) {
            tax = 10000 * 0.1 + (taxableIncome - 10000) * 0.2;
        } else {
            tax = 10000 * 0.1 + 20000 * 0.2 + (taxableIncome - 30000) * 0.3;
        }

        return tax;
    }
}

package com.tuempresa.invoicing.calculators; // In 'calculators' package

import org.openxava.calculators.*; // To use ICalculator

import com.tuempresa.invoicing.util.*; // To use InvoicingPreferences
 
public class VatPercentageCalculator implements ICalculator {
 
    public Object calculate() throws Exception {
        return InvoicingPreferences.getDefaultVatPercentage();
    }
}
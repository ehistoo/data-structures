package com.github.ehistoo.calculator.impl;

import com.github.ehistoo.calculator.CpfCalculator;

/**
 * Implementação dos cálculos de CPF
 * Segue o princípio da Responsabilidade Única (SRP) - apenas calcula dígitos verificadores
 */
public class CpfCalculatorImpl implements CpfCalculator {
    
    @Override
    public int calculateFirstDigit(String cpf) {
        int sum = 0;
        int weight = 10;
        
        for (int i = 0; i < 9; i++) {
            sum += Character.getNumericValue(cpf.charAt(i)) * weight;
            weight--;
        }
        
        int remainder = sum % 11;
        return remainder < 2 ? 0 : 11 - remainder;
    }
    
    @Override
    public int calculateSecondDigit(String cpf) {
        int sum = 0;
        int weight = 11;
        
        for (int i = 0; i < 10; i++) {
            sum += Character.getNumericValue(cpf.charAt(i)) * weight;
            weight--;
        }
        
        int remainder = sum % 11;
        return remainder < 2 ? 0 : 11 - remainder;
    }
}


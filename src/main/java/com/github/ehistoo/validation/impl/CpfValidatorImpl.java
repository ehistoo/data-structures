package com.github.ehistoo.validation.impl;

import com.github.ehistoo.validation.CpfValidator;
import com.github.ehistoo.calculator.CpfCalculator;

/**
 * Implementação da validação de CPF
 * Segue o princípio da Responsabilidade Única (SRP) - apenas valida CPF
 * Segue o princípio da Inversão de Dependência (DIP) - depende de abstração (CpfCalculator)
 */
public class CpfValidatorImpl implements CpfValidator {
    
    private final CpfCalculator calculator;
    
    /**
     * Construtor com injeção de dependência
     * @param calculator Calculadora de CPF
     */
    public CpfValidatorImpl(CpfCalculator calculator) {
        this.calculator = calculator;
    }
    
    @Override
    public boolean isValid(String cpf) {
        // Remove formatação
        String cleanCpf = removeFormatting(cpf);
        
        // Verifica se tem 11 dígitos
        if (!hasElevenDigits(cleanCpf)) {
            return false;
        }
        
        // Verifica se todos os dígitos são iguais
        if (allDigitsEqual(cleanCpf)) {
            return false;
        }
        
        // Calcula os dígitos verificadores
        int firstDigit = calculator.calculateFirstDigit(cleanCpf);
        int secondDigit = calculator.calculateSecondDigit(cleanCpf);
        
        // Verifica se os dígitos calculados coincidem com os fornecidos
        int providedFirstDigit = Character.getNumericValue(cleanCpf.charAt(9));
        int providedSecondDigit = Character.getNumericValue(cleanCpf.charAt(10));
        
        return firstDigit == providedFirstDigit && secondDigit == providedSecondDigit;
    }
    
    @Override
    public String removeFormatting(String cpf) {
        if (cpf == null) {
            return "";
        }
        return cpf.replaceAll("[^0-9]", "");
    }
    
    /**
     * Verifica se o CPF tem exatamente 11 dígitos
     * @param cpf CPF sem formatação
     * @return true se tiver 11 dígitos, false caso contrário
     */
    private boolean hasElevenDigits(String cpf) {
        return cpf != null && cpf.length() == 11;
    }
    
    /**
     * Verifica se todos os dígitos do CPF são iguais
     * @param cpf CPF sem formatação
     * @return true se todos os dígitos forem iguais, false caso contrário
     */
    private boolean allDigitsEqual(String cpf) {
        if (cpf == null || cpf.isEmpty()) {
            return true;
        }
        
        char firstDigit = cpf.charAt(0);
        for (int i = 1; i < cpf.length(); i++) {
            if (cpf.charAt(i) != firstDigit) {
                return false;
            }
        }
        return true;
    }
}


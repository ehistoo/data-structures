package com.github.ehistoo.calculator;

/**
 * Interface para cálculos de CPF
 * Segue o princípio da Segregação de Interface (ISP)
 */
public interface CpfCalculator {
    
    /**
     * Calcula o primeiro dígito verificador do CPF
     * @param cpf CPF com 9 primeiros dígitos
     * @return primeiro dígito verificador
     */
    int calculateFirstDigit(String cpf);
    
    /**
     * Calcula o segundo dígito verificador do CPF
     * @param cpf CPF com 10 primeiros dígitos
     * @return segundo dígito verificador
     */
    int calculateSecondDigit(String cpf);
}


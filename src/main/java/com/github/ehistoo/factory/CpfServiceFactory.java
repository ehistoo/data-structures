package com.github.ehistoo.factory;

import com.github.ehistoo.calculator.CpfCalculator;
import com.github.ehistoo.calculator.impl.CpfCalculatorImpl;
import com.github.ehistoo.formatter.CpfFormatter;
import com.github.ehistoo.formatter.impl.CpfFormatterImpl;
import com.github.ehistoo.service.CpfService;
import com.github.ehistoo.validation.CpfValidator;
import com.github.ehistoo.validation.impl.CpfValidatorImpl;

/**
 * Factory para criação de instâncias do CpfService
 * Segue o princípio da Responsabilidade Única (SRP) - apenas cria instâncias
 * Facilita a injeção de dependência
 */
public class CpfServiceFactory {
    
    /**
     * Cria uma instância do CpfService com todas as dependências
     * @return instância configurada do CpfService
     */
    public static CpfService createCpfService() {
        // Cria as dependências
        CpfCalculator calculator = new CpfCalculatorImpl();
        CpfFormatter formatter = new CpfFormatterImpl();
        CpfValidator validator = new CpfValidatorImpl(calculator);
        
        // Cria o serviço com injeção de dependência
        return new CpfService(validator, formatter);
    }
    
    /**
     * Cria uma instância do CpfService com dependências customizadas
     * @param calculator Calculadora de CPF
     * @param formatter Formatador de CPF
     * @return instância configurada do CpfService
     */
    public static CpfService createCpfService(CpfCalculator calculator, CpfFormatter formatter) {
        CpfValidator validator = new CpfValidatorImpl(calculator);
        return new CpfService(validator, formatter);
    }
}


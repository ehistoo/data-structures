package com.github.ehistoo.service;

import com.github.ehistoo.validation.CpfValidator;
import com.github.ehistoo.formatter.CpfFormatter;

/**
 * Serviço principal para operações com CPF
 * Segue o princípio da Responsabilidade Única (SRP) - orquestra validação e formatação
 * Segue o princípio da Inversão de Dependência (DIP) - depende de abstrações
 */
public class CpfService {
    
    private final CpfValidator validator;
    private final CpfFormatter formatter;
    
    /**
     * Construtor com injeção de dependência
     * @param validator Validador de CPF
     * @param formatter Formatador de CPF
     */
    public CpfService(CpfValidator validator, CpfFormatter formatter) {
        this.validator = validator;
        this.formatter = formatter;
    }
    
    /**
     * Valida um CPF
     * @param cpf CPF com ou sem formatação
     * @return true se o CPF for válido, false caso contrário
     */
    public boolean isValid(String cpf) {
        return validator.isValid(cpf);
    }
    
    /**
     * Formata um CPF
     * @param cpf CPF com ou sem formatação
     * @return CPF formatado
     */
    public String format(String cpf) {
        return formatter.format(cpf);
    }
    
    /**
     * Remove formatação de um CPF
     * @param cpf CPF com ou sem formatação
     * @return CPF apenas com números
     */
    public String removeFormatting(String cpf) {
        return formatter.removeFormatting(cpf);
    }
    
    /**
     * Valida e formata um CPF
     * @param cpf CPF com ou sem formatação
     * @return CPF formatado se válido, CPF original se inválido
     */
    public String validateAndFormat(String cpf) {
        if (isValid(cpf)) {
            return format(cpf);
        }
        return cpf;
    }
}


package com.github.ehistoo.validation;

/**
 * Interface para validação de CPF
 * Segue o princípio da Segregação de Interface (ISP)
 */
public interface CpfValidator {
    
    /**
     * Valida um CPF
     * @param cpf CPF com ou sem formatação
     * @return true se o CPF for válido, false caso contrário
     */
    boolean isValid(String cpf);
    
    /**
     * Remove formatação do CPF (pontos, traços, espaços)
     * @param cpf CPF com ou sem formatação
     * @return CPF apenas com números
     */
    String removeFormatting(String cpf);
}


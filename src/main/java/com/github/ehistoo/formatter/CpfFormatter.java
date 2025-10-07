package com.github.ehistoo.formatter;

/**
 * Interface para formatação de CPF
 * Segue o princípio da Segregação de Interface (ISP)
 */
public interface CpfFormatter {
    
    /**
     * Formata um CPF válido com pontos e traço
     * @param cpf CPF sem formatação
     * @return CPF formatado (XXX.XXX.XXX-XX)
     */
    String format(String cpf);
    
    /**
     * Remove formatação do CPF (pontos, traços, espaços)
     * @param cpf CPF com ou sem formatação
     * @return CPF apenas com números
     */
    String removeFormatting(String cpf);
}


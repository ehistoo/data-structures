package com.github.ehistoo.formatter.impl;

import com.github.ehistoo.formatter.CpfFormatter;

/**
 * Implementação da formatação de CPF
 * Segue o princípio da Responsabilidade Única (SRP) - apenas formata CPF
 * Segue o princípio do Aberto/Fechado (OCP) - pode ser estendida sem modificação
 */
public class CpfFormatterImpl implements CpfFormatter {
    
    @Override
    public String format(String cpf) {
        String cleanCpf = removeFormatting(cpf);
        
        if (cleanCpf.length() != 11) {
            return cpf; // Retorna o CPF original se não tiver 11 dígitos
        }
        
        return cleanCpf.substring(0, 3) + "." +
               cleanCpf.substring(3, 6) + "." +
               cleanCpf.substring(6, 9) + "-" +
               cleanCpf.substring(9, 11);
    }
    
    @Override
    public String removeFormatting(String cpf) {
        if (cpf == null) {
            return "";
        }
        return cpf.replaceAll("[^0-9]", "");
    }
}


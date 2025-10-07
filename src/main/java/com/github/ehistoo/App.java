package com.github.ehistoo;

import com.github.ehistoo.factory.CpfServiceFactory;
import com.github.ehistoo.service.CpfService;

/**
 * Aplicação principal para validação de CPF
 * Refatorada seguindo os princípios SOLID
 */
public class App {
  
  public static void main(String[] args) {
    System.out.println("=== Validador de CPF (Arquitetura SOLID) ===");
    
    // Cria o serviço usando Factory (Injeção de Dependência)
    CpfService cpfService = CpfServiceFactory.createCpfService();
    
    // Exemplos de CPFs para teste
    String[] cpfsParaTestar = {
      "111.444.777-35",  // CPF válido
      "123.456.789-09",  // CPF válido
      "000.000.000-00",  // CPF inválido (todos iguais)
      "12345678901",     // CPF inválido
      "11144477735",     // CPF válido sem formatação
      "123.456.789-10"   // CPF inválido
    };
    
    System.out.println("\n=== Teste de Validação ===");
    for (String cpf : cpfsParaTestar) {
      boolean valido = cpfService.isValid(cpf);
      String status = valido ? "VÁLIDO" : "INVÁLIDO";
      String cpfFormatado = cpfService.format(cpf);
      
      System.out.printf("CPF: %-15s | Status: %s%n", cpfFormatado, status);
    }
    
    System.out.println("\n=== Teste de Formatação ===");
    String[] cpfsParaFormatar = {
      "11144477735",
      "12345678909",
      "00000000000"
    };
    
    for (String cpf : cpfsParaFormatar) {
      String formatado = cpfService.format(cpf);
      System.out.printf("Original: %s | Formatado: %s%n", cpf, formatado);
    }
    
    System.out.println("\n=== Teste de Validação e Formatação Combinados ===");
    for (String cpf : cpfsParaTestar) {
      String resultado = cpfService.validateAndFormat(cpf);
      boolean valido = cpfService.isValid(cpf);
      String status = valido ? "VÁLIDO" : "INVÁLIDO";
      
      System.out.printf("CPF: %-15s | Status: %s | Resultado: %s%n", 
                       cpf, status, resultado);
    }
    
    System.out.println("\n=== Demonstração de Arquitetura SOLID ===");
    System.out.println("✓ Single Responsibility: Cada classe tem uma única responsabilidade");
    System.out.println("✓ Open/Closed: Classes abertas para extensão, fechadas para modificação");
    System.out.println("✓ Liskov Substitution: Implementações podem ser substituídas por suas interfaces");
    System.out.println("✓ Interface Segregation: Interfaces específicas e coesas");
    System.out.println("✓ Dependency Inversion: Dependências injetadas via interfaces");
  }
}

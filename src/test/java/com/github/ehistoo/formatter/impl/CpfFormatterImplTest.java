package com.github.ehistoo.formatter.impl;

import com.github.ehistoo.formatter.CpfFormatter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para CpfFormatterImpl
 */
class CpfFormatterImplTest {
    
    private CpfFormatter formatter;
    
    @BeforeEach
    void setUp() {
        formatter = new CpfFormatterImpl();
    }
    
    @Test
    void testFormat_WithValidCpf_ShouldReturnFormattedCpf() {
        // Arrange
        String cpf = "11144477735";
        
        // Act
        String result = formatter.format(cpf);
        
        // Assert
        assertEquals("111.444.777-35", result);
    }
    
    @Test
    void testFormat_WithShortCpf_ShouldReturnOriginalCpf() {
        // Arrange
        String cpf = "1234567890"; // 10 dígitos
        
        // Act
        String result = formatter.format(cpf);
        
        // Assert
        assertEquals(cpf, result);
    }
    
    @Test
    void testRemoveFormatting_WithFormattedCpf_ShouldReturnOnlyNumbers() {
        // Arrange
        String cpf = "111.444.777-35";
        
        // Act
        String result = formatter.removeFormatting(cpf);
        
        // Assert
        assertEquals("11144477735", result);
    }
    
    @Test
    void testRemoveFormatting_WithNullCpf_ShouldReturnEmptyString() {
        // Act
        String result = formatter.removeFormatting(null);
        
        // Assert
        assertEquals("", result);
    }
    
    @Test
    void testRemoveFormatting_WithCpfWithSpaces_ShouldReturnOnlyNumbers() {
        // Arrange
        String cpf = "111 444 777 35";
        
        // Act
        String result = formatter.removeFormatting(cpf);
        
        // Assert
        assertEquals("11144477735", result);
    }
}


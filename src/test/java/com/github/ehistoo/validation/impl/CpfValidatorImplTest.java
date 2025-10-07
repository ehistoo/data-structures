package com.github.ehistoo.validation.impl;

import com.github.ehistoo.calculator.impl.CpfCalculatorImpl;
import com.github.ehistoo.validation.CpfValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para CpfValidatorImpl
 * Demonstra os princípios SOLID em ação
 */
class CpfValidatorImplTest {
    
    private CpfValidator validator;
    
    @BeforeEach
    void setUp() {
        validator = new CpfValidatorImpl(new CpfCalculatorImpl());
    }
    
    @Test
    void testIsValid_WithValidCpf_ShouldReturnTrue() {
        // Arrange
        String cpf = "11144477735";
        
        // Act
        boolean result = validator.isValid(cpf);
        
        // Assert
        assertTrue(result);
    }
    
    @Test
    void testIsValid_WithInvalidCpf_ShouldReturnFalse() {
        // Arrange
        String cpf = "11144477734"; // Último dígito incorreto
        
        // Act
        boolean result = validator.isValid(cpf);
        
        // Assert
        assertFalse(result);
    }
    
    @Test
    void testIsValid_WithShortCpf_ShouldReturnFalse() {
        // Arrange
        String cpf = "1234567890"; // 10 dígitos
        
        // Act
        boolean result = validator.isValid(cpf);
        
        // Assert
        assertFalse(result);
    }
    
    @Test
    void testIsValid_WithAllSameDigits_ShouldReturnFalse() {
        // Arrange
        String cpf = "11111111111";
        
        // Act
        boolean result = validator.isValid(cpf);
        
        // Assert
        assertFalse(result);
    }
    
    @Test
    void testRemoveFormatting_WithFormattedCpf_ShouldReturnOnlyNumbers() {
        // Arrange
        String cpf = "111.444.777-35";
        
        // Act
        String result = validator.removeFormatting(cpf);
        
        // Assert
        assertEquals("11144477735", result);
    }
    
    @Test
    void testRemoveFormatting_WithNullCpf_ShouldReturnEmptyString() {
        // Act
        String result = validator.removeFormatting(null);
        
        // Assert
        assertEquals("", result);
    }
}

package com.github.ehistoo.calculator.impl;

import com.github.ehistoo.calculator.CpfCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para CpfCalculatorImpl
 */
class CpfCalculatorImplTest {
    
    private CpfCalculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new CpfCalculatorImpl();
    }
    
    @Test
    void testCalculateFirstDigit_WithValidCpf_ShouldReturnCorrectDigit() {
        // Arrange
        String cpf = "111444777"; // 9 dígitos
        
        // Act
        int result = calculator.calculateFirstDigit(cpf);
        
        // Assert
        assertEquals(3, result);
    }
    
    @Test
    void testCalculateSecondDigit_WithValidCpf_ShouldReturnCorrectDigit() {
        // Arrange
        String cpf = "1114447773"; // 10 dígitos
        
        // Act
        int result = calculator.calculateSecondDigit(cpf);
        
        // Assert
        assertEquals(5, result);
    }
    
    @Test
    void testCalculateFirstDigit_WithCpfResultingInZero_ShouldReturnZero() {
        // Arrange
        String cpf = "000000000"; // 9 zeros
        
        // Act
        int result = calculator.calculateFirstDigit(cpf);
        
        // Assert
        assertEquals(0, result);
    }
    
    @Test
    void testCalculateSecondDigit_WithCpfResultingInZero_ShouldReturnZero() {
        // Arrange
        String cpf = "0000000000"; // 10 zeros
        
        // Act
        int result = calculator.calculateSecondDigit(cpf);
        
        // Assert
        assertEquals(0, result);
    }
}


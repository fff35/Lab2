package com.calculator;

import com.calculator.calculator.Calculator;
import com.calculator.exception.ExpressionException;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Интеграционные тесты для калькулятора
 */
class IntegrationTest {
    
    @Test
    void testComplexExpression() throws ExpressionException {
        Calculator calculator = new Calculator();
        double result = calculator.calculate("(8 + 4) * (6 - 2) / 3");
        assertEquals(16.0, result, 0.001);
    }
    
    @Test
    void testExpressionWithFunctions() throws ExpressionException {
        Calculator calculator = new Calculator();
        double result = calculator.calculate("sqrt(36) + abs(-9)");
        assertEquals(15.0, result, 0.001);
    }
    
    @Test
    void testMultipleFunctions() throws ExpressionException {
        Calculator calculator = new Calculator();
        double result = calculator.calculate("max(8, 12) + min(5, 9)");
        assertEquals(17.0, result, 0.001);
    }
    
    @Test
    void testFunctionComposition() throws ExpressionException {
        Calculator calculator = new Calculator();
        double result = calculator.calculate("sqrt(max(25, 36))");
        assertEquals(6.0, result, 0.001);
    }
    
    @Test
    void testWithVariables() throws ExpressionException {
        Calculator calculator = new Calculator();
        Map<String, Double> variables = new HashMap<>();
        variables.put("a", 6.0);
        variables.put("b", 4.0);
        variables.put("c", 3.0);
        
        double result = calculator.calculate("a * b + c", variables);
        assertEquals(27.0, result, 0.001);
    }
    
    @Test
    void testComplexWithVariables() throws ExpressionException {
        Calculator calculator = new Calculator();
        Map<String, Double> variables = new HashMap<>();
        variables.put("x", 6.0);
        variables.put("y", 3.0);
        
        double result = calculator.calculate("(x + y) * 2 - x / y", variables);
        assertEquals(16.0, result, 0.001);
    }
    
    @Test
    void testFunctionWithVariables() throws ExpressionException {
        Calculator calculator = new Calculator();
        Map<String, Double> variables = new HashMap<>();
        variables.put("width", 8.0);
        variables.put("height", 4.0);
        
        double result = calculator.calculate("max(width, height) * 2", variables);
        assertEquals(16.0, result, 0.001);
    }
    
    @Test
    void testInvalidExpression() {
        Calculator calculator = new Calculator();
        assertThrows(ExpressionException.class, () -> calculator.calculate("5 + * 6"));
    }
    
    @Test
    void testDivisionByZero() {
        Calculator calculator = new Calculator();
        assertThrows(ExpressionException.class, () -> calculator.calculate("8 / 0"));
    }
    
    @Test
    void testUnknownVariable() {
        Calculator calculator = new Calculator();
        Map<String, Double> variables = new HashMap<>();
        variables.put("a", 2.0);
        
        assertThrows(ExpressionException.class, () -> calculator.calculate("a + b", variables));
    }
    
    @Test
    void testEmptyExpression() {
        Calculator calculator = new Calculator();
        assertThrows(ExpressionException.class, () -> calculator.calculate(""));
    }
    
    @Test
    void testUnbalancedParentheses() {
        Calculator calculator = new Calculator();
        assertThrows(ExpressionException.class, () -> calculator.calculate("(4 + 8"));
    }
    
@Test
    void testComplexNestedFunctions() throws ExpressionException {
    Calculator calculator = new Calculator();
    double result = calculator.calculate("max(min(12, 15), min(8, 10))");
    assertEquals(12.0, result, 0.001);
    }
    
    @Test
    void testExpressionWithAllOperations() throws ExpressionException {
        Calculator calculator = new Calculator();
        double result = calculator.calculate("(8 + 4) * 2 - 12 / 3");
        assertEquals(20.0, result, 0.001);
    }
}
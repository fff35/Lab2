package com.calculator.calculator;

import com.calculator.exception.ExpressionException;
import com.calculator.calculator.functions.FunctionRegistry;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для вычислителя математических выражений
 * @author Bilovus Olga
 * @version 1.0
 */
public class ExpressionEvaluatorTest {
    
    private FunctionRegistry functionRegistry;
    
    @BeforeEach
    public void setUp() {
        functionRegistry = new FunctionRegistry();
    }
    
@Test
public void testSimpleAddition() throws ExpressionException {
    List<Token> tokens = List.of(
        new Token(TokenType.NUMBER, "2"),
        new Token(TokenType.PLUS, "+"),
        new Token(TokenType.NUMBER, "3"),
        new Token(TokenType.EOF)
    );
    Map<String, Double> variables = new HashMap<>();

    ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
    double result = evaluator.evaluate();

    assertEquals(5.0, result, 0.001);
}
    
    @Test
    public void testMultiplicationAndDivision() throws ExpressionException {
        List<Token> tokens = List.of(
            new Token(TokenType.NUMBER, "6"),
            new Token(TokenType.MULTIPLY, "*"),
            new Token(TokenType.NUMBER, "2"),
            new Token(TokenType.DIVIDE, "/"),
            new Token(TokenType.NUMBER, "3"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        double result = evaluator.evaluate();
        
        assertEquals(4.0, result, 0.001);
    }
    
    @Test
    public void testParentheses() throws ExpressionException {
        List<Token> tokens = List.of(
            new Token(TokenType.LEFT_PAREN, "("),
            new Token(TokenType.NUMBER, "2"),
            new Token(TokenType.PLUS, "+"),
            new Token(TokenType.NUMBER, "3"),
            new Token(TokenType.RIGHT_PAREN, ")"),
            new Token(TokenType.MULTIPLY, "*"),
            new Token(TokenType.NUMBER, "4"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        double result = evaluator.evaluate();
        
        assertEquals(20.0, result, 0.001);
    }
    
    @Test
    public void testUnaryMinus() throws ExpressionException {
        List<Token> tokens = List.of(
            new Token(TokenType.UNARY_MINUS, "-"),
            new Token(TokenType.NUMBER, "5"),
            new Token(TokenType.PLUS, "+"),
            new Token(TokenType.NUMBER, "3"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        double result = evaluator.evaluate();
        
        assertEquals(-2.0, result, 0.001);
    }
    
    @Test
    public void testVariables() throws ExpressionException {
        List<Token> tokens = List.of(
            new Token(TokenType.VARIABLE, "x"),
            new Token(TokenType.PLUS, "+"),
            new Token(TokenType.VARIABLE, "y"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        variables.put("x", 5.0);
        variables.put("y", 3.0);
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        double result = evaluator.evaluate();
        
        assertEquals(8.0, result, 0.001);
    }
    
    @Test
    public void testFunctionCall() throws ExpressionException {
        List<Token> tokens = List.of(
            new Token(TokenType.FUNCTION, "sqrt"),
            new Token(TokenType.LEFT_PAREN, "("),
            new Token(TokenType.NUMBER, "16"),
            new Token(TokenType.RIGHT_PAREN, ")"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        double result = evaluator.evaluate();
        
        assertEquals(4.0, result, 0.001);
    }
    
    @Test
    public void testDivisionByZero() {
        List<Token> tokens = List.of(
            new Token(TokenType.NUMBER, "5"),
            new Token(TokenType.DIVIDE, "/"),
            new Token(TokenType.NUMBER, "0"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        assertThrows(ExpressionException.class, () -> evaluator.evaluate());
    }
    
    @Test
    public void testUnknownVariable() {
        List<Token> tokens = List.of(
            new Token(TokenType.VARIABLE, "x"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        assertThrows(ExpressionException.class, () -> evaluator.evaluate());
    }
    
    @Test
    public void testComplexExpression() throws ExpressionException {
        List<Token> tokens = List.of(
            new Token(TokenType.NUMBER, "2"),
            new Token(TokenType.MULTIPLY, "*"),
            new Token(TokenType.LEFT_PAREN, "("),
            new Token(TokenType.NUMBER, "3"),
            new Token(TokenType.PLUS, "+"),
            new Token(TokenType.NUMBER, "4"),
            new Token(TokenType.RIGHT_PAREN, ")"),
            new Token(TokenType.MINUS, "-"),
            new Token(TokenType.NUMBER, "5"),
            new Token(TokenType.EOF)
        );
        Map<String, Double> variables = new HashMap<>();
        
        ExpressionEvaluator evaluator = new ExpressionEvaluator(tokens, functionRegistry, variables);
        double result = evaluator.evaluate();
        
        assertEquals(9.0, result, 0.001);
    }
}
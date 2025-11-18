package com.calculator.calculator;

import com.calculator.exception.ExpressionException;
import com.calculator.calculator.functions.FunctionRegistry;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для лексического анализатора математических выражений
 * @author Bilovus Olga
 * @version 1.0
 */
public class ExpressionParserTest {
    
    private FunctionRegistry functionRegistry;
    
    @BeforeEach
    public void setUp() {
        functionRegistry = new FunctionRegistry();
    }
    
    @Test
    public void testSimpleNumbers() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("123", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(2, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("123", tokens.get(0).getValue());
        assertEquals(TokenType.EOF, tokens.get(1).getType());
    }
    
    @Test
    public void testDecimalNumbers() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("12.34", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(2, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals("12.34", tokens.get(0).getValue());
    }
    
    @Test
    public void testBasicOperators() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("2 + 3 * 4", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(6, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals(TokenType.PLUS, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.MULTIPLY, tokens.get(3).getType());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
        assertEquals(TokenType.EOF, tokens.get(5).getType());
    }
    
    @Test
    public void testParentheses() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("(2 + 3) * 4", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(8, tokens.size());
        assertEquals(TokenType.LEFT_PAREN, tokens.get(0).getType());
        assertEquals(TokenType.NUMBER, tokens.get(1).getType());
        assertEquals(TokenType.PLUS, tokens.get(2).getType());
        assertEquals(TokenType.NUMBER, tokens.get(3).getType());
        assertEquals(TokenType.RIGHT_PAREN, tokens.get(4).getType());
        assertEquals(TokenType.MULTIPLY, tokens.get(5).getType());
        assertEquals(TokenType.NUMBER, tokens.get(6).getType());
        assertEquals(TokenType.EOF, tokens.get(7).getType());
    }
    
    @Test
    public void testUnaryMinus() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("-5 + 3", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(5, tokens.size());
        assertEquals(TokenType.UNARY_MINUS, tokens.get(0).getType());
        assertEquals(TokenType.NUMBER, tokens.get(1).getType());
        assertEquals(TokenType.PLUS, tokens.get(2).getType());
        assertEquals(TokenType.NUMBER, tokens.get(3).getType());
        assertEquals(TokenType.EOF, tokens.get(4).getType());
    }
    
    @Test
    public void testBinaryMinus() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("8 - 3", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(4, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals(TokenType.MINUS, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.EOF, tokens.get(3).getType());
    }
    
    @Test
    public void testFunctions() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("sin(90) + cos(45)", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(10, tokens.size());
        assertEquals(TokenType.FUNCTION, tokens.get(0).getType());
        assertEquals("sin", tokens.get(0).getValue());
        assertEquals(TokenType.LEFT_PAREN, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.RIGHT_PAREN, tokens.get(3).getType());
        assertEquals(TokenType.PLUS, tokens.get(4).getType());
        assertEquals(TokenType.FUNCTION, tokens.get(5).getType());
        assertEquals("cos", tokens.get(5).getValue());
    }
    
    @Test
    public void testVariables() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("x + y * z", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(6, tokens.size());
        assertEquals(TokenType.VARIABLE, tokens.get(0).getType());
        assertEquals("x", tokens.get(0).getValue());
        assertEquals(TokenType.PLUS, tokens.get(1).getType());
        assertEquals(TokenType.VARIABLE, tokens.get(2).getType());
        assertEquals("y", tokens.get(2).getValue());
        assertEquals(TokenType.MULTIPLY, tokens.get(3).getType());
        assertEquals(TokenType.VARIABLE, tokens.get(4).getType());
        assertEquals("z", tokens.get(4).getValue());
        assertEquals(TokenType.EOF, tokens.get(5).getType());
    }
    
    @Test
    public void testFunctionWithMultipleArguments() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("max(5, 10)", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(7, tokens.size());
        assertEquals(TokenType.FUNCTION, tokens.get(0).getType());
        assertEquals("max", tokens.get(0).getValue());
        assertEquals(TokenType.LEFT_PAREN, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.COMMA, tokens.get(3).getType());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
        assertEquals(TokenType.RIGHT_PAREN, tokens.get(5).getType());
        assertEquals(TokenType.EOF, tokens.get(6).getType());
    }
    
@Test
public void testComplexExpression() throws ExpressionException {
    ExpressionParser parser = new ExpressionParser("(x + 5) * sin(y) - sqrt(16)", functionRegistry);
    List<Token> tokens = parser.parse();
    
    // Проверяем последовательность токенов
    Token[] expectedTokens = {
        new Token(TokenType.LEFT_PAREN, "("),
        new Token(TokenType.VARIABLE, "x"),
        new Token(TokenType.PLUS, "+"),
        new Token(TokenType.NUMBER, "5"),
        new Token(TokenType.RIGHT_PAREN, ")"),
        new Token(TokenType.MULTIPLY, "*"),
        new Token(TokenType.FUNCTION, "sin"),
        new Token(TokenType.LEFT_PAREN, "("),
        new Token(TokenType.VARIABLE, "y"),
        new Token(TokenType.RIGHT_PAREN, ")"),
        new Token(TokenType.MINUS, "-"),
        new Token(TokenType.FUNCTION, "sqrt"),
        new Token(TokenType.LEFT_PAREN, "("),
        new Token(TokenType.NUMBER, "16"),
        new Token(TokenType.RIGHT_PAREN, ")"),
        new Token(TokenType.EOF)
    };
    
    for (int i = 0; i < expectedTokens.length; i++) {
        assertEquals(expectedTokens[i].getType(), tokens.get(i).getType());
        if (!expectedTokens[i].getValue().isEmpty()) {
            assertEquals(expectedTokens[i].getValue(), tokens.get(i).getValue());
        }
    }
}
    
    @Test
    public void testEmptyExpression() {
    ExpressionParser parser = new ExpressionParser("", functionRegistry);
    assertThrows(ExpressionException.class, () -> parser.parse());
    }
    
    @Test
    public void testInvalidCharacter() {
        ExpressionParser parser = new ExpressionParser("5 @ 3", functionRegistry);
        assertThrows(ExpressionException.class, () -> parser.parse());
    }
    
    @Test
    public void testMultipleDecimalPoints() {
        ExpressionParser parser = new ExpressionParser("12.34.56", functionRegistry);
        assertThrows(ExpressionException.class, () -> parser.parse());
    }
    
    @Test
    public void testUnaryMinusInComplexContext() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("8 * -2 + -x", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(8, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals(TokenType.MULTIPLY, tokens.get(1).getType());
        assertEquals(TokenType.UNARY_MINUS, tokens.get(2).getType());
        assertEquals(TokenType.NUMBER, tokens.get(3).getType());
        assertEquals(TokenType.PLUS, tokens.get(4).getType());
        assertEquals(TokenType.UNARY_MINUS, tokens.get(5).getType());
        assertEquals(TokenType.VARIABLE, tokens.get(6).getType());
        assertEquals(TokenType.EOF, tokens.get(7).getType());
    }
    
    @Test
    public void testWhitespaceHandling() throws ExpressionException {
        ExpressionParser parser = new ExpressionParser("  2  +  3  *  4  ", functionRegistry);
        List<Token> tokens = parser.parse();
        
        assertEquals(6, tokens.size());
        assertEquals(TokenType.NUMBER, tokens.get(0).getType());
        assertEquals(TokenType.PLUS, tokens.get(1).getType());
        assertEquals(TokenType.NUMBER, tokens.get(2).getType());
        assertEquals(TokenType.MULTIPLY, tokens.get(3).getType());
        assertEquals(TokenType.NUMBER, tokens.get(4).getType());
        assertEquals(TokenType.EOF, tokens.get(5).getType());
    }
}
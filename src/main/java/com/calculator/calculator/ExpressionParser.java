package com.calculator.calculator;

import com.calculator.exception.ExpressionException;
import com.calculator.calculator.functions.FunctionRegistry;

import java.util.ArrayList;
import java.util.List;

/**
 * Лексический анализатор математических выражений.
 * Преобразует строковое математическое выражение в последовательность токенов.
 * Поддерживает числа, операторы, скобки, функции и переменные.
 * @author Bilovus Olga
 * @version 1.0
 */
public class ExpressionParser {
    private final String expression;
    private final FunctionRegistry functionRegistry;
    private int position;
    private char currentChar;
    
    public ExpressionParser(String expression, FunctionRegistry functionRegistry) {
        this.expression = expression.replaceAll("\\s+", "");
        this.functionRegistry = functionRegistry;
        this.position = -1;
        advance();
    }
    
    public List<Token> parse() throws ExpressionException {
        // Добавлена проверка на пустое выражение
        if (expression.isEmpty()) {
            throw new ExpressionException("Пустое выражение");
        }
        
        List<Token> tokens = new ArrayList<>();
        
        while (currentChar != '\0') {
            if (Character.isDigit(currentChar) || currentChar == '.') {
                tokens.add(parseNumber());
            } else if (Character.isLetter(currentChar)) {
                tokens.add(parseIdentifier());
            } else if (currentChar == '+') {
                tokens.add(new Token(TokenType.PLUS, "+"));
                advance();
            } else if (currentChar == '-') {
                // Проверяем, является ли минус унарным
                boolean isUnary = tokens.isEmpty() ||
                    isOperatorOrLeftParen(tokens.get(tokens.size() - 1));
                
                if (isUnary) {
                    tokens.add(new Token(TokenType.UNARY_MINUS, "-"));
                } else {
                    tokens.add(new Token(TokenType.MINUS, "-"));
                }
                advance();
            } else if (currentChar == '*') {
                tokens.add(new Token(TokenType.MULTIPLY, "*"));
                advance();
            } else if (currentChar == '/') {
                tokens.add(new Token(TokenType.DIVIDE, "/"));
                advance();
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LEFT_PAREN, "("));
                advance();
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RIGHT_PAREN, ")"));
                advance();
            } else if (currentChar == ',') {
                tokens.add(new Token(TokenType.COMMA, ","));
                advance();
            } else {
                throw new ExpressionException("Неизвестный символ: '" + currentChar + "'");
            }
        }
        
        tokens.add(new Token(TokenType.EOF));
        return tokens;
    }
    
    private boolean isOperatorOrLeftParen(Token token) {
        TokenType type = token.getType();
        return type == TokenType.PLUS || type == TokenType.MINUS ||
            type == TokenType.UNARY_MINUS || type == TokenType.MULTIPLY || 
            type == TokenType.DIVIDE || type == TokenType.LEFT_PAREN;
    }
    
    private Token parseNumber() {
        StringBuilder sb = new StringBuilder();
        boolean hasDecimal = false;
        
        while (currentChar != '\0' &&
            (Character.isDigit(currentChar) || currentChar == '.')) {
            if (currentChar == '.') {
                if (hasDecimal) {
                    throw new ExpressionException("Неверный формат числа: несколько десятичных точек");
                }
                hasDecimal = true;
            }
            sb.append(currentChar);
            advance();
        }
        
        String numberStr = sb.toString();
        try {
            // Просто проверяем что число валидно, но не передаем значение
            Double.parseDouble(numberStr);
            return new Token(TokenType.NUMBER, numberStr);
        } catch (NumberFormatException e) {
            throw new ExpressionException("Неверный формат числа: " + numberStr);
        }
    }
    
    private Token parseIdentifier() {
        StringBuilder sb = new StringBuilder();
        
        while (currentChar != '\0' && (Character.isLetter(currentChar) || Character.isDigit(currentChar))) {
            sb.append(currentChar);
            advance();
        }
        
        String identifier = sb.toString();
        
        if (functionRegistry.hasFunction(identifier)) {
            return new Token(TokenType.FUNCTION, identifier);
        } else {
            return new Token(TokenType.VARIABLE, identifier);
        }
    }
    
    private void advance() {
        position++;
        if (position < expression.length()) {
            currentChar = expression.charAt(position);
        } else {
            currentChar = '\0';
        }
    }
}
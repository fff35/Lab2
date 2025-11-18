package com.calculator.calculator;

/**
 * Типы токенов для математических выражений
 */
public enum TokenType {
    NUMBER,     // Числа: 123, 45.67
    VARIABLE,   // Переменные: x, y
    PLUS,       // +
    MINUS,
    UNARY_MINUS,     // -
    MULTIPLY,   // *
    DIVIDE,     // /
    POWER,      // ^
    FUNCTION,   // Функции: sin, cos
    LEFT_PAREN, // (
    RIGHT_PAREN,// )
    COMMA,      // ,
    EOF;        // Конец выражения
    
    public boolean isOperator() {
        return this == PLUS || this == MINUS || this == MULTIPLY || this == DIVIDE || this == POWER;
    }
    
    public int getPrecedence() {
        switch (this) {
            case PLUS: case MINUS: return 1;
            case MULTIPLY: case DIVIDE: return 2;
            case POWER: return 3;
            default: return 0;
        }
    }
}
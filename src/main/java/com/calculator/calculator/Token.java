package com.calculator.calculator;

/**
 * Класс, представляющий токен в математическом выражении.
 * Токен - это минимальная значимая единица выражения, такая как число, оператор, функция и т.д.
 * Каждый токен содержит информацию о своем типе, строковом значении, числовом значении (для чисел)
 * и позиции в исходном выражении.
 * 
 * @author Bilovus Olga
 * @version 1.0
 */
public class Token {
    private final TokenType type;
    private final String value;
    private final double numericValue;
    private final int position;
    
    /**
     * Конструктор токена с позицией.
     * Создает новый токен с указанным типом, значением и позицией.
     *
     * @param type тип токена из перечисления TokenType
     * @param value строковое представление значения токена
     * @param position позиция токена в исходной строке выражения (индекс символа)
     */
    public Token(TokenType type, String value, int position) {
        this.type = type;
        this.value = value;
        this.numericValue = 0;
        this.position = position;
    }
    
    /**
     * Конструктор токена с числовым значением и позицией.
     * Создает токен числа с предварительно вычисленным числовым значением.
     *
     * @param type тип токена (должен быть TokenType.NUMBER)
     * @param value строковое представление числа
     * @param numericValue числовое значение токена
     * @param position позиция токена в исходной строке выражения
     */
    public Token(TokenType type, String value, double numericValue, int position) {
        this.type = type;
        this.value = value;
        this.numericValue = numericValue;
        this.position = position;
    }
    
    /**
     * Конструктор токена без позиции.
     * Создает токен для случаев, когда позиция не важна.
     *
     * @param type тип токена из перечисления TokenType
     * @param value строковое представление значения токена
     */
    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
        this.numericValue = 0;
        this.position = -1;
    }
    
    /**
     * Конструктор токена только с типом.
     * Создает токен без значения и позиции (например, для EOF).
     *
     * @param type тип токена из перечисления TokenType
     */
    public Token(TokenType type) {
        this.type = type;
        this.value = "";
        this.numericValue = 0;
        this.position = -1;
    }
    
    /**
     * Возвращает тип токена.
     *
     * @return тип токена из перечисления TokenType
     */
    public TokenType getType() { 
        return type; 
    }
    
    /**
     * Возвращает строковое значение токена.
     * Для чисел - строковое представление числа, для операторов - символ оператора,
     * для функций и переменных - их имя.
     *
     * @return строковое значение токена
     */
    public String getValue() { 
        return value; 
    }
    
    /**
     * Возвращает числовое значение токена.
     * Для токенов типа NUMBER возвращает числовое значение, для остальных - 0.
     *
     * @return числовое значение токена
     */
    public double getNumericValue() {
        return numericValue;
    }
    
    /**
     * Возвращает позицию токена в исходном выражении.
     * Позиция используется для точного указания местоположения ошибок.
     * Возвращает -1, если позиция не установлена.
     *
     * @return индекс символа в исходной строке выражения или -1
     */
    public int getPosition() { 
        return position; 
    }
    
    /**
     * Проверяет, имеет ли токен установленную позицию.
     *
     * @return true если позиция установлена (не -1), иначе false
     */
    public boolean hasPosition() {
        return position != -1;
    }
    
    /**
     * Возвращает строковое представление токена.
     * Формат зависит от типа токена и наличия позиции.
     *
     * @return строковое представление токена для отладки и логирования
     */
    @Override
    public String toString() {
        String base = String.format("Token{type=%s, value='%s'", type, value);
        
        if (type == TokenType.NUMBER && numericValue != 0) {
            base += String.format(", numericValue=%f", numericValue);
        }
        
        if (hasPosition()) {
            base += String.format(", position=%d", position);
        }
        
        return base + "}";
    }
    
    /**
     * Создает токен числа с предварительно вычисленным значением.
     * Вспомогательный метод для удобного создания числовых токенов.
     *
     * @param numberStr строковое представление числа
     * @param numericValue числовое значение
     * @param position позиция в исходной строке
     * @return токен типа NUMBER
     */
    public static Token createNumberToken(String numberStr, double numericValue, int position) {
        return new Token(TokenType.NUMBER, numberStr, numericValue, position);
    }
    
    /**
     * Создает токен числа без позиции.
     *
     * @param numberStr строковое представление числа
     * @param numericValue числовое значение
     * @return токен типа NUMBER
     */
    public static Token createNumberToken(String numberStr, double numericValue) {
        return new Token(TokenType.NUMBER, numberStr, numericValue, -1);
    }
}
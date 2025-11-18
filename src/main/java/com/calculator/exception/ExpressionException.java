package com.calculator.exception;

/**
 * Специализированное исключение для ошибок в математических выражениях.
 * Содержит информацию о позиции ошибки в исходном выражении для точного указания места ошибки.
 * Используется парсером и вычислителем для передачи информации об ошибках синтаксиса и семантики.
 * 
 * @author Bilovus Olga
 * @version 1.0
 */
public class ExpressionException extends RuntimeException {
    private final int position;
    
    /**
     * Конструктор исключения с сообщением и позицией ошибки.
     * Создает исключение с форматированным сообщением, включающим позицию ошибки.
     *
     * @param message описательное сообщение об ошибке
     * @param position позиция (индекс символа) в исходном выражении, где обнаружена ошибка
     */
    public ExpressionException(String message, int position) {
        super(message + " (позиция: " + position + ")");
        this.position = position;
    }
    
    /**
     * Конструктор исключения только с сообщением об ошибке.
     * Используется когда позиция ошибки неизвестна или не важна.
     *
     * @param message описательное сообщение об ошибке
     */
    public ExpressionException(String message) {
        super(message);
        this.position = -1;
    }
    
    /**
     * Конструктор исключения с сообщением и причиной.
     * Используется для обертывания других исключений с сохранением исходной причины.
     *
     * @param message описательное сообщение об ошибке
     * @param cause исходное исключение, вызвавшее эту ошибку
     */
    public ExpressionException(String message, Throwable cause) {
        super(message, cause);
        this.position = -1;
    }
    
    /**
     * Конструктор исключения с сообщением, позицией и причиной.
     * Полная версия конструктора для всех доступных данных об ошибке.
     *
     * @param message описательное сообщение об ошибке
     * @param position позиция ошибки в выражении
     * @param cause исходное исключение, вызвавшее эту ошибку
     */
    public ExpressionException(String message, int position, Throwable cause) {
        super(message + " (позиция: " + position + ")", cause);
        this.position = position;
    }
    
    /**
     * Возвращает позицию в выражении, где произошла ошибка.
     * Позиция представляет собой индекс символа в исходной строке выражения.
     * Используется для выделения места ошибки в пользовательском интерфейсе.
     *
     * @return позиция ошибки в выражении (индекс символа)
     */
    public int getPosition() {
        return position;
    }
    
    /**
     * Проверяет, установлена ли позиция ошибки.
     * Полезно для определения, доступна ли информация о местоположении ошибки.
     *
     * @return true если позиция установлена (не -1), иначе false
     */
    public boolean hasPosition() {
        return position != -1;
    }
    
    /**
     * Создает исключение для ошибки деления на ноль.
     * Вспомогательный метод для единообразного создания ошибок деления на ноль.
     *
     * @return исключение ExpressionException для ошибки деления на ноль
     */
    public static ExpressionException divisionByZero() {
        return new ExpressionException("Деление на ноль");
    }
    
    /**
     * Создает исключение для неизвестной переменной.
     * Вспомогательный метод для единообразного создания ошибок неизвестных переменных.
     *
     * @param variableName имя неизвестной переменной
     * @return исключение ExpressionException для неизвестной переменной
     */
    public static ExpressionException unknownVariable(String variableName) {
        return new ExpressionException("Неизвестная переменная: " + variableName);
    }
    
    /**
     * Создает исключение для неизвестной функции.
     * Вспомогательный метод для единообразного создания ошибок неизвестных функций.
     *
     * @param functionName имя неизвестной функции
     * @return исключение ExpressionException для неизвестной функции
     */
    public static ExpressionException unknownFunction(String functionName) {
        return new ExpressionException("Неизвестная функция: " + functionName);
    }
    
    /**
     * Создает исключение для некорректного количества аргументов функции.
     * Вспомогательный метод для единообразного создания ошибок аргументов функций.
     *
     * @param functionName имя функции
     * @param expected ожидаемое количество аргументов
     * @param actual фактическое количество аргументов
     * @return исключение ExpressionException для некорректного количества аргументов
     */
    public static ExpressionException invalidArgumentCount(String functionName, int expected, int actual) {
        return new ExpressionException(
            String.format("Функция '%s' требует %d аргументов, получено %d", functionName, expected, actual)
        );
    }
}
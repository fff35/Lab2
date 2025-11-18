package com.calculator;

import com.calculator.calculator.Calculator;
import com.calculator.exception.ExpressionException;

import java.util.Scanner;
import java.util.Set;
import java.util.Map;

/**
 * Главный класс приложения калькулятора математических выражений
 */
public class Main {
    
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);
        
        printWelcomeMessage();
        
        while (true) {
            try {
                System.out.print("Введите выражение: ");
                String input = scanner.nextLine().trim();
                
                if (input.equalsIgnoreCase("exit")) {
                    break;
                }
                
                if (input.equalsIgnoreCase("help")) {
                    printHelp();
                    continue;
                }
                
                if (input.isEmpty()) {
                    continue;
                }
                
                processExpression(calculator, input, scanner);
                
            } catch (ExpressionException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Неожиданная ошибка: " + e.getMessage());
            }
            
            System.out.println();
        }
        
        scanner.close();
        System.out.println("Программа завершена.");
    }
    
    /**
     * Обрабатывает математическое выражение
     */
    private static void processExpression(Calculator calculator, String input, Scanner scanner) {
        // Извлекаем переменные из выражения
        Set<String> variables = calculator.extractVariables(input);
        
        // Получаем значения переменных
        Map<String, Double> variableValues = null;
        if (!variables.isEmpty()) {
            System.out.println("Обнаружены переменные: " + variables);
            System.out.println("Для отмены введите 'cancel'");
            variableValues = calculator.getVariableValues(variables, scanner);
            
            // Проверяем отмену
            if (variableValues == null) {
                System.out.println("Вычисление отменено");
                return;
            }
        }
        
        // Вычисляем выражение
        double result = calculator.calculate(input, variableValues);
        System.out.println("Результат: " + result);
    }
    
    /**
     * Выводит приветственное сообщение
     */
    private static void printWelcomeMessage() {
        System.out.println("=== Калькулятор математических выражений ===");
        System.out.println("Поддерживаемые операции: +, -, *, /");
        System.out.println("Поддерживаемые функции: sin, cos, tan, sqrt, log, exp, abs, pow, max, min");
        System.out.println("Команды: 'exit' - выход, 'help' - справка");
        System.out.println();
    }
    
    /**
     * Выводит справку по использованию
     */
    private static void printHelp() {
        System.out.println("\n=== Справка ===");
        System.out.println("Примеры выражений:");
        System.out.println("  2 + 3 * 4");
        System.out.println("  (2 + 3) * 4");
        System.out.println("  sin(3.14) + cos(1.57)");
        System.out.println("  sqrt(x + y) * 2");
        System.out.println("  pow(2, 3) + max(5, 10)");
        System.out.println("\nДоступные функции: sin, cos, tan, sqrt, log, exp, abs, pow, max, min");
        System.out.println();
    }
}
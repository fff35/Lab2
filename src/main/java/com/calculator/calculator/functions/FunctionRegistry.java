package com.calculator.calculator.functions;

import com.calculator.exception.ExpressionException;
import java.util.HashMap;
import java.util.Map;

/**
 * Реестр математических функций для калькулятора
 */
public class FunctionRegistry {
    private final Map<String, MathFunction> functions;
    
    public FunctionRegistry() {
        functions = new HashMap<>();
        registerDefaultFunctions();
    }
    
    private void registerDefaultFunctions() {
        // Тригонометрические функции (радианы)
        registerFunction("sin", args -> {
            validateArgs("sin", args, 1);
            return Math.sin(args[0]);
        });
        
        registerFunction("cos", args -> {
            validateArgs("cos", args, 1);
            return Math.cos(args[0]);
        });
        
        registerFunction("tan", args -> {
            validateArgs("tan", args, 1);
            double result = Math.tan(args[0]);
            if (Double.isInfinite(result)) {
                throw new ExpressionException("Тангенс не определен для данного угла");
            }
            return result;
        });
        
        // Экспоненциальные и логарифмические
        registerFunction("exp", args -> {
            validateArgs("exp", args, 1);
            return Math.exp(args[0]);
        });
        
        registerFunction("log", args -> {
            validateArgs("log", args, 1);
            if (args[0] <= 0) {
                throw new ExpressionException("Логарифм от неположительного числа");
            }
            return Math.log(args[0]);
        });
        
        // Алгебраические функции
        registerFunction("sqrt", args -> {
            validateArgs("sqrt", args, 1);
            if (args[0] < 0) {
                throw new ExpressionException("Квадратный корень из отрицательного числа");
            }
            return Math.sqrt(args[0]);
        });
        
        registerFunction("abs", args -> {
            validateArgs("abs", args, 1);
            return Math.abs(args[0]);
        });
        
        // Функции с несколькими аргументами
        registerFunction("pow", args -> {
            validateArgs("pow", args, 2);
            double result = Math.pow(args[0], args[1]);
            if (Double.isNaN(result)) {
                throw new ExpressionException("Некорректные аргументы для возведения в степень");
            }
            return result;
        });
        
        registerFunction("max", args -> {
            validateArgs("max", args, 2);
            return Math.max(args[0], args[1]);
        });
        
        registerFunction("min", args -> {
            validateArgs("min", args, 2);
            return Math.min(args[0], args[1]);
        });
    }
    
    private void validateArgs(String functionName, double[] args, int expectedCount) {
        if (args.length != expectedCount) {
            throw new ExpressionException(
                String.format("Функция '%s' требует %d аргумент(ов), получено %d", 
                            functionName, expectedCount, args.length)
            );
        }
    }
    
    public void registerFunction(String name, MathFunction function) {
        functions.put(name.toLowerCase(), function);
    }
    
    public boolean hasFunction(String name) {
        return functions.containsKey(name.toLowerCase());
    }
    
    /**
     * Вычисляет значение функции
     */
    public double evaluateFunction(String name, double... args) {
        MathFunction function = functions.get(name.toLowerCase());
        if (function == null) {
            throw new ExpressionException("Неизвестная функция: " + name);
        }
        
        try {
            return function.apply(args);
        } catch (ExpressionException e) {
            throw e; // Пробрасываем наши исключения
        } catch (Exception e) {
            throw new ExpressionException("Ошибка вычисления функции " + name + ": " + e.getMessage());
        }
    }
    
    /**
     * Возвращает множество всех зарегистрированных имен функций
     */
    public java.util.Set<String> getFunctionNames() {
        return new java.util.HashSet<>(functions.keySet());
    }
}
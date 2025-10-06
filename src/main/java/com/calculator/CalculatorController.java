package com.calculator;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {
    @PostMapping("/basic")
    public Map<String, Object> basic(@RequestBody Map<String, String> body) {
        String expr = body.get("expression");
        Map<String, Object> result = new HashMap<>();
        try {
            double value = eval(expr);
            result.put("result", value);
        } catch (Exception e) {
            result.put("error", e.getMessage());
        }
        return result;
    }

    @PostMapping("/scientific")
    public Map<String, Object> scientific(@RequestBody Map<String, String> body) {
        String func = body.get("function");
        double num = Double.parseDouble(body.get("number"));
        Map<String, Object> result = new HashMap<>();
        try {
            double value = scientificCalc(func, num);
            result.put("result", value);
        } catch (Exception e) {
            result.put("error", e.getMessage());
        }
        return result;
    }

    @PostMapping("/convert")
    public Map<String, Object> convert(@RequestBody Map<String, String> body) {
        String from = body.get("from");
        String to = body.get("to");
        double value = Double.parseDouble(body.get("value"));
        Map<String, Object> result = new HashMap<>();
        try {
            double converted = convertUnits(from, to, value);
            result.put("result", converted);
        } catch (Exception e) {
            result.put("error", e.getMessage());
        }
        return result;
    }

    // Basic arithmetic expression evaluator (simple, for demo)
    private double eval(String expr) {
        // For demo: only +, -, *, /, no parentheses
    expr = expr.replaceAll("[^0-9.+\\-*/]", ""); // No illegal escape
    String[] tokens = expr.split("([+\\-*/])", -1); // No illegal escape
        if (tokens.length < 2) throw new IllegalArgumentException("Malformed expression");
        double result = Double.parseDouble(tokens[0]);
        int idx = tokens[0].length();
        while (idx < expr.length()) {
            char op = expr.charAt(idx);
            idx++;
            int nextIdx = idx;
            while (nextIdx < expr.length() && Character.isDigit(expr.charAt(nextIdx))) nextIdx++;
            double next = Double.parseDouble(expr.substring(idx, nextIdx));
            switch (op) {
                case '+': result += next; break;
                case '-': result -= next; break;
                case '*': result *= next; break;
                case '/': if (next == 0) throw new ArithmeticException("Division by zero"); result /= next; break;
            }
            idx = nextIdx;
        }
        return result;
    }

    private double scientificCalc(String func, double num) {
        switch (func.toLowerCase()) {
            case "sqrt": return Math.sqrt(num);
            case "exp": return Math.exp(num);
            case "factorial": return factorial(num);
            case "log": return Math.log(num);
            case "sin": return Math.sin(Math.toRadians(num));
            case "cos": return Math.cos(Math.toRadians(num));
            case "tan": return Math.tan(Math.toRadians(num));
            default: throw new IllegalArgumentException("Unknown function");
        }
    }

    private double factorial(double n) {
        if (n < 0) throw new IllegalArgumentException("Negative factorial");
        if (n == 0) return 1;
        double res = 1;
        for (int i = 1; i <= (int)n; i++) res *= i;
        return res;
    }

    private double convertUnits(String from, String to, double value) {
        // Temperature
        if (from.equals("C") && to.equals("F")) return value * 9/5 + 32;
        if (from.equals("F") && to.equals("C")) return (value - 32) * 5/9;
        if (from.equals("C") && to.equals("K")) return value + 273.15;
        if (from.equals("K") && to.equals("C")) return value - 273.15;
        // Distance
        if (from.equals("m") && to.equals("km")) return value / 1000;
        if (from.equals("km") && to.equals("m")) return value * 1000;
        if (from.equals("m") && to.equals("mi")) return value / 1609.34;
        if (from.equals("mi") && to.equals("m")) return value * 1609.34;
        // Currency (fixed rates for demo)
        if (from.equals("USD") && to.equals("EUR")) return value * 0.93;
        if (from.equals("EUR") && to.equals("USD")) return value / 0.93;
        if (from.equals("USD") && to.equals("INR")) return value * 83;
        if (from.equals("INR") && to.equals("USD")) return value / 83;
        throw new IllegalArgumentException("Invalid conversion");
    }
}

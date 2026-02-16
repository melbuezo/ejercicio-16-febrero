/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package funciones;



/**
 *
 * @author Alexp
 */
public class Funciones_calculo {
    
    private int pos = -1;
    private int ch;
    
    private void nextChar(String exp){
        ch = (++pos < exp.length()? exp.charAt(pos): -1);
    }
    
    //omitir caracteres de espacion en blanco 
    private boolean eat(int charTo, String exp){
        while(ch == ' ') nextChar(exp);
        if(ch == charTo){
            nextChar(exp);
            return true;
        }
        return false;
    }
    
    public double parse(String expression) {
            nextChar(expression);
            double x = parseExpression(expression);
            if (pos < expression.length()) throw new RuntimeException("Inesperada: " + (char)ch);
            return x;
    }
    
    private double parseExpression(String exp){
        double x = parseTerm(exp);
        while(true){
            if(eat('+', exp)) x += parseTerm(exp);
            else if (eat('-', exp)) x  -= parseTerm(exp);
            else return x;
        }
    }
    
    private double parseTerm(String exp){
        double x = parseFactor(exp);
        while(true){
            if(eat('*', exp)) x *= parseFactor(exp);
            else if (eat ('/', exp)) x /= parseFactor(exp);
            else if (eat ('^', exp)) x = Math.pow(x, parseFactor(exp));
        }
    }
    
    private double parseFactor(String exp){
        if(eat('+', exp)) return parseFactor(exp);
        if(eat('-', exp)) return -parseFactor(exp);
        
        double x;
        int starPos = this.pos;
        if(eat('(', exp)){
            x = parseExpression(exp);
            eat(')', exp);
        }else if((ch > '0' && ch <='9')|| ch == '.'){
            
            while((ch > '0' && ch <='9')|| ch == '.') nextChar(exp);
             x = Double.parseDouble(exp.substring(starPos,this.pos));
        }else if(ch >= 'a' && ch<= 'z'){
            // Parse functions (such as sqrt, sin, cos, etc.)
                while (ch >= 'a' && ch <= 'z') nextChar(exp);
                String func = exp.substring(starPos, this.pos);
                x = parseFactor(exp);
                switch (func) {
                    case "sqrt" -> x = Math.sqrt(x);
                    case "cbrt" -> x = Math.cbrt(x);
                    case "log" -> x = Math.log10(x);
                    case "sin" -> x = Math.sin(Math.toRadians(x));
                    case "cos" -> x = Math.cos(Math.toRadians(x));
                    case "tan" -> x = Math.tan(Math.toRadians(x));
                    case "asin" -> x = Math.toDegrees(Math.asin(x));
                    case "acos" -> x = Math.toDegrees(Math.acos(x));
                    case "atan" -> x = Math.toDegrees(Math.atan(x));
                    case "!" -> x = factorial((int) x);
                    case "%" -> x = x / 100.0;
                    case "|x|" -> x = Math.abs(x);
                    default -> throw new RuntimeException("Unknown function: " + func);
                }
        }else{
            throw new RuntimeException("Unknown function: " + (char)ch);
        }
        return x;
    }
}

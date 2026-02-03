package CalcLog.pckg.myapp;

public class CalcLog {
    
    public double calcular(double numero1, double numero2, String operacion) {
        double resultado = 0;
        
        switch(operacion.toLowerCase()) {
            case "suma":
                resultado = numero1 + numero2;
                break;
                
            case "resta":
                resultado = numero1 - numero2;
                break;
                
            case "multiplicacion":
                resultado = numero1 * numero2;
                break;
                
            case "division":
                if (numero2 == 0) {
                    throw new ArithmeticException("No se puede dividir por cero");
                }
                resultado = numero1 / numero2;
                break;
                
            default:
                throw new IllegalArgumentException("Operación no válida");
        }
        
        return resultado;
    }
    
    
    public String obtenerSimbolo(String operacion) {
        switch(operacion.toLowerCase()) {
            case "suma": 
                return "+";
            case "resta": 
                return "-";
            case "multiplicacion": 
                return "*";
            case "division": 
                return "/";
            default: 
                return "?";
        }
    }
}
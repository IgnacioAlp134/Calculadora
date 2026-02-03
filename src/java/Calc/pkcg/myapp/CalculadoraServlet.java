package Calc.pkcg.myapp;

import CalcLog.pckg.myapp.CalcLog;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CalculadoraServlet")
public class CalculadoraServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            //Leer los parámetros del formulario
            String numero1Str = request.getParameter("numero1");
            String numero2Str = request.getParameter("numero2");
            String operacion = request.getParameter("operacion");
            
            //Convertir a tipo numérico
            double numero1 = Double.parseDouble(numero1Str);
            double numero2 = Double.parseDouble(numero2Str);
            
            //Crear instancia de Calculadora 
            CalcLog calc = new CalcLog();
            double resultado = calc.calcular(numero1, numero2, operacion);
            String simbolo = calc.obtenerSimbolo(operacion);
            
            //Mostrar resultado 
            mostrarResultado(out, numero1, numero2, operacion, simbolo, resultado);
            
        } catch (NumberFormatException e) {
            mostrarError(out, "Error: Por favor ingrese números válidos");
        } catch (ArithmeticException e) {
            mostrarError(out, "Error: " + e.getMessage());
        } catch (Exception e) {
            mostrarError(out, "Error: " + e.getMessage());
        } finally {
            out.close();
        }
    }
    
    // Método para mostrar el resultado
    private void mostrarResultado(PrintWriter out, double numero1, double numero2, 
                                  String operacion, String simbolo, double resultado) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='es'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>Resultado - Calculadora</title>");
        out.println("    <link rel='stylesheet' href='Estilos.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class='container'>");
        out.println("        <div class='success-icon'>✓</div>");
        out.println("        <h1>Resultado de la Operación</h1>");
        
        out.println("        <div class='operacion'>");
        out.println("            <p class='operacion-text'>" + numero1 + " " + simbolo + " " + numero2 + " = " + resultado + "</p>");
        out.println("        </div>");
        
        out.println("        <div class='detalle'>");
        out.println("            <div class='detalle-item'>");
        out.println("                <span class='label'>Operación realizada:</span>");
        out.println("                <span class='value'>" + operacion.substring(0, 1).toUpperCase() + operacion.substring(1) + "</span>");
        out.println("            </div>");
        out.println("            <div class='detalle-item'>");
        out.println("                <span class='label'>Resultado:</span>");
        out.println("                <span class='value'>" + resultado + "</span>");
        out.println("            </div>");
        out.println("        </div>");
        
        out.println("        <a href='/Calculadora/index.html' class='btn-volver'>← Realizar otra operación</a>");
        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }
    
    // Método para mostrar errores
    private void mostrarError(PrintWriter out, String mensaje) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='es'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>Error - Calculadora</title>");
        out.println("    <link rel='stylesheet' href='Estilos.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class='container'>");
        out.println("        <div class='error-icon'>❌</div>");
        out.println("        <h1>Error</h1>");
        out.println("        <p class='mensaje-error'>" + mensaje + "</p>");
        out.println("        <a href='/Calculadora/index.html' class='btn-volver'>← Volver al formulario</a>");
        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("calculadora.html");
    }
}
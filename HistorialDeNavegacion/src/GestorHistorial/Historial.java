package GestorHistorial;

import java.util.Stack;

public class Historial {
    private Stack<String> pilaAtras;
    private Stack<String> pilaAdelante;
    private String actual;

    public Historial(String paginaInicio) {
        this.pilaAtras = new Stack<>();
        this.pilaAdelante = new Stack<>();
        this.actual = paginaInicio;
    }

    public String getActual(){
        return actual;
    }

    public boolean canRetroceder(){
        return !pilaAtras.isEmpty();
    }

    public boolean canAvanzar(){
        return !pilaAdelante.isEmpty();
    }

    public void visitar (String url){
        pilaAtras.push(actual);
        actual = url;
        if (!pilaAdelante.isEmpty()) {
            System.out.println("Limpiando pila Adelante...");
            pilaAdelante.clear();
        }
    }

    public String retroceder() {
        if (canRetroceder()) {
            pilaAdelante.push(actual);

            actual = pilaAtras.pop();
            return actual;
        }
        return null;
    }

    public String avanzar() {
        if (canAvanzar()) {
            pilaAdelante.push(actual);
            actual = pilaAdelante.pop();
            return actual;
        }
        return null;
    }
}

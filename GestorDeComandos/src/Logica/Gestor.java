package Logica;

import java.util.Stack;

public class Gestor {
    private Stack<Comado> pilaDeshacer = new Stack<>();
    private Stack<Comado> pilaRehacer = new Stack<>();
    private EditorTexto editor;

    public Gestor(EditorTexto editor) {
        this.editor = editor;
    }

    public void ejecutar(Comado cmd) {
        cmd.ejecutar();
        pilaDeshacer.push(cmd);
        if (!pilaDeshacer.isEmpty()) {
            System.out.println("Limpiando pila...");
            pilaRehacer.clear();
        }
    }

    public void deshacer() {
        if (!pilaDeshacer.isEmpty()) {
            Comado cmd = pilaDeshacer.pop();
            cmd.deshacer();
            pilaRehacer.push(cmd);
            System.out.println("Deshacer ejecutado");
        }else {
            System.out.println("No hay pila");
        }
    }

    public void rehacer() {
        if (!pilaRehacer.isEmpty()) {
            Comado cmd = pilaRehacer.pop();
            cmd.ejecutar();
            pilaDeshacer.push(cmd);
            System.out.println("Rehacer ejecutado");
        }else {
            System.out.println("No hay pila");
        }
    }
}

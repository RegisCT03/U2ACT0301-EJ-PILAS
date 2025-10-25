//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import Logica.*;
public class Main {
    public static void main(String[] args) {
        EditorTexto editor = new EditorTexto();
        Gestor gestor = new Gestor(editor);

        System.out.println("Estado inicial: '" + editor.getTexto() + "'");

        // Escribir
        gestor.ejecutar(new Comandos(editor, "Hola", 0));
        System.out.println("Texto: '" + editor.getTexto() + "'");
        gestor.ejecutar(new Comandos(editor, " Mundo", 4));
        System.out.println("Texto: '" + editor.getTexto() + "'");

        // Deshacer (Ctrl+Z)
        gestor.deshacer();
        System.out.println("Texto: '" + editor.getTexto() + "'");

        // Rehacer (Ctrl+Y)
        gestor.rehacer();
        System.out.println("Texto: '" + editor.getTexto() + "'");

        // Limpia Rehacer
        gestor.deshacer(); // Deshace " Mundo"
        System.out.println("Texto: '" + editor.getTexto() + "'");
        gestor.ejecutar(new Comandos(editor, "!", 4));
        System.out.println("Texto: '" + editor.getTexto() + "'");
        gestor.rehacer();
        System.out.println("Texto final: '" + editor.getTexto() + "'");
    }
}
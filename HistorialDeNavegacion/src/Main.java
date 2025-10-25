//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import GestorHistorial.Historial;
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Simulación de Navegador ---");
        Historial nav = new Historial("google.com");

        System.out.println("Página actual: " + nav.getActual());

        nav.visitar("wikipedia.org");
        System.out.println("Página actual: " + nav.getActual());

        nav.visitar("github.com");
        System.out.println("Página actual: " + nav.getActual());

        // Retroceder
        System.out.println("\nPresionando ATRÁS...");
        nav.retroceder();
        System.out.println("Página actual: " + nav.getActual());

        System.out.println("Presionando ATRÁS...");
        nav.retroceder();
        System.out.println("Página actual: " + nav.getActual());

        // Avanzar
        System.out.println("\nPresionando ADELANTE...");
        nav.avanzar();
        System.out.println("Página actual: " + nav.getActual());

        // Visitar nueva URL limpia 'Adelante'
        System.out.println("\nVisitando NUEVA URL (youtube.com)...");
        nav.visitar("youtube.com");
        System.out.println("Página actual: " + nav.getActual());

        System.out.println("\n¿Se puede Avanzar? (false): " + nav.canAvanzar());

        System.out.println("\nPresionando ATRÁS...");
        nav.retroceder();
        System.out.println("Página actual: " + nav.getActual()); // wikipedia.org
    }
}
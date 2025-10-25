package Logica;

public class Comandos implements Comado{
    private EditorTexto editor;
    private String textoInsertar;
    private int posicion;

    public Comandos(EditorTexto editor, String texto, int posicion) {
        this.editor = editor;
        this.textoInsertar = texto;
        this.posicion = posicion;
    }

    @Override
    public void ejecutar() {
        editor.insertar(textoInsertar, posicion);
    }

    @Override
    public void deshacer(){
        editor.borrar(posicion,textoInsertar.length());
    }
}

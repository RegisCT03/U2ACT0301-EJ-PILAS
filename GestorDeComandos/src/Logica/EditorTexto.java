package Logica;

public class EditorTexto {
    private StringBuilder texto = new StringBuilder();

    public void insertar(String s, int pos){
        texto.insert(pos, s);
    }

    public void borrar(int pos, int len){
        String s = texto.substring(pos, pos + len);
        texto.delete(pos, pos + len);
    }

    public String getTexto(){
        return texto.toString();
    }
}

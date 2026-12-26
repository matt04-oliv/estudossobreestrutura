public class Node {

    private String titulo;
    private Node proximo;

    public Node(String titulo) {
        this.titulo = titulo;
        this.proximo = null;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public Node getProximo(){
        return proximo;
    }

    public void setProximo(Node proximo){
        this.proximo = proximo;
    }

    @Override
public String toString() {
    return "Nó {Titulo = " + titulo + "}";
}




}
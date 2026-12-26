public class Playlist{
    private Node inicio;

    public void adicionarNoInicio(String titulo){
        Node novoNo = new Node(titulo);
        novoNo.setProximo(inicio);
        inicio = novoNo;

    }

    public void imprimir(){
        Node atual = inicio;

        while(atual != null){
            System.out.print(atual.getTitulo() + " - > ");
            atual = atual.getProximo(); // pula linha
        }
        System.out.println("null");

    }



}

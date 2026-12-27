public class Playlist{
    private Node inicio;
    private Node fim;

    public void adicionarNoInicio(String titulo){
        Node novoNo = new Node(titulo);
        novoNo.setProximo(inicio);
        inicio = novoNo;

    }

    public void adicionarNoFinal(String titulo){

            Node novoNo = new Node(titulo);

            if (inicio == null) {
                inicio = novoNo;
                return;
            }

            Node atual = inicio;

            while(atual.getProximo() != null){
                atual = atual.getProximo();
            }

            atual.setProximo(novoNo);
        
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

public class Playlist{
    private Node inicio;

    public void adicionarNoInicio(String titulo){
        Node novoNo = new Node(titulo);
        novoNo.setProximo(inicio);
        inicio = novoNo;

    }

    public void adicionarNoFim(String titulo){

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


    public int tamanho(){
        int contador = 0;

        Node atual = inicio;
        while(atual != null){
            contador++;
            atual = atual.getProximo();
        }
        return contador;
    }

    public boolean contem(String titulo){
        Node atual = inicio;
        while(atual != null){
            if (atual.getTitulo().equals(titulo)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    public void removerPrimeira(){
        if (inicio == null) {
            return;
        }
        inicio = inicio.getProximo();
    }

    public void removerPorTitulo(String titulo){
    Node anterior = null;
    Node atual = inicio;

    while (atual != null) {
        if (atual.getTitulo().equals(titulo)) {
            if (anterior == null) {
                removerPrimeira();
            } else {
               anterior.setProximo(atual.getProximo());
                
            }
            return;
        }
        anterior = atual;
        atual = atual.getProximo();
    }
}

}

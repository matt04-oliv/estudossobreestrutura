import java.util.Objects;

public class ListaEncadeada<T> {
    private Node<T> inicio;
    private Node<T> fim; 

    public boolean estaVazia() { 
        return inicio == null;
    }

    public T primeiro() { 
        if (estaVazia()) {
            return null;
        }
        return inicio.getValor();
    }

    public void adicionarNoInicio(T valor) {
        Node<T> novoNo = new Node<>(valor);

        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo; 
        } else {
            novoNo.setProximo(inicio);
            inicio = novoNo;
        }
    }

    public void adicionarNoFim(T valor) {
        Node<T> novoNo = new Node<>(valor);

        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo; 
        } else {
            fim.setProximo(novoNo); 
            fim = novoNo;
        }
    }

    public void imprimir() {
        Node<T> atual = inicio;

        while (atual != null) {
            System.out.print(atual.getValor() + " -> ");
            atual = atual.getProximo();
        }
        System.out.println("null");
    }

    public int tamanho() {
        int contador = 0;
        Node<T> atual = inicio;

        while (atual != null) {
            contador++;
            atual = atual.getProximo();
        }
        return contador;
    }

    public boolean contem(T valor) {
        Node<T> atual = inicio;

        while (atual != null) {
            if (Objects.equals(atual.getValor(), valor)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    public T removerPrimeira() {
        if (estaVazia()) {
            return null;
        }

        T valorRemovido = inicio.getValor();
        inicio = inicio.getProximo();

        if (inicio == null) {
            fim = null; 
        }

        return valorRemovido;
    }

    public void removerPorValor(T valor) {
        Node<T> anterior = null;
        Node<T> atual = inicio;

        while (atual != null) {
            if (Objects.equals(atual.getValor(), valor)) {
                if (anterior == null) {
                    removerPrimeira();
                } else {
                    anterior.setProximo(atual.getProximo());

                    if (atual == fim) {
                        fim = anterior;
                    }
                }
                return;
            }
            anterior = atual;
            atual = atual.getProximo();
        }
    }
}
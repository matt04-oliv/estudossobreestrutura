public class Main {
    public static void main(String[] args) {
        System.out.println("--- String ---");
        ListaEncadeada<String> nomes = new ListaEncadeada<>();
        System.out.println(nomes.estaVazia());
        nomes.adicionarNoFim("Bruno");
        nomes.adicionarNoFim("Carla");
        nomes.adicionarNoInicio("Ana");
        nomes.imprimir();
        System.out.println(nomes.tamanho());
        System.out.println(nomes.contem("Bruno"));
        System.out.println(nomes.primeiro());
        System.out.println(nomes.removerPrimeira());
        nomes.removerPorValor("Carla");
        nomes.imprimir();

        System.out.println("--- Integer ---");
        ListaEncadeada<Integer> numeros = new ListaEncadeada<>();
        numeros.adicionarNoFim(10);
        numeros.adicionarNoFim(20);
        numeros.adicionarNoFim(30);
        int soma = numeros.primeiro() + numeros.removerPrimeira();
        System.out.println(soma);
        numeros.imprimir();
        System.out.println(numeros.removerPrimeira());
        System.out.println(numeros.removerPrimeira());
        System.out.println(numeros.removerPrimeira());
        System.out.println(numeros.estaVazia());

        System.out.println("--- Playlist ---");
        ListaEncadeada<Musica> playlist = new ListaEncadeada<>();
        Musica rock = new Musica("Iron Man - Black Sabbath ");
        playlist.adicionarNoFim(rock);
        playlist.adicionarNoFim(new Musica("Change - Deftones"));
        playlist.imprimir();
        System.out.println(playlist.contem(rock));
        System.out.println(playlist.contem(new Musica("Bender - Sevendust")));

        System.out.println("--- Teste do fim ---");
        ListaEncadeada<Integer> t = new ListaEncadeada<>();
        t.adicionarNoFim(1);
        t.removerPrimeira();
        t.adicionarNoFim(2);
        t.adicionarNoFim(3);
        t.imprimir();
        t.removerPorValor(3);
        t.adicionarNoFim(4);
        t.imprimir();
    }
}
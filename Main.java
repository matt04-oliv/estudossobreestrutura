public class Main {
    public static void main(String[]args){

        
    Playlist p = new Playlist();
System.out.println(p.tamanho());       // 0
p.removerPrimeira();                    // não pode dar erro
p.adicionarNoFim("A");
p.adicionarNoFim("B");
p.adicionarNoFim("C");
System.out.println(p.tamanho());       // 3
System.out.println(p.contem("B"));     // true
System.out.println(p.contem("Z"));     // false
p.removerPrimeira();
p.imprimir();                           // B -> C -> null
System.out.println(p.tamanho());       // 2



    }
    
}

public class Main {
    public static void main(String[]args){

        Node primeiro = new Node(10);
        Node segundo = new Node(20);
        Node terceiro = new Node(40);

    primeiro.setProximo(segundo);
    segundo.setProximo(terceiro);

    System.out.println(
    primeiro.getProximo().getProximo().getProximo()
);

    }
    
}

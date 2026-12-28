	# Anotações: Nós e Listas Encadeadas em Java

_Resumo teórico dos estudos: o que é um nó, por que ele existe, como encadear, inserir e remover, e quais cuidados tomar._

## 1. O que é um nó

Um **nó** é um objeto que guarda duas coisas: um **dado** e uma **referência para o próximo nó**.

```java
public class Node {
    private String titulo;   // o dado
    private Node proximo;    // a seta para o próximo nó (null se for o último)

    public Node(String titulo) { this.titulo = titulo; }

    public String getTitulo() { return titulo; }
    public Node getProximo() { return proximo; }
    public void setProximo(Node proximo) { this.proximo = proximo; }
}
```

**Analogia:** uma caça ao tesouro. Cada pista guarda uma informação e diz onde está a próxima. A última diz que acabou (`null`). Você só segura a primeira pista e vai seguindo as setas.

## 2. Referência: a seta

- Em Java, uma variável de objeto **não guarda o objeto, guarda uma referência (uma seta) para ele**.
- Por isso o atributo `proximo` pode apontar para outro `Node` sem que um esteja dentro do outro.
- `null` significa “não aponta para nada”. Em uma lista encadeada, é o marcador de fim.
- **Regra de ouro:** um objeto continua existindo enquanto alguma referência apontar para ele.

## 3. Encadeamento

Encadear é ligar as setas de um nó ao outro:

```java
Node a = new Node("A");
Node b = new Node("B");
Node c = new Node("C");
a.setProximo(b);
b.setProximo(c);
```

```
inicio
  │
  ▼
┌────┬───┐    ┌────┬───┐    ┌────┬──────┐
│ A  │ ●─┼───►│ B  │ ●─┼───►│ C  │ null │
└────┴───┘    └────┴───┘    └────┴──────┘
```

- Uma **lista encadeada** é uma referência `inicio` (a cabeça) mais a corrente de nós.
- Cada nó conhece apenas o próximo. Não existe “pular direto para o 500º”: é preciso seguir as setas.

## 4. Percorrendo a lista

Este padrão se repete em quase tudo (`imprimir`, `tamanho`, `contem`, achar o último nó):

```java
Node atual = inicio;
while (atual != null) {
    System.out.println(atual.getTitulo());
    atual = atual.getProximo();   // anda uma casa
}
```

Se esquecer de avançar o `atual`, o loop nunca termina.

## 5. Por que existem nós: o problema do array

Um array é um bloco de posições coladas, com tamanho fixo:

```
┌────┬────┬────┬────┐
│ 10 │ 20 │ 30 │ __ │   posições 0, 1, 2, 3
└────┴────┴────┴────┘
```

Isso causa três problemas:

1. **Tamanho fixo:** para crescer, é preciso criar um array maior e copiar tudo.
2. **Inserir no início ou no meio** obriga a empurrar todos os outros itens uma casa.
3. **Exige um bloco contínuo** de memória.

Com nós, cada item é independente e pode morar em qualquer lugar da memória. A lista cresce um nó por vez, e inserir ou remover é só **redirecionar setas**.

|   |   |   |
|---|---|---|
|Operação|Array / ArrayList|Nós encadeados|
|Acessar pela posição|O(1), direto|O(n), segue as setas|
|Inserir no início|O(n), empurra todos|O(1), redireciona 2 setas|
|Remover do início|O(n), empurra todos|O(1), move o `inicio`|
|Inserir no fim|O(1) em média (copia tudo quando enche)|O(n) sem `fim`; O(1) com `fim`|
|Buscar por valor|O(n)|O(n)|
|Memória|Compacta|Cada nó gasta uma seta a mais|

_O(1) = custo constante, não depende do tamanho. O(n) = o custo cresce junto com o tamanho._

## 6. Inserir

### No início

```java
Node novo = new Node(titulo);
novo.setProximo(inicio);   // 1º: o novo aponta para o antigo primeiro
inicio = novo;             // 2º: o início passa a ser o novo
```

```
Antes:    inicio ─► [B] ─► [C] ─► null
Passo 1:  novo ─► [B]            (inicio ainda aponta para B)
Passo 2:  inicio ─► [A] ─► [B] ─► [C] ─► null
```

**A ordem importa.** Se `inicio = novo` vier primeiro, a única referência ao antigo primeiro nó é perdida. Depois, `novo.setProximo(inicio)` faz o novo apontar para si mesmo: a lista vira `A -> A -> A...` sem fim, e B e C ficam perdidos.

**Regra:** antes de mexer em uma seta, garanta que o que ela apontava já está guardado em outro lugar.

### No fim

```java
Node novo = new Node(titulo);
if (inicio == null) {          // lista vazia
    inicio = novo;
    return;
}
Node atual = inicio;
while (atual.getProximo() != null) {
    atual = atual.getProximo();   // vai até o último nó
}
atual.setProximo(novo);
```

Precisa percorrer porque só temos a ponta `inicio` e cada nó conhece apenas o próximo. Com um atributo extra `fim`, inserir no fim fica direto, sem percorrer nada.

### No meio (depois de um nó x)

```java
novo.setProximo(x.getProximo());   // 1º: o novo aponta para o que vinha depois
x.setProximo(novo);                // 2º: x aponta para o novo
```

Mesma lógica de ordem. Redirecionar é barato, mas **achar** o ponto de inserção exige percorrer a lista.

## 7. Remover

### O primeiro nó

```java
if (inicio != null) {
    inicio = inicio.getProximo();
}
```

Sempre verificar a lista vazia antes.

### Um nó do meio ou do fim: `anterior` e `atual`

Para remover um nó, o **anterior** precisa pular ele. Por isso se percorre a lista com duas referências andando juntas:

```java
Node anterior = null;
Node atual = inicio;

while (atual != null) {
    if (atual.getTitulo().equals(titulo)) {
        if (anterior == null) {
            removerPrimeira();                         // era o primeiro
        } else {
            anterior.setProximo(atual.getProximo());   // o anterior pula o atual
        }
        return;
    }
    anterior = atual;                // os dois andam juntos
    atual = atual.getProximo();
}
```

```
Antes:   anterior ─► [atual] ─► [depois]
Depois:  anterior ──────────► [depois]      ([atual] fica sem ninguém apontando)
```

Casos para sempre testar: remover o primeiro, um do meio, o último, um título que não existe e a lista vazia.

### O que acontece com o nó removido: garbage collector

- Depois da remoção, nenhuma referência aponta para o nó antigo: ele fica **inalcançável**.
- O **garbage collector** (coletor de lixo) libera automaticamente a memória dos objetos inalcançáveis. Em Java não existe apagar objeto manualmente.
- É a mesma ideia do bug da inserção com a ordem trocada: perder nós sem querer é deixá-los inalcançáveis. Na remoção, isso é feito de propósito.

## 8. Início e fim: base de pilha e fila

- **Pilha (LIFO):** entra e sai pelo mesmo lado (o início). O último a entrar é o primeiro a sair.
- **Fila (FIFO):** entra pelo fim e sai pelo início. O primeiro a entrar é o primeiro a sair. Para as duas pontas serem diretas, a lista guarda `inicio` e `fim`.
- No Java do dia a dia, usa-se `ArrayDeque`/`Deque` para as duas, e não a classe antiga `Stack`.

## 9. Quando usar e quando não usar

- **Nós se saem bem** quando há muitas inserções e remoções nas pontas, o tamanho é imprevisível e não se precisa acessar por posição.
- **Array / ArrayList se saem bem** quando se acessa por posição, percorre muito e se quer economizar memória.
- Na prática, o `ArrayList` costuma ser a escolha padrão e o `LinkedList` raramente compensa. O valor de estudar nós é entender a ideia de itens ligados por referências, que está por trás de árvores, grafos, pilhas, filas e até do `HashMap` (cada balde guarda uma corrente de nós).

## 10. Checklist de erros clássicos

1. **Ordem trocada na inserção:** perde a lista ou cria um nó apontando para si mesmo.
2. **Esquecer de avançar `atual` no loop:** loop infinito (no `removerPorTitulo`, travar também por não andar `anterior`).
3. **Esquecer a lista vazia** (`inicio == null`): `NullPointerException`.
4. **Remover o primeiro como se fosse do meio:** quando `anterior == null`, usar `removerPrimeira()`.
5. **Chamar `setProximo(x)` sem dizer em qual nó:** o certo é `anterior.setProximo(x)`.
6. **Comparar Strings com `==`:** usar sempre `.equals`.
7. **Usar `atual.getProximo()` quando `atual` é `null`:** `NullPointerException`.

**Dicas de método:** desenhe as setas no papel antes de codar e, quando travar, use o debugger do VS Code (breakpoint com F9, rodar com F5 e avançar com F10) para ver `atual` e `anterior` a cada volta.

## 11. Próximo passo: Generics

O `Node` guarda apenas `String`. Para guardar `int`, `Conta` ou `Cliente`, seria preciso copiar a classe várias vezes. **Generics** resolve isso: `Node<T>` guarda qualquer tipo `T`, escolhido na hora de criar. Exercício de fixação: transformar `Node` e `Playlist` em versões genéricas.

## 12. Perguntas de revisão

**O que é um nó?** Um objeto com um dado e uma referência para o próximo nó.

**O que significa `null` no `proximo`?** O fim da corrente.

**Por que a ordem importa ao inserir no início?** Porque primeiro é preciso guardar o antigo primeiro no novo nó. Se mover o `inicio` antes, a lista antiga se perde.

**Por que inserir no fim exige percorrer a lista?** Porque só temos o início e cada nó conhece apenas o próximo.

**Como remover um nó do meio?** Fazendo o `anterior` apontar para o próximo do `atual`.

**O que acontece com o nó removido?** Ele fica inalcançável e o garbage collector libera a memória.

**Quando um array é melhor que nós?** Quando se precisa acessar itens pela posição, direto.
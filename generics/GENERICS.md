# Anotações: Generics em Java

_Resumo teórico: o problema que Generics resolve, como escrever classes e métodos genéricos, restrições de tipo e os cuidados principais._

## 1. A ideia em uma frase

**Generics** permite escrever uma classe ou um método que funciona com vários tipos, **sem perder a checagem de tipos**. O tipo vira um **parâmetro**: assim como um método recebe _valores_, uma classe genérica recebe _tipos_.

## 2. O problema antes dos Generics

Como escrever uma `Caixa` que guarde `String`, `Integer`, `Conta`...?

- **Uma classe por tipo** (`CaixaString`, `CaixaInteger`...): o mesmo código copiado várias vezes.
- **Usar `Object`**, que aceita qualquer coisa. Mas ao retirar o valor, o Java só sabe que é um `Object`, e é preciso fazer um **cast**:

```java
class CaixaAntiga {
    private Object conteudo;
    public void guardar(Object o) { conteudo = o; }
    public Object pegar() { return conteudo; }
}

CaixaAntiga caixa = new CaixaAntiga();
caixa.guardar("texto");
String s = caixa.pegar();              // não compila: Object não é String
Integer n = (Integer) caixa.pegar();   // compila, mas quebra ao executar
```

O segundo caso compila normalmente e só falha com o programa rodando:

```
ClassCastException: class java.lang.String cannot be cast to class java.lang.Integer
```

**Analogia:** a caixa com `Object` é uma caixa sem etiqueta (cabe tudo, e você adivinha o que tem dentro). A genérica é uma caixa etiquetada, que recusa o que não combina.

## 3. A solução: parâmetro de tipo

```java
public class Caixa<T> {
    private T conteudo;
    public void guardar(T conteudo) { this.conteudo = conteudo; }
    public T pegar() { return conteudo; }
}

Caixa<String> cs = new Caixa<>();
cs.guardar("texto");
String s = cs.pegar();    // sem cast

cs.guardar(10);
// erro de compilação: incompatible types: int cannot be converted to String
```

- `T` é o **parâmetro de tipo**. Quem usa a classe escolhe o tipo, e o `T` é substituído por ele em todo lugar.
- O `<>` na criação é o **diamond**: o Java descobre o tipo sozinho a partir da declaração à esquerda.
- **Ideia central:** o erro que antes aparecia em execução passa a aparecer na **compilação**.

|   |   |   |
|---|---|---|
||Com `Object`|Com Generics|
|Quando o erro aparece|Em execução, com o programa rodando|Na compilação, antes de rodar|
|O que acontece|`ClassCastException`|O compilador recusa o código|
|Quem descobre|Possivelmente o usuário|O programador, ao escrever|

Generics não impede que você cometa o erro: ele **antecipa o aviso**.

## 4. Vantagens

1. **Segurança de tipos** verificada na compilação (a principal).
2. **Sem casts**, e portanto sem `ClassCastException` escondido.
3. **Reuso:** uma classe serve para todos os tipos.
4. **Código que se explica:** `List<Conta>` diz exatamente o que há dentro.

## 5. Convenção de nomes

|   |   |   |
|---|---|---|
|Letra|Significa|Onde aparece|
|`T`|Type (tipo)|classes e métodos em geral|
|`E`|Element|coleções (`List<E>`)|
|`K`, `V`|Key, Value|mapas (`Map<K, V>`)|
|`N`|Number|tipos numéricos|

Qualquer identificador funcionaria, mas a convenção é uma letra maiúscula.

## 6. Mais de um parâmetro de tipo

```java
public class Par<A, B> {
    private A primeiro;
    private B segundo;

    public Par(A primeiro, B segundo) { this.primeiro = primeiro; this.segundo = segundo; }

    public Par<B, A> inverter() {
        return new Par<>(segundo, primeiro);
    }
}

Par<String, Integer> p = new Par<>("idade", 21);
Par<Integer, String> invertido = p.inverter();
```

O tipo de retorno de `inverter()` é `Par<B, A>`: ao trocar os valores, **os tipos também trocam de lugar**. O `Map<K, V>` funciona com a mesma ideia.

## 7. Métodos genéricos

O método declara o próprio parâmetro de tipo com `<T>` **antes do tipo de retorno**:

```java
public static <T> T ultimo(T[] itens) {
    return itens[itens.length - 1];
}
```

- O Java **infere** o tipo a partir do argumento, então não é preciso dizê-lo na chamada.
- Um método genérico pode existir dentro de uma classe que não é genérica. Uma classe utilitária como `Utilitarios` não precisa de `<T>` na declaração.
- **Métodos estáticos não enxergam o `T` da classe**, porque o `T` pertence a cada objeto e o método estático pertence à classe. Por isso precisam declarar o **próprio** `<T>`:

```java
public class Resultado<T> {
    public static <T> Resultado<T> sucesso(T valor) { ... }
    public static <T> Resultado<T> erro(String mensagem) { ... }
}
```

## 8. Restringindo o tipo: `extends`

```java
public static <T extends Comparable<T>> T maior(T[] itens) {
    if (itens.length == 0) {
        return null;
    }
    T maiorValor = itens[0];
    for (T item : itens) {
        if (item.compareTo(maiorValor) > 0) {
            maiorValor = item;
        }
    }
    return maiorValor;
}
```

- O `T` **não compara nada**: ele só representa um tipo. Quem compara é o método `compareTo`, que vem da interface `Comparable`.
- `T extends Comparable<T>` significa: `T` só pode ser um tipo que **sabe se comparar**. É um **contrato**.
- **Sem a restrição**, o compilador não aceita o `compareTo`, porque um `T` qualquer pode não ter esse método:

```
error: cannot find symbol
  symbol:   method compareTo(T)
  location: variable item of type T
```

- **Com a restrição**, passar um tipo que não implementa `Comparable` (como uma classe `Livro` sem `compareTo`) é recusado na compilação.
- `Integer` e `String` funcionam porque já implementam `Comparable`.
- Dentro do `<>`, o `extends` vale tanto para classes quanto para interfaces (não existe `implements` ali).

## 9. Só tipos de referência: wrappers

```java
Caixa<int> c = new Caixa<>();
// error: unexpected type — required: reference, found: int
```

Generics não aceitam tipos primitivos. Cada um tem um _wrapper_ (classe equivalente):

|   |   |
|---|---|
|Primitivo|Wrapper|
|`int`|`Integer`|
|`double`|`Double`|
|`boolean`|`Boolean`|
|`char`|`Character`|
|`long`|`Long`|

O Java converte automaticamente nos dois sentidos (**autoboxing** e **unboxing**), por isso `caixaInt.guardar(10)` e `caixaInt.pegar() + 5` funcionam. Cuidados:

- **`==` entre wrappers compara referências**, não valores. Com valores pequenos (como 127) costuma dar `true`, mas com 1000 dá `false`. Use sempre `.equals`:

```java
Integer a = 1000, b = 1000;
a == b         // false
a.equals(b)    // true
```

- Fazer unboxing de um wrapper `null` gera `NullPointerException`.

## 10. Apagamento de tipos (_type erasure_)

Os generics existem **só em tempo de compilação**. Depois que o compilador confere tudo, ele apaga os `<T>`. Em execução, `Caixa<String>` e `Caixa<Integer>` são **a mesma classe**:

```java
Caixa<String> cs = new Caixa<>();
Caixa<Integer> ci = new Caixa<>();
cs.getClass() == ci.getClass()    // true
```

Consequências: em execução o Java não sabe quem é o `T`, então **não é possível**:

```java
return new T();
// error: unexpected type — required: class, found: type parameter T
```

O mesmo vale para `new T[10]` e para `instanceof Caixa<String>`.

## 11. Tipo cru (_raw type_)

Usar a classe genérica **sem** o `<>` desliga a checagem de tipos e gera aviso do compilador:

```java
Par<String, Integer> p = new Par("a", 1);     // tipo cru: evite
Par<String, Integer> p = new Par<>("a", 1);   // correto
```

## 12. Curingas `?` (só para reconhecer)

Aparecem nas assinaturas da API de Collections, como `List<?>` ou `List<? extends Number>`. Lê-se: “uma lista de algum tipo que eu não sei qual (ou que é um `Number`)”. Por enquanto basta não estranhar quando aparecer.

## 13. Checklist de erros

**Específicos de Generics**

1. `Caixa<int>`: usar o wrapper (`Integer`).
2. Esquecer o `<>` e criar um tipo cru.
3. Comparar wrappers com `==`: usar `.equals`.
4. Usar `compareTo` sem `extends Comparable<T>`.
5. Tentar `new T()` ou `new T[n]`.
6. Método estático usando o `T` da classe: declarar o `<T>` próprio.

**Que apareceram na atividade**

7. **Método que calcula e imprime em vez de devolver** (`void`): quem calcula devolve, e quem chamou decide o que fazer com o resultado.
8. **Sobrescrever um valor sem guardá-lo antes** (o `trocar` que duplicava um item): usar uma variável temporária. É a mesma regra das setas dos nós.
9. **Comparar com o índice em vez do item** (`alvo.equals(i)`): a posição não é o valor.
10. **Não tratar o array vazio** (`itens[0]` estoura): verificar `itens.length == 0` antes.
11. **Atributo que cria um objeto da própria classe** (`Par p = new Par(...)` dentro de `Par`): cada criação dispara outra, e o resultado é `StackOverflowError`.

## 14. Onde isso aparece na jornada

- `List<Conta>`, `Map<Integer, Conta>`, `Optional<T>`: tudo generics.
- `Comparable<T>` e a ordenação, no módulo de Collections.
- No Spring, interfaces como `JpaRepository<Conta, Long>` usam generics o tempo todo.

## 15. Perguntas de revisão

**O que é o `T` em `Caixa<T>`?** Um parâmetro de tipo: um espaço reservado que será substituído pelo tipo escolhido por quem usa a classe.

**Qual a diferença entre o erro do `Object` e o do Generics?** O do `Object` (`ClassCastException`) aparece em execução. O do Generics aparece na compilação, antes de rodar.

**Por que `Caixa<int>` não compila?** Generics só aceitam tipos de referência. Usa-se o wrapper `Integer`.

**Por que o `maior` precisa de `T extends Comparable<T>`?** Para garantir que o `T` tem o método `compareTo`. Sem isso, o compilador não aceita a chamada.

**Por que um método estático precisa do próprio `<T>`?** Porque o `T` da classe pertence a cada objeto, e o método estático pertence à classe.

**O que é o apagamento de tipos e qual sua consequência?** Os generics são apagados depois da compilação. Por isso não se pode fazer `new T()` nem `new T[n]`.
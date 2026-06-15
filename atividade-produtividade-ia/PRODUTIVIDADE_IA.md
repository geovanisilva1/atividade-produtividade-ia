# PRODUTIVIDADE_IA

## 1. Código legado analisado

O código legado recebido usa Java 7, com `for-each`, lista auxiliar e `Comparator` anônimo para filtrar motoristas com CNH ativa e ordenar pelo tempo de casa.

```java
List<Motorista> motoristas = getMotoristasDaEmpresa();

List<Motorista> habilitados = new ArrayList<>();

// Filtrando motoristas com CNH ativa
for (Motorista m : motoristas) {
    if (m.isCnhAtiva()) {
        habilitados.add(m);
    }
}

// Ordenando por tempo de casa (anos) usando Comparator anônimo
Collections.sort(habilitados, new Comparator<Motorista>() {
    @Override
    public int compare(Motorista m1, Motorista m2) {
        return Integer.compare(m1.getAnosEmpresa(), m2.getAnosEmpresa());
    }
});
```

## 2. Código modernizado em Java 21

```java
import java.util.Comparator;
import java.util.List;

public class GestaoFrotas {

    public static void main(String[] args) {
        List<Motorista> motoristas = getMotoristasDaEmpresa();

        List<Motorista> habilitados = motoristas.stream()
                .filter(Motorista::isCnhAtiva)
                .sorted(Comparator.comparingInt(Motorista::getAnosEmpresa))
                .toList();

        habilitados.forEach(System.out::println);
    }

    private static List<Motorista> getMotoristasDaEmpresa() {
        return List.of(
                new Motorista("Carlos", true, 5),
                new Motorista("Ana", true, 2),
                new Motorista("Bruno", false, 8),
                new Motorista("Mariana", true, 10)
        );
    }

    public record Motorista(String nome, boolean cnhAtiva, int anosEmpresa) {
        public boolean isCnhAtiva() {
            return cnhAtiva;
        }

        public int getAnosEmpresa() {
            return anosEmpresa;
        }
    }
}
```

## 3. Explicação das mudanças realizadas

A estrutura antiga foi substituída por uma Stream, que permite processar a lista de motoristas de forma mais declarativa. Em vez de criar uma lista vazia, percorrer todos os itens e adicionar manualmente os motoristas habilitados, o código agora expressa diretamente a regra de negócio com `.filter(Motorista::isCnhAtiva)`.

A ordenação também foi modernizada. O `Comparator` anônimo foi substituído por `Comparator.comparingInt(Motorista::getAnosEmpresa)`, que é mais curto, legível e reduz a chance de erro em comparações manuais.

Os Method References `Motorista::isCnhAtiva` e `Motorista::getAnosEmpresa` tornam o código menos verboso e mais fácil de entender. Eles indicam diretamente quais métodos da classe `Motorista` serão usados no filtro e na ordenação.

## 4. Por que a nova versão é mais segura e fácil de manter

A nova versão é mais fácil de manter porque reduz a quantidade de código repetitivo e deixa mais clara a intenção do processamento: filtrar motoristas com CNH ativa e ordenar pelo tempo de casa.

Também é mais segura no sentido de previsibilidade, pois evita alterações manuais em uma lista auxiliar durante o processamento. Além disso, o uso de `.toList()` no Java moderno retorna uma lista não modificável, reduzindo o risco de alterações acidentais no resultado final.

## 5. Relato do aprendizado

O principal insight foi entender que a Stream API aumenta o nível de abstração do código. Antes, o foco estava no passo a passo manual: criar lista, percorrer itens, testar condição e adicionar elementos. Com Java moderno, o código passa a expressar diretamente a regra de negócio, tornando a leitura, a manutenção e a evolução do sistema mais simples.

## 6. Prompt de desafio utilizado

```text
Agora, explique-me: se eu quisesse que esse filtro também removesse motoristas que não possuem um Optional de seguro ativo, como eu alteraria essa Stream? Não me dê o código, explique-me a lógica.
```

## 7. Explicação lógica sobre o Optional de seguro ativo

A lógica seria adicionar uma nova etapa de filtro dentro da Stream. Primeiro, o fluxo continuaria removendo os motoristas que não possuem CNH ativa. Depois, outro filtro analisaria se o motorista possui um seguro dentro de um `Optional`.

Se o `Optional` estivesse vazio, o motorista seria removido do resultado. Caso o seguro existisse, a regra verificaria se esse seguro está ativo. Dessa forma, a lista final teria apenas motoristas com CNH ativa e com seguro ativo.

Esse uso de `Optional` é importante porque evita acessar diretamente um objeto que pode não existir. Assim, o código fica mais seguro contra erros como `NullPointerException` e deixa explícito que a ausência de seguro é uma possibilidade prevista pela regra.

## 8. Workflow seguido: tente → trave → IA → entenda → reescreva

Primeiro, analisei o código legado para entender a regra de negócio: filtrar motoristas habilitados e ordenar por anos de empresa. Depois, usei a IA como apoio para traduzir o código de Java 7 para Java 21. Em seguida, revisei a resposta, entendi a função da Stream API e dos Method References, e reescrevi o código de forma mais moderna e compilável.

## 9. Captura de tela

A captura de tela deve ser adicionada no repositório junto com este arquivo. A imagem precisa mostrar o VS Code com o código modernizado e sem erros de compilação.

Sugestão de nome para o arquivo da imagem:

```text
prints/vscode-codigo-modernizado.png
```

Sugestão de referência no repositório:

```markdown
![Código modernizado no VS Code](prints/vscode-codigo-modernizado.png)
```

## 10. Checklist de validação

- [x] O código usa Stream API com `.stream()`, `.filter()`, `.sorted()` e `.toList()`.
- [x] O código usa Method References com `Motorista::isCnhAtiva` e `Motorista::getAnosEmpresa`.
- [x] O `for-each` legado foi removido.
- [x] O `Comparator` anônimo foi substituído por `Comparator.comparingInt`.
- [x] A explicação demonstra entendimento sobre abstração.
- [x] O prompt de desafio foi documentado.
- [x] A lógica com `Optional` foi explicada sem entregar código, conforme solicitado.
- [x] O workflow tente → trave → IA → entenda → reescreva foi descrito.
- [ ] A captura de tela do VS Code precisa ser feita manualmente e adicionada ao repositório.

# Padrao-TemplateMethod-ProcessadorDeTextos

Exemplo em Java do padrao Template Method para unificar processadores que
convertem um texto para maiusculas ou minusculas.

## Estrutura

- `src/main/java/ProcessadorTexto.java`: classe abstrata que define o algoritmo
  de conversao em etapas fixas: extrair caracteres, converter cada caractere e
  montar o texto.
- `src/main/java/TudoMaiuscula.java`: especializa a etapa de conversao para
  maiusculas.
- `src/main/java/TudoMinuscula.java`: especializa a etapa de conversao para
  minusculas.
- `src/main/java/Main.java`: demonstra as duas conversoes.

O metodo `converterTexto` e o Template Method: ele controla a ordem das etapas
comuns e nao pode ser sobrescrito. Cada processador concreto implementa apenas
a conversao individual, evitando duplicar a extracao e a montagem do texto.

## Como executar

Execute os comandos na raiz do repositorio, com o JDK instalado e `javac` e
`java` disponiveis no `PATH`:

```sh
javac -d out src/main/java/*.java
java -cp out Main
```

Saida esperada:

```text
Texto original: Template Method: Texto de Exemplo!
Em maiusculas: TEMPLATE METHOD: TEXTO DE EXEMPLO!
Em minusculas: template method: texto de exemplo!
```

## Roteiro reutilizavel para exercicios semelhantes

Ao documentar outra solucao baseada em um padrao de projeto, adapte este roteiro:

1. **Problema e objetivo:** explique o que se repete ou precisa ser centralizado
   e qual comportamento o enunciado exige.
2. **Padrao escolhido:** justifique por que o padrao resolve o problema sem
   adicionar complexidade desnecessaria.
3. **Responsabilidades:** descreva cada classe, o ciclo de vida dos dados e
   como os clientes acessam o resultado.
4. **Execucao e resultado:** informe dependencias, comandos de execucao e o que
   deve ser observado.
5. **Avaliacao da resposta inicial:** indique de forma especifica o que ficou
   incompleto, excessivo ou diferente do enunciado.
6. **Melhoria aplicada:** relacione cada ajuste ao requisito atendido,
   destacando simplicidade e possibilidade de acesso ou extensao.

### Modelo curto de reflexao

> **O que a IA fez e por que nao serviu totalmente:** [limitacao, excesso,
> omissao ou ajuste necessario em relacao ao enunciado].
>
> **Por que meu ajuste melhorou:** [como a alteracao atende melhor ao padrao
> pedido, aos requisitos e a simplicidade].

## Prompts para pedir orientacao sem receber a solucao

Para aprender e desenvolver a resposta por conta propria, formule o pedido como
uma solicitacao de tutoria. Os exemplos abaixo pedem orientacao, nao codigo nem
uma resposta pronta. A IA deve esperar a tentativa antes de avancar.

### Prompt inicial

> Quero resolver este exercicio por conta propria. Nao escreva codigo, nao
> forneca a solucao pronta e nao altere meus arquivos. Ajude-me a entender o
> enunciado: quais sao os requisitos, quais conceitos devo estudar e que
> decisoes preciso tomar? Faca perguntas orientadoras e de apenas uma proxima
> pista por vez. Espere minha tentativa antes de avancar.

### Prompt para avancar uma etapa

> Considerando o que ja tentei e o requisito [descreva o requisito], indique
> somente o proximo passo que devo investigar. Nao implemente nem escreva a
> resposta por mim. Explique como posso verificar se minha propria tentativa
> esta correta e espere meu retorno.

### Prompt para revisar uma tentativa

> Compare minha tentativa com os requisitos do enunciado. Nao reescreva o codigo
> nem apresente uma solucao completa. Aponte primeiro o requisito que ainda nao
> atendi, explique o problema com uma pista e sugira um teste ou pergunta que
> me ajude a corrigi-lo.

Remova ou adapte esses limites somente se quiser que a IA passe de tutora a
implementadora.

## Historico de commits como documentacao

O historico deve contar, em ordem, como a solucao evoluiu. Antes de finalizar,
pergunte: **"Quem le o historico de commits consegue entender as etapas e as
decisoes da solucao?"** Se a resposta for nao, esclareca as mensagens e a
sequencia.

- Faca um commit em portugues para cada etapa de implementacao sugerida e
  realizada; nao registre etapas ainda nao implementadas.
- Mantenha cada commit curto e agrupe apenas ajustes correlatos da mesma etapa.
- Use a mensagem para resumir o conjunto de alteracoes e revelar a progressao
  da solucao, sem colocar todo o detalhamento no titulo.
- Use comentarios de linha no GitHub para explicar decisoes pontuais e
  comentarios no codigo apenas quando ajudarem a entender uma escolha nao obvia.
- Revise a sequencia completa como uma narrativa: cada passo deve fazer sentido
  em relacao ao anterior e ao problema.

Exemplo de sequencia para este exercicio:

```text
Define fluxo comum do processador de texto
Implementa conversoes para maiusculas e minusculas
Demonstra o processamento dos textos
Documenta o padrao e o roteiro reutilizavel
```

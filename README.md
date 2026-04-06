# PCMania — Sistema de Compras

## Identificação

| **Nome**          | Júlia Ribeiro Garcia              |
| **Matrícula**     | 257                               |
| **Disciplina**    | Programação Orientada a Objetos   |

---

## Sobre o Projeto

Sistema de compras da loja **PC Mania**, desenvolvido em Java com Programação Orientada a Objetos (POO). O programa permite que um cliente navegue pelas promoções disponíveis, adicione computadores ao carrinho e finalize a compra com um resumo detalhado.

---

## Estrutura de Pacotes

```
src/
├── modelo/                    
│   ├── HardwareBasico.java
│   ├── SistemaOperacional.java
│   ├── MemoriaUSB.java 
│   ├── Computador.java 
│   └── Cliente.java
├── util/
│   └── ProcessarPedido.java 
└── loja/ 
    └── Main.java 
```

---

## Conceitos de POO Aplicados

### Encapsulamento
Todos os atributos das classes são declarados como `private`, protegendo os dados de acesso externo indevido. O acesso é feito de forma controlada por meio de **getters**, criados apenas quando necessário.

### Composição

A classe `Computador` é composta por objetos de outras classes:
-`SistemaOperacional` (obrigatório — passado no construtor)
-`MemoriaUSB` (opcional — adicionado com `addMemoriaUSB()`)
-`HardwareBasico` (adicionados com `addHardware()`)

### Pacotes
As classes foram organizadas em três pacotes com responsabilidades distintas: `modelo` para as entidades, `util` para lógica auxiliar e `loja` para o ponto de entrada.

###  Método Estático (utilitário)
A classe `ProcessarPedido` possui o método `enviarPedido()` declarado como `static`. Isso significa que ele pertence à **classe**, não a um objeto — e pode ser chamado diretamente sem criar uma instância:
```java
ProcessarPedido.enviarPedido(computadores, qtd); // sem "new"!
```

### Arrays sem ArrayList
Por exigência do enunciado, o armazenamento de múltiplos objetos (hardwares do PC e computadores do cliente) foi feito com **arrays de tamanho fixo**, usando um contador inteiro (`qtdHardwares`, `qtdComputadores`) para controlar as posições preenchidas.

---

## Como executar

1. Clone o repositório
2. Abra o projeto em sua IDE (IntelliJ, Eclipse, VS Code...)
3. Localize o arquivo `PCMania/src/loja/Main.java`
4. Altere o valor da variável `MATRICULA` para o seu número, não está em uma váriavel separa e sim já somada nos valores
5. Execute o `Main.java`

---

## Uso de IA e Colaboração

### Inteligência Artificial
- **Modelo utilizado:** Claude Sonnet 4.6 (claude.ai)
- **Uso:** Geração da estrutura do diagrama de classe, e implementqação de trechos do código
- **Resultado:** Perfeito — o código atendeu todos os requisitos, usando indicações de usar essa IA facilitou muito a parte complicada que é de separa onde vai cada coisa, e na parte de ajudar a como criar funções e onde ela deve ficar, quando a gente programa POO

### Colaboração
Agradeço ao **Samuel** pelas dicas que ajudaram a deixar o código mais limpo e organizado, entre elas:

- Uso do `import modelo.*` no `Main.java` para importar todas as classes do pacote de uma vez, evitando múltiplas linhas de import
- Outras sugestões pontuais de clareza e organização do código
- E o uso de uma IA que além de me ajudar me ensinou

---

## Promoções Disponíveis que Eu já deixei no Código fixo

| Código | Marca   | Processador     | RAM  | HD     | Acessório USB    | Preço       |
|--------|---------|-----------------|------|--------|------------------|-------------|
| 1      | Apple   | Core i3 2200MHz | 8Gb  | 500Gb  | Pen-drive 16Gb   | R$ 257,00   |
| 2      | Samsung | Core i5 3370MHz | 16Gb | 1Tb    | Pen-drive 32Gb   | R$ 1.491,00 |
| 3      | Dell    | Core i7 4500MHz | 32Gb | 2Tb    | HD Externo 1Tb   | R$ 5.935,00 |

# Java Blockchain

[English](README.md) | **Português**

Uma blockchain pequena em Java puro, que roda no terminal e não tem dependências. É um projeto de estudo, feito a partir do guia [Creating Your First Blockchain with Java](https://medium.com/programmers-blockchain/create-simple-blockchain-java-tutorial-from-scratch-6eeed3cb03fa).

## Como funciona

Cada bloco guarda o hash do bloco anterior, e é isso que liga um no outro. O hash é como uma impressão digital: qualquer mudança no bloco gera um hash totalmente diferente. Aí o hash guardado deixa de bater com o conteúdo, e a corrente não é mais válida.

![Três blocos ligados e, abaixo, a mesma corrente depois que o segundo bloco foi alterado, quando ela deixa de ser válida](docs/blockchain.drawio.png)

Para que refazer a corrente inteira saia caro, cada bloco também é minerado: o programa vai testando números até o hash começar com cinco zeros.

## Como rodar

É preciso ter o JDK 25 ou mais recente. Na pasta do projeto:

```bash
java src/main/java/com/willclbsn/blockchain/Main.java
```

## Estrutura do projeto

```
src/main/java/com/willclbsn/blockchain
├── Sha256.java        transforma um texto no hash dele
├── Block.java         um bloco, com o hash e a mineração dele
├── Blockchain.java    liga os blocos e confere a corrente
└── Main.java          roda o exemplo
```

## Licença

[MIT](LICENSE)

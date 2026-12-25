# Java Blockchain

**English** | [Português](README.pt-BR.md)

A small blockchain in plain Java that runs in the terminal and has no dependencies. It is a study project, made by following the guide [Creating Your First Blockchain with Java](https://medium.com/programmers-blockchain/create-simple-blockchain-java-tutorial-from-scratch-6eeed3cb03fa).

## How it works

Each block stores the hash of the block before it, and that is what links them. A hash works like a fingerprint: change anything in the block and you get a completely different one. The hash stored in the block then stops matching its content, and the chain is no longer valid.

![Three linked blocks and, below them, the same chain after the second block is changed, when it is no longer valid](docs/blockchain.drawio.png)

To make redoing the whole chain expensive, each block is also mined: the program keeps trying numbers until the hash starts with five zeros.

## How to run

You need JDK 25 or newer. In the project folder:

```bash
java src/main/java/com/willclbsn/blockchain/Main.java
```

## Project structure

```
src/main/java/com/willclbsn/blockchain
├── Sha256.java        turns a text into its hash
├── Block.java         one block, with its hash and its mining
├── Blockchain.java    links the blocks and checks the chain
└── Main.java          runs the example
```

## License

[MIT](LICENSE)

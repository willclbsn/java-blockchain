package com.willclbsn.blockchain;

public class Main {

    public static void main(String[] args) {
        Blockchain blockchain = new Blockchain();
        blockchain.add("Genesis block");
        blockchain.add("Second block");
        blockchain.add("Third block");

        for (Block block : blockchain.getBlocks()) {
            System.out.println(block.getData());
            System.out.println("  previous: " + block.getPreviousHash());
            System.out.println("  hash:     " + block.getHash());
        }
    }
}
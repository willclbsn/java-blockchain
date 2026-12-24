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

        System.out.println("Valid: " + blockchain.isValid());

        blockchain.getBlocks().get(1).setData("Fake data");
        System.out.println("Valid after tampering: " + blockchain.isValid());
    }
}
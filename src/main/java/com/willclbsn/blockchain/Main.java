package com.willclbsn.blockchain;

public class Main {

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        Blockchain blockchain = new Blockchain();
        blockchain.add("Genesis block");
        blockchain.add("Second block");
        blockchain.add("Third block");

        long elapsed = System.currentTimeMillis() - start;
        System.out.println("Mined in " + elapsed + " ms");

        for (Block block : blockchain.getBlocks()) {
            System.out.println(block.getData());
            System.out.println("  previous: " + block.getPreviousHash());
            System.out.println("  nonce:    " + block.getNonce());
            System.out.println("  hash:     " + block.getHash());
        }

        System.out.println("Valid: " + blockchain.isValid());

        blockchain.getBlocks().get(1).setData("Fake data");
        System.out.println("Valid after tampering: " + blockchain.isValid());
    }
}
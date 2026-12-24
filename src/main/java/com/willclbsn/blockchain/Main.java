package com.willclbsn.blockchain;

public class Main {

    public static void main(String[] args) {
        Block genesis = new Block("Genesis block", "0");
        Block second = new Block("Second block", genesis.getHash());

        System.out.println("Genesis hash:         " + genesis.getHash());
        System.out.println("Second hash:          " + second.getHash());
        System.out.println("Second previous hash: " + second.getPreviousHash());
    }
}
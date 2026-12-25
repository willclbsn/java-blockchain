package com.willclbsn.blockchain;

import java.time.Instant;

public class Block {

    private String data;
    private String previousHash;
    private Instant createdAt;
    private int nonce;
    private String hash;

    public Block(String data, String previousHash) {
        this.data = data;
        this.previousHash = previousHash;
        this.createdAt = Instant.now();
        this.hash = calculateHash();
    }

    public String calculateHash() {
        return Sha256.hash(data + previousHash + createdAt + nonce);
    }

    public void mine(int difficulty) {
        while (!isMined(difficulty)) {
            nonce++;
            hash = calculateHash();
        }
    }

    public boolean isMined(int difficulty) {
        return hash.startsWith("0".repeat(difficulty));
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public int getNonce() {
        return nonce;
    }

    public String getHash() {
        return hash;
    }
}
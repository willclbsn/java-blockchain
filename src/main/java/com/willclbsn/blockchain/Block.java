package com.willclbsn.blockchain;

import java.time.Instant;

public class Block {

    private String data;
    private String previousHash;
    private Instant createdAt;
    private String hash;

    public Block(String data, String previousHash) {
        this.data = data;
        this.previousHash = previousHash;
        this.createdAt = Instant.now();
        this.hash = calculateHash();
    }

    public String calculateHash() {
        return Sha256.hash(data + previousHash + createdAt);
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

    public String getHash() {
        return hash;
    }
}
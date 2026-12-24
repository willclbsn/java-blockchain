package com.willclbsn.blockchain;

import java.util.ArrayList;
import java.util.List;

public class Blockchain {

    private List<Block> blocks = new ArrayList<>();

    public void add(String data) {
        String previousHash = blocks.isEmpty() ? "0" : blocks.getLast().getHash();
        blocks.add(new Block(data, previousHash));
    }

    public List<Block> getBlocks() {
        return blocks;
    }
}
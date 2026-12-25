package com.willclbsn.blockchain;

import java.util.ArrayList;
import java.util.List;

public class Blockchain {

    private static final int DIFFICULTY = 5;

    private List<Block> blocks = new ArrayList<>();

    public void add(String data) {
        String previousHash = blocks.isEmpty() ? "0" : blocks.getLast().getHash();
        Block block = new Block(data, previousHash);
        block.mine(DIFFICULTY);
        blocks.add(block);
    }

    public boolean isValid() {
        String previousHash = "0";

        for (Block block : blocks) {
            if (!block.getHash().equals(block.calculateHash())) {
                return false;
            }
            if (!block.getPreviousHash().equals(previousHash)) {
                return false;
            }
            if (!block.isMined(DIFFICULTY)) {
                return false;
            }
            previousHash = block.getHash();
        }
        return true;
    }

    public List<Block> getBlocks() {
        return blocks;
    }
}
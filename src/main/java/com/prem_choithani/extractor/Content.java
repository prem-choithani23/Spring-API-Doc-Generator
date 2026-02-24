package com.prem_choithani.extractor;

import java.util.*;

public class Content {
    public Content() {
    }

    public Content(String className, List<Block> blocks) {
        this.className = className;
        this.blocks = blocks;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public List<Block> getBlocks() {
        return blocks;
    }

    public void setBlocks(List<Block> blocks) {
        this.blocks = blocks;
    }

    String className;
    List<Block> blocks;
}

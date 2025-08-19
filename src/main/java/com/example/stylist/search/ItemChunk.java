package com.example.stylist.search;

public class ItemChunk {
    public Long id;
    public String text;

    public ItemChunk(Long id, String text) {
        this.id = id; this.text = text;
    }

    public Long getId() {
        return id;
    }

    public String getText() {
        return text;
    }
}
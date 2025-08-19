package com.example.stylist.search;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClosetSearch {
    private final EmbeddingModel embeddingModel;
    private final EmbeddingStore<TextSegment> store;

    public ClosetSearch(EmbeddingModel embeddingModel, EmbeddingStore<TextSegment> store) {
        this.embeddingModel = embeddingModel;
        this.store = store;
    }

    public List<EmbeddingMatch<TextSegment>> topK(String query, int k) {
        Embedding q = embeddingModel.embed(query).content();
        return store.findRelevant(q, k);
    }
}
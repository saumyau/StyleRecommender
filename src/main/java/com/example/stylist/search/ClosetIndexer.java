package com.example.stylist.search;

import com.example.stylist.domain.Garment;
import com.example.stylist.repo.GarmentRepo;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClosetIndexer {
    private final GarmentRepo repo;
    private final EmbeddingModel embeddingModel;
    private final EmbeddingStore store;

    public ClosetIndexer(GarmentRepo repo, EmbeddingModel embeddingModel, EmbeddingStore<TextSegment> store) {
        this.repo = repo;
        this.embeddingModel = embeddingModel;
        this.store = store;
    }

    private String garmentToText(Garment g) {
        return String.format("%s | category:%s | color:%s | material:%s | pattern:%s | formality:%s | season:%s | notes:%s",
                g.getName(), g.getCategory(), g.getColor(), g.getMaterial(), g.getPattern(), g.getFormality(), g.getSeason(), g.getNotes());
    }

    @PostConstruct
    public void buildIndex() {
        var garments = repo.findAll();
        var docs = garments.stream()
                .map(g -> Document.from(garmentToText(g)))
                .toList();

        var splitter = DocumentSplitters.recursive(300, 50);
        var ingestor = EmbeddingStoreIngestor.builder()
                .embeddingModel(embeddingModel)
                .embeddingStore(store)
                .documentSplitter(splitter)
                .build();
        docs.forEach(ingestor::ingest);
    }
}
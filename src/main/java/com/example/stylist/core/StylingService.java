package com.example.stylist.core;

import com.example.stylist.api.*;
import com.example.stylist.api.DTOs.Outfit;
import com.example.stylist.api.DTOs.SuggestRequest;
import com.example.stylist.api.DTOs.SuggestResponse;
import com.example.stylist.domain.Garment;
import com.example.stylist.repo.GarmentRepo;
import com.example.stylist.search.ClosetSearch;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;

@Service
public class StylingService {
    private final ChatLanguageModel chat;
    private final ClosetSearch search;
    private final GarmentRepo repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public StylingService(ChatLanguageModel chat, ClosetSearch search, GarmentRepo repo) {
        this.chat = chat;
        this.search = search;
        this.repo = repo;
    }

    public SuggestResponse suggest(SuggestRequest req) {
        // 1) Build a semantic query from request
        String query = String.format("Occasion:%s Weather:%s Prefs:%s",
                req.occasion(), req.weather(), String.join(", ", Optional.ofNullable(req.preferences()).orElse(List.of())));

        System.out.println(query+"~~~~~~~");
        // 2) Retrieve relevant closet items
        var matches = search.topK(query, 5);
        List<String> closetSnippets = matches.stream()
                .map(match -> match.embedded().text())  // embedded() returns your ItemChunk
                .toList();

        System.out.println(closetSnippets+"@@@@@@@@@@");
        // 3) Prepare system and user prompt for LLM
        String system = "You are a world-class personal stylist. You create chic, practical outfits from a given closet. " +
                "Rules: Consider weather, occasion, and preferences. Optimize for re-wearability. Keep shopping list minimal.";

        int n = Optional.ofNullable(req.maxOutfits()).orElse(3);

        String user = "Closet items (snippets):\n" + String.join("\n", closetSnippets) + "\n\n" +
                "Task: Propose up to " + n + " outfits. Use only closet items. If a key item is missing, include at most 2 shopping suggestions within budget cues found in preferences.\n" +
                "Return STRICT JSON matching this schema, no prose, no markdown: \n" +
                "{\n  \"outfits\": [ { \"title\": string, \"garmentNames\": string[], \"stylingNotes\": string } ],\n  \"shoppingList\": [ { \"item\": string, \"reason\": string, \"targetPrice\": string } ]\n}\n" +
                "Context: Occasion=" + req.occasion() + ", Weather=" + req.weather() + ", Preferences=" + req.preferences();

        String raw = chat.generate(system + "\n\n" + user);

        System.out.println(raw+"!!!!!!!!");
        try {
            System.out.println(mapper.readValue(raw, SuggestResponse.class).toString());
            return mapper.readValue(raw, SuggestResponse.class);
        } catch (Exception e) {
            Outfit o = new Outfit("Outfit Ideas (unparsed)", List.of(), raw);
            return new SuggestResponse(List.of(o), List.of());
        }
    }
}
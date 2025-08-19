package com.example.stylist.api.DTOs;

public record ShoppingSuggestion(
        String item,
        String reason,
        String targetPrice // e.g., "$60"
) {}
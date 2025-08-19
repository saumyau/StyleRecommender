package com.example.stylist.api.DTOs;

import java.util.List;

public record SuggestResponse(
        List<Outfit> outfits,
        List<ShoppingSuggestion> shoppingList
) {}

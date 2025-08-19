package com.example.stylist.api.DTOs;

import java.util.List;

public record SuggestRequest(
        String occasion,
        String weather,
        List<String> preferences,   // e.g., ["jewel tones", "no bodycon", "budget $120"]
        Integer maxOutfits          // optional
) {}

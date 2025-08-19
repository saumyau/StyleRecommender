package com.example.stylist.api.DTOs;

import java.util.List;

public record Outfit(
        String title,
        List<String> garmentNames,  // names from closet
        String stylingNotes
) {}
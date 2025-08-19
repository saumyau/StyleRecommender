package com.example.stylist.api;

import com.example.stylist.api.DTOs.SuggestRequest;
import com.example.stylist.api.DTOs.SuggestResponse;
import com.example.stylist.core.StylingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/style")
public class StylingController {

    private final StylingService styling;

    public StylingController(StylingService styling) {
        this.styling = styling;
    }

    @PostMapping("/suggest")
    public SuggestResponse suggest(@RequestBody SuggestRequest request) {
        System.out.println(request+"*");
        return styling.suggest(request);
    }
}

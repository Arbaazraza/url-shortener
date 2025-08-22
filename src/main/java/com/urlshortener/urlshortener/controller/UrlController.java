package com.urlshortener.urlshortener.controller;

import com.urlshortener.urlshortener.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class UrlController {

    private final UrlService urlService;

    // Add this constructor
    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody String originalUrl) {
        String shortCode = urlService.shortenUrl(originalUrl);
        String shortenedUrl = "http://localhost:8080/" + shortCode;
        return ResponseEntity.ok(shortenedUrl);
    }

    @GetMapping("/{shortCode}")
    public RedirectView redirectToOriginalUrl(@PathVariable String shortCode) {
        String originalUrl = urlService.getOriginalUrl(shortCode);
        return new RedirectView(originalUrl);
    }
}
package com.urlshortener.urlshortener.service;

import com.urlshortener.urlshortener.model.UrlMapping;
import com.urlshortener.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;

import java.util.UUID;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    // Add this constructor for dependency injection
    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public String shortenUrl(String originalUrl) {
        // Simple short code generation using a random UUID
        String shortCode = UUID.randomUUID().toString().substring(0, 6);

        UrlMapping urlMapping = new UrlMapping(shortCode, originalUrl);
        urlRepository.save(urlMapping);

        return shortCode;
    }
    @Cacheable(value = "urls", key = "#shortCode")
    public String getOriginalUrl(String shortCode) {
        UrlMapping urlMapping = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new IllegalArgumentException("Short code not found"));
        return urlMapping.getOriginalUrl();
    }
}
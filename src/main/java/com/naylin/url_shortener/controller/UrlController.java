package com.naylin.url_shortener.controller;

import com.naylin.url_shortener.dto.ShortenRequest;
import com.naylin.url_shortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {
    public final UrlService urlService;
    public UrlController(UrlService urlService){
        this.urlService = urlService;
    }
    @PostMapping("/api/shorten")
    public String shortenUrl(@RequestBody ShortenRequest request){
        return urlService.createShortUrl(request.getUrl());
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code){
        String originalUrl = urlService.getOriginalUrl(code);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(originalUrl)).build();
    }
}

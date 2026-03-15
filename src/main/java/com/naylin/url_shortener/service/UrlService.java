package com.naylin.url_shortener.service;

import com.naylin.url_shortener.model.Url;
import com.naylin.url_shortener.repository.UrlRepository;
import com.naylin.url_shortener.util.Base62Generator;
import org.springframework.stereotype.Service;

@Service
public class UrlService {
    private final UrlRepository urlRepository;
    public UrlService(UrlRepository urlRepository){
        this.urlRepository = urlRepository;
    }
    public String createShortUrl(String url){
        String code = Base62Generator.generate();
        Url newUrl = new Url( url, code );
        urlRepository.save(newUrl);
        return "http://localhost:8080/" + code;
    }
    public String getOriginalUrl(String shortCode){
        Url url = urlRepository.findByShortCode(shortCode).orElseThrow(() -> new RuntimeException("URL not found."));
        url.setClickCount(url.getClickCount()+1);
        urlRepository.save(url);
        return url.getOriginalUrl();

    }
}

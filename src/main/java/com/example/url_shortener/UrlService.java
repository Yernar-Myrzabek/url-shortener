package com.example.url_shortener;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UrlService {
    @Autowired
    private  UrlRepository urlRepository;

    public String shortenUrl(String originalUrl){
        String shortCode = UUID.randomUUID().toString().substring(0,6);
        Url url=new Url();
        url.setOriginalUrl(originalUrl.trim());
        url.setShortCode(shortCode);
        urlRepository.save(url);
        return shortCode;
    }
    public String getOriginalUrl(String shortCode){
        return urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Short code not found"))
                .getOriginalUrl();
    }
}

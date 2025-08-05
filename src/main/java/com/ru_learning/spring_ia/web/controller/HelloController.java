package com.ru_learning.spring_ia.web.controller;

import com.ru_learning.spring_ia.domain.service.PlayIAService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final String platform;
    private final PlayIAService playIAService;

    public HelloController(@Value("${spring.application.name}") String platform, PlayIAService playIAService) {
        this.platform = platform;
        this.playIAService = playIAService;
    }

    @GetMapping("/hello")
    public String hello() {
        return this.playIAService.generateGreeting(platform);
    }
}

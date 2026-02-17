package com.linkcleaner;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin // allow frontend to call it
@RequestMapping("/api")
public class LinkCleanerController {

    @PostMapping("/youtube")
    public String cleanYoutube(@RequestBody String url) {
        return LinkCleaner.youtube(url);
    }

    @PostMapping("/reddit")
    public String cleanReddit(@RequestBody String url) {
        return LinkCleaner.reddit(url);
    }
}

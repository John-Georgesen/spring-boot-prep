package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class AnagramController {
    @Autowired
    private AnagramService anagramService;
    
    @PostMapping("/anagrams")
    public List<List<String>> groupAnagrams(@RequestBody List<String> words) {
        return anagramService.group(words);
    }
}
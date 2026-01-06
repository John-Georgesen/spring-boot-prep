package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AnagramService {
    public List<List<String>> group(List<String> words) 
    {
        Map<String, List<String>> map = new HashMap<>();

        for (String word : words) 
            {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(word);
        }
        
        return new ArrayList<>(map.values());
    }
}
package com.example.demo.services;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ValidAnagramService {
    public boolean valid(String str_1, String str_2)
    {
        if(str_1.length() != str_2.length()) { return false; }

        // {letter, freq}
        Map<Character, Integer> str_1_map = new HashMap<>();
        Map<Character, Integer> str_2_map = new HashMap<>();

        // iterate through string chars and create map
        for(int i = 0; i < str_1.length(); i++)
        {
            char c1 = str_1.charAt(i);
            char c2 = str_2.charAt(i);

            str_1_map.put(c1, str_1_map.getOrDefault(c1, 0) + 1);
            str_2_map.put(c2, str_2_map.getOrDefault(c2, 0) + 1);
        }

        return str_1_map.equals(str_2_map);
    }
}
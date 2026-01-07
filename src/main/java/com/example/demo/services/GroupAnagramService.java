package com.example.demo.services;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class GroupAnagramService 
{
    public List<List<String>> group(List<String> strs)
    {
        // data type {sorted_string, list of anagrams}
        Map<String, ArrayList<String>> anagram_map = new HashMap<>();

        for(String str : strs)
        {
            //string -> char array -> sort -> back to string
            char[] char_arr = str.toCharArray();
            Arrays.sort(char_arr);
            String sorted_string = new String(char_arr);

            // create the anagram map
            anagram_map.putIfAbsent(sorted_string, new ArrayList<>());
            anagram_map.get(sorted_string).add(str);
        }

        return new ArrayList<>(anagram_map.values());
    }
}

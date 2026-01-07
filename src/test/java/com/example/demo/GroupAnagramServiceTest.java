package com.example.demo;

import org.junit.jupiter.api.Test;

import com.example.demo.services.GroupAnagramService;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class GroupAnagramServiceTest {

    @Test
    public void testAnagrams() {
        GroupAnagramService service = new GroupAnagramService();

        List<String> input = Arrays.asList("eat","tea","tan","ate","nat","bat");

        List<List<String>> result = service.group(input);

        assertEquals(3, result.size());
    }
}

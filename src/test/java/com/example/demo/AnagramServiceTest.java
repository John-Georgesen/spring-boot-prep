package com.example.demo;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class AnagramServiceTest {

    @Test
    public void testAnagrams() {
        AnagramService service = new AnagramService();

        List<String> input = Arrays.asList("eat","tea","tan","ate","nat","bat");

        List<List<String>> result = service.group(input);

        assertEquals(3, result.size());
    }
}

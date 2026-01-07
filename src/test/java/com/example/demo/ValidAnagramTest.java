package com.example.demo;

import java.util.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.demo.services.ValidAnagramService;

public class ValidAnagramTest 
{
    @Test
    public void testValidAnagram()
    {
        ValidAnagramService service = new ValidAnagramService();

        String s1 = new String("racecar");
        String s2 = new String("carrace");

        boolean result = service.valid(s1, s2);

        assertEquals(result, true);
    }
}

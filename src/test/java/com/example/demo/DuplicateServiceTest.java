package com.example.demo;

import java.util.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.demo.services.DuplicateService;

public class DuplicateServiceTest 
{
    @Test
    public void testDuplicates()
    {
        DuplicateService service = new DuplicateService();
        List<Integer> nums = Arrays.asList(1,2,3,4,4);

        boolean result = service.hasDups(nums);

        assertEquals(result, true);
    }
}

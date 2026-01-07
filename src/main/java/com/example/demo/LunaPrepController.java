package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.services.*;
import com.example.demo.dto.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1")
public class LunaPrepController 
{
    @Autowired
    private DuplicateService duplicateService;

    @Autowired
    private TwoSumService twoSumService;

    @Autowired
    private ValidAnagramService validAnagramService;

    @Autowired
    private GroupAnagramService groupAnagramService;
    
    @PostMapping("/valid-anagrams")
    public boolean validAnagram(@RequestBody ValidAnagramRequest request) 
    {
        return validAnagramService.valid(request.getS1(), request.getS2());
    }

    @PostMapping("/duplicates")
    public boolean containsDuplicates(@RequestBody List<Integer> nums)
    {
        return duplicateService.hasDups(nums);
    }

    @PostMapping("/two-sum")
    public int[] twoSum(@RequestBody TwoSumRequest request)
    {
        return twoSumService.getTwoSum(request.getNums(), request.getTarget());
    }

    @PostMapping("/group-anagrams")
    public List<List<String>> groupAnagrams(@RequestBody List<String> strs)
    {
        return groupAnagramService.group(strs);
    } 
}
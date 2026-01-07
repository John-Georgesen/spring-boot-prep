package com.example.demo.services;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DuplicateService 
{
    public boolean hasDups(List<Integer> nums)
    {
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums)
        {
            if(set.contains(num))
            {
                return true;
            }

            set.add(num);
        }
        return false;
    }
}

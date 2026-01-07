package com.example.demo.services;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TwoSumService 
{
    public int[] getTwoSum(List<Integer> nums, int target)
    {
        //HashMap with {value, index}
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.size(); i++)
        {
            // get complement and search in dict for it
            int compl = target - nums.get(i);
            if(map.containsKey(compl))
            {
                // return index of comp and current index
                return new int[] {map.get(compl), i};
            }

            // add value and index to dict
            map.put(nums.get(i), i);
        }

        return new int[] {-1, -1};
    }
}

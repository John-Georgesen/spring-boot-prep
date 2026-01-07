package com.example.demo.dto;

import java.util.*;

public class TwoSumRequest
{
    private List<Integer> nums;
    private int target;

    // getters
    public List<Integer> getNums()
    {
        return nums;
    }
    public int getTarget()
    {
        return target;
    }

    // setters
    public void setNums(List<Integer> nums)
    {
        this.nums = nums;
    }
    public void setTarget(int target)
    {
        this.target = target;
    }
}

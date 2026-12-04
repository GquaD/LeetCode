package LeetCode.medium;

import java.rmi.dgc.VMID;

public class Problem4117 {
    //5min
    //Runtime
    //2
    //ms
    //Beats
    //73.99%
    //Memory
    //42.28
    //MB
    //Beats
    //57.57%
    //https://leetcode.com/problems/minimum-range-after-sum-operations/solutions/8634291/java-o1-solution-by-tbekpro-tmi4/


    public static void main(String[] args) {
        System.out.println(minRange(9,2,5));
        System.out.println(minRange(5,7,6));
        System.out.println(minRange(3,3,3));
    }

    public static int minRange(int a, int b, int c) {
        //x - max, y - mid, z - min
        int min = Math.min(a, Math.min(b, c)), max = Math.max(a, Math.max(b, c)), mid = (a + b + c) - min - max;

        if (min + mid < max) max = min + mid;
        return max - min;
    }


}

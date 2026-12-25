package LeetCode.medium;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Problem4145 {

    //https://leetcode.com/problems/count-subarrays-with-exactly-two-equal-endpoints/solutions/8661325/3-java-solutions-by-tbekpro-jes2/
    //Runtime
    //53
    //ms
    //Beats
    //58.10%
    //Memory
    //214.23
    //MB
    //Beats
    //32.16%
    public int countSubarrays2(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int result = 0;

        for (int n: nums) {
            if (set.contains(n)) {
                result++;
            } else {
                set.add(n);
            }
        }

        return result;
    }

    //Runtime
    //66
    //ms
    //Beats
    //24.82%
    //Memory
    //208.50
    //MB
    //Beats
    //70.55%
    public int countSubarrays1(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int result = 0;

        for (int n: nums) {
            Integer freq = map.get(n);
            freq = freq == null ? 1 : freq + 1;
            map.put(n, freq);

            if (freq > 1) result++;
        }

        return result;
    }

    //5min
    //Runtime
    //84
    //ms
    //Beats
    //7.43%
    //Memory
    //208.24
    //MB
    //Beats
    //72.02%
    public int countSubarrays(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int n: nums) map.put(n, map.getOrDefault(n, 0) + 1);

        int result = 0;

        for (int key: map.keySet()) result += Math.max(0, map.get(key) - 1);

        return result;
    }



}

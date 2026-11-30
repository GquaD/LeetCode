package LeetCode.easy;

import java.util.Arrays;

public class Problem4125 {

    //5min
    //Runtime
    //11
    //ms
    //Beats
    //100.00%
    //Memory
    //46.35
    //MB
    //Beats
    //100.00%
    public int findMirrorException(int[] nums) {
        Arrays.sort(nums);

        StringBuilder sb = new StringBuilder();

        for (int n: nums) {
            int mirror = Integer.parseInt(sb.append(n).reverse().toString());

            if (Arrays.binarySearch(nums, mirror) < 0)
                return n;

            sb.setLength(0);
        }

        return -1;
    }
}

package LeetCode.medium;

public class Problem4149 {
    //15min
    //Runtime
    //4
    //ms
    //Beats
    //38.31%
    //Memory
    //130.15
    //MB
    //Beats
    //73.28%
    //https://leetcode.com/problems/sum-of-subarray-extremum-ratios-iii/solutions/8658820/java-on-solution-by-tbekpro-z58o/
    public long extremumRatioSum(int[] nums) {
        long result = 0L, count = 1L;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                count++;
            } else {
                result += count * (++count) / 2L;
                count = 1L;
            }
        }

        result += count * (++count) / 2L;
        return result;
    }
}

package LeetCode.easy;

public class Problem4144 {
    //3min
    //Runtime
    //16
    //ms
    //Beats
    //-%
    //Memory
    //48.36
    //MB
    //Beats
    //-%
    //https://leetcode.com/problems/sum-of-subarray-extremum-ratios-i/submissions/2221905875/
    public double extremumRatioSum(int[] nums) {
        double result = 0.0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int max = nums[i], min = max;
                for (int k = i; k <= j; k++) {
                    max = Math.max(max, nums[k]);
                    min = Math.min(min, nums[k]);
                }
                result += (max * 1.0) / min;
            }
        }

        return result;
    }
}

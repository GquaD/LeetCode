package LeetCode.easy;

public class Problem4139 {
    //2min
    //Runtime
    //1
    //ms
    //Beats
    //100.00%
    //Memory
    //46.03
    //MB
    //Beats
    //37.77%
    public int longestGoodSubsequence(int[] nums) {
        return nums.length % 2 == 1 ? 1 + nums.length / 2 : nums.length / 2;
    }
}

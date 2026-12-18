package LeetCode.easy;

public class Problem2609 {
    //10min
    //Runtime
    //3
    //ms
    //Beats
    //100.00%
    //Memory
    //44.06
    //MB
    //Beats
    //22.50%
    public int findTheLongestBalancedSubstring(String s) {
        int zeros = 0, ones = 0, max = 0;

        for (int i = 0; i < s.length() - 1; i++) {
            char left = s.charAt(i), right = s.charAt(i + 1);
            if (left == '0')
                zeros++;
            else
                ones++;

            if (left == '1' && right == '0') {
                max = Math.max(max, Math.min(zeros, ones) * 2);
                zeros = 0;
                ones = 0;
            }
        }
        if (s.charAt(s.length() - 1) == '0') zeros++;
        else ones++;

        max = Math.max(max, Math.min(zeros, ones) * 2);

        return max;
    }
}

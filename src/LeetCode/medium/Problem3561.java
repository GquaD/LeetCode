package LeetCode.medium;

import java.util.Stack;

public class Problem3561 {
    //10min
    //Runtime
    //270
    //ms
    //Beats
    //35.78%
    //Memory
    //47.66
    //MB
    //Beats
    //66.97%
    //https://leetcode.com/problems/resulting-string-after-adjacent-removals/solutions/8635514/java-solution-using-stack-by-tbekpro-re81/
    public String resultingString(String s) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            int cur = s.charAt(i) - 'a';
            if (stack.size() == 0) {
                stack.push(cur);
            } else {
                int prev = stack.peek(), mod = cur % 26;
                if ((prev + 1) % 26 == mod || (26 + prev - 1) % 26 == mod) {
                    stack.pop();
                } else {
                    stack.push(cur);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while (!stack.isEmpty()) {
            sb.append((char) (stack.pop() + 'a'));
        }

        return sb.reverse().toString();
    }
}

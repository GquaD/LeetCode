package LeetCode.easy;

public class Problem4153 {
    //10min
    //Runtime
    //1
    //ms
    //Beats
    //100.00%
    //Memory
    //42.13
    //MB
    //Beats
    //100.00%
    //https://leetcode.com/problems/maximum-reachable-level/solutions/8665750/java-o1-solution-by-tbekpro-8j47/
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int result = x, fastLevels = Math.max(70 - x, 0), fastTime = fastLevels * fastRate;
        if (fastTime <= t) {
            result = Math.max(70, x);
        } else {
            return result + (t / fastRate);
        }

        t -= fastTime;
        return Math.min(100, result + (t / slowRate));
    }
}

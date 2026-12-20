package LeetCode.easy;

public class Problem4148 {
    //5min
    //Runtime
    //2
    //ms
    //Beats
    //100.00%
    //Memory
    //45.74
    //MB
    //Beats
    //86.48%
    //https://leetcode.com/problems/total-character-score/solutions/8655236/java-100-fast-solution-by-tbekpro-prbh/
    public int calculateScore(String word, String chars, int[] limits) {
        int score = 0;

        int[] alph = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            char c = chars.charAt(i);
            alph[c - 'a'] = limits[i];
        }

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (alph[idx] > 0) {
                alph[idx]--;
                score++;
            }
        }

        return score;
    }
}

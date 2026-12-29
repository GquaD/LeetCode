package LeetCode.medium;

import java.util.ArrayList;
import java.util.List;

public class Problem4154 {
    //15min
    //Runtime
    //148
    //ms
    //Beats
    //26.03%
    //Memory
    //275.43
    //MB
    //Beats
    //5.86%
    //https://leetcode.com/problems/permutation-difference-between-two-strings-ii/solutions/8667041/java-on-solution-by-tbekpro-qsjx/
    public long findPermutationDifference(String s, String t) {
        List[] arr = new List[26], arr2 = new List[26];

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a', c2 = t.charAt(i) - 'a';

            if (arr[c] == null) {
                arr[c] = new ArrayList<>();
            }
            arr[c].add(i);

            if (arr2[c2] == null) {
                arr2[c2] = new ArrayList<>();
            }
            arr2[c2].add(i);
        }

        long result = 0L;

        for (int i = 0; i < 26; i++) {
            if (arr[i] != null) {
                List<Integer> list = arr[i], list2 = arr2[i];

                for (int j = 0; j < list.size(); j++) {
                    result += (0L + Math.abs(list.get(j) - list2.get(j)));
                }
            }

        }

        return result;
    }
}

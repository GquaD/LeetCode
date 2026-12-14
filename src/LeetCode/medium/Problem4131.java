package LeetCode.medium;

public class Problem4131 {
    //10min
    //Runtime
    //125
    //ms
    //Beats
    //34.62%
    //Memory
    //52.99
    //MB
    //Beats
    //15.68%
    //https://leetcode.com/problems/decrypt-the-message/solutions/8647069/java-simple-solution-by-tbekpro-9rge/
    private StringBuilder builder = new StringBuilder();

    public String decryptMessage(String s) {
        StringBuilder sb = new StringBuilder();
        String[] split = s.split(" ");

        for (String token: split) {
            sb.append(decrypt(token));
            sb.append(" ");
        }

        sb.setLength(sb.length() - 1);

        return sb.toString();
    }

    private String decrypt(String token) {
        builder.setLength(0);

        String[] split = token.split("#");
        String word = split[0];
        int key = Integer.parseInt(split[1]) % 26;

        for (int i = 0; i < word.length(); i++) {
            int cur = word.charAt(i) - 'a';
            cur = (26 + (cur - key)) % 26;
            builder.append((char) (cur + 'a'));
        }

        return builder.toString();
    }
}

package LeetCode.easy;

public class Problem1592 {
    //10min
    //Runtime
    //1
    //ms
    //Beats
    //100.00%
    //Memory
    //42.73
    //MB
    //Beats
    //17.36%
    public String reorderSpaces(String text) {
        String[] split = text.split(" ");

        int len = 0, spaces = 0, remainder = 0, words = 0;
        for (String s : split) {
            len += s.length();
            if (s.length() > 0) words++;
        }

        spaces = text.length() - len;
        len = words > 1 ? spaces / (words - 1) : spaces;
        remainder = words > 1 ? spaces % (words - 1) : spaces;

        StringBuilder sb = new StringBuilder();

        for (String s : split) {
            if (s.length() > 0) {
                sb.append(s);
                for (int i = 0; i < len; i++) {
                    sb.append(" ");
                }
            }

        }

        sb.setLength(sb.length() - len);
        for (int i = 0; i < remainder; i++) {
            sb.append(" ");
        }

        return sb.toString();
    }
}

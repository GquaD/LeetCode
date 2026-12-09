package LeetCode.easy;

public class Problem2660 {
    //5-10min
    //Runtime
    //2
    //ms
    //Beats
    //74.57%
    //Memory
    //46.28
    //MB
    //Beats
    //83.82%
    public int isWinner(int[] player1, int[] player2) {
        int one = 0, two = 0;
        if (player1.length == 1) {
            one = player1[0];
            two = player2[0];
        } else {
            one = player1[0];
            two = player2[0];

            for (int i = 1; i < player1.length; i++) {
                one += player1[i];
                if (player1[i - 1] == 10 || i - 2 >= 0 && player1[i - 2] == 10) one += player1[i];

                two += player2[i];
                if (player2[i - 1] == 10 || i - 2 >= 0 && player2[i - 2] == 10) two += player2[i];
            }
        }

        return one == two ? 0 : one > two ? 1 : 2;
    }
}

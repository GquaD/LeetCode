package LeetCode.easy;

public class Problem4134 {
    //15min
    //Runtime
    //5
    //ms
    //Beats
    //99.20%
    //Memory
    //46.44
    //MB
    //Beats
    //88.46%
    public int[] simulateArray(int[] nums, int k) {
        int len = nums.length, upd[] = new int[len];

        for (int j = 0; j < k; j++) {

            upd[0] = nums[0] <= nums[1] ? nums[0] - 1 : nums[0];
            upd[len - 1] = nums[len - 1] > nums[len - 2] ? 1 + nums[len - 1] : nums[len - 1];

            for (int i = 1; i < nums.length - 1; i++) {
                int prev = nums[i - 1], cur = nums[i], next = nums[i + 1];

                if (cur > prev && cur <= next)
                    upd[i] = cur;
                else if (cur > prev)
                    upd[i] = cur + 1;
                else if (cur <= next)
                    upd[i] = cur - 1;
                else
                    upd[i] = cur;
            }

            for (int i = 0; i < len; i++) {
                nums[i] = upd[i];
            }
        }

        return upd;
    }
}

package LeetCode.easy;

public class Problem993 {
    //10min
    //Runtime
    //0
    //ms
    //Beats
    //100.00%
    //Memory
    //42.77
    //MB
    //Beats
    //32.76%
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode[] parents = new TreeNode[2];
        int[] levels = new int[2];

        goDFS(root, x, y, null, 0, parents, levels);

        return parents[0] != parents[1] && levels[0] == levels[1];
    }

    private void goDFS(TreeNode node, int x, int y, TreeNode parent, int lvl, TreeNode[] parents, int[] levels) {
        if (node == null) return;

        if (node.val == x) {
            parents[0] = parent;
            levels[0] = lvl;
        }

        if (node.val == y) {
            parents[1] = parent;
            levels[1] = lvl;
        }

        goDFS(node.left, x, y, node, lvl + 1, parents, levels);
        goDFS(node.right, x, y, node, lvl + 1, parents, levels);
    }
}

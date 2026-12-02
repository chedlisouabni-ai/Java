// SMU-MedTech CS341-Fall2026
// Run this file (Run > Run As > Java Application) to test your solutions.
// You do not need to modify it, but you may add your own tests.

public class Main {

    private static int passed = 0;
    private static int total = 0;

    private static void check(String name, Object actual, Object expected) {
        total++;
        boolean ok = actual.equals(expected);
        if (ok) passed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + " -> " + actual
                + (ok ? "" : "   (expected " + expected + ")"));
    }

    // The tree s from the worksheet:
    //        7
    //      /   \
    //     4     9
    //    / \     \
    //   2   5     12
    private static IntTreeNode buildS() {
        return new IntTreeNode(7,
                new IntTreeNode(4, new IntTreeNode(2), new IntTreeNode(5)),
                new IntTreeNode(9, null, new IntTreeNode(12)));
    }

    // Preorder as a String, used to check mirror.
    private static String preorder(IntTreeNode r) {
        if (r == null) return "";
        return r.data + " " + preorder(r.left) + preorder(r.right);
    }

    public static void main(String[] args) {
        IntTreeNode s = buildS();

        System.out.println("--- Exercise 1: Leaves of a Tree ---");
        check("countLeaves(s)", TreesLab.countLeaves(s), 3);
        check("sumOfLeaves(s)", TreesLab.sumOfLeaves(s), 19);
        check("countLeaves(null)", TreesLab.countLeaves(null), 0);
        check("countLeaves(single node)", TreesLab.countLeaves(new IntTreeNode(1)), 1);

        System.out.println("\n--- Exercise 2: Looking for a Value ---");
        check("contains(s, 5)", TreesLab.contains(s, 5), true);
        check("contains(s, 6)", TreesLab.contains(s, 6), false);
        check("depthOf(s, 7)", TreesLab.depthOf(s, 7), 0);
        check("depthOf(s, 5)", TreesLab.depthOf(s, 5), 2);
        check("depthOf(s, 12)", TreesLab.depthOf(s, 12), 2);
        check("depthOf(s, 8)", TreesLab.depthOf(s, 8), -1);

        System.out.println("\n--- Exercise 3: Is the Tree a BST? ---");
        IntTreeNode good = new IntTreeNode(10,
                new IntTreeNode(5, new IntTreeNode(2), new IntTreeNode(8)),
                new IntTreeNode(15));
        IntTreeNode bad = new IntTreeNode(10,
                new IntTreeNode(5, new IntTreeNode(2), new IntTreeNode(12)),
                new IntTreeNode(15));
        check("isBST(good tree)", TreesLab.isBST(good), true);
        check("isBST(bad tree)", TreesLab.isBST(bad), false);
        check("isBST(s)", TreesLab.isBST(s), true);
        check("isBST(null)", TreesLab.isBST(null), true);

        System.out.println("\n--- Exercise 4: Mirror Image ---");
        IntTreeNode twoTwos = new IntTreeNode(1, new IntTreeNode(2), new IntTreeNode(2));
        check("isSymmetric(s)", TreesLab.isSymmetric(s), false);
        check("isSymmetric(1 with children 2, 2)", TreesLab.isSymmetric(twoTwos), true);
        check("isSymmetric(null)", TreesLab.isSymmetric(null), true);
        TreesLab.mirror(s);
        check("preorder of mirror(s)", preorder(s), "7 9 12 4 5 2 ");
        TreesLab.mirror(s);   // mirroring again gives back the original
        check("preorder after mirroring twice", preorder(s), "7 4 2 5 9 12 ");

        System.out.println("\n--- Exercise 5: Root-to-Leaf Paths ---");
        System.out.println("printPaths(s) should print:");
        System.out.println("  7 -> 4 -> 2\n  7 -> 4 -> 5\n  7 -> 9 -> 12");
        System.out.println("Your output:");
        TreesLab.printPaths(s);
        check("hasPathSum(s, 13)", TreesLab.hasPathSum(s, 13), true);
        check("hasPathSum(s, 28)", TreesLab.hasPathSum(s, 28), true);
        check("hasPathSum(s, 10)", TreesLab.hasPathSum(s, 10), false);
        check("hasPathSum(s, 7)", TreesLab.hasPathSum(s, 7), false);
        check("hasPathSum(null, 0)", TreesLab.hasPathSum(null, 0), false);

        System.out.println("\nPassed " + passed + " of " + total + " checks.");
    }
}

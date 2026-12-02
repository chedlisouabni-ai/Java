// SMU-MedTech CS341-Fall2026
// Trees Worksheet - skeleton
//
// Write your code in the methods below. Do NOT change the method names or
// parameters. Each method currently returns a default value so the project
// compiles. Run Main.java to check your work.
//
// Name: Chedli

public class TreesLab {

    // ------------------------------------------------------------
    // Exercise 1: Leaves of a Tree
    // ------------------------------------------------------------

    // Returns the number of leaves in the tree.
    public static int countLeaves(IntTreeNode root) {
        // TODO
        return 0;
    }

    // Returns the sum of the values stored in the leaves.
    public static int sumOfLeaves(IntTreeNode root) {
        // TODO
        return 0;
    }

    // ------------------------------------------------------------
    // Exercise 2: Looking for a Value
    // ------------------------------------------------------------

    // Returns true if x is stored anywhere in the tree.
    public static boolean contains(IntTreeNode root, int x) {
        // TODO
        return false;
    }

    // Returns the depth of the node that stores x (the root has depth 0),
    // or -1 if x is not in the tree.
    public static int depthOf(IntTreeNode root, int x) {
        // TODO
        return 0;
    }

    // ------------------------------------------------------------
    // Exercise 3: Is the Tree a Binary Search Tree?
    // ------------------------------------------------------------

    // First call: isBST(root, Long.MIN_VALUE, Long.MAX_VALUE)
    public static boolean isBST(IntTreeNode root, long min, long max) {
        // TODO
        return false;
    }

    // Provided for convenience: starts with the widest possible range.
    public static boolean isBST(IntTreeNode root) {
        return isBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    // ------------------------------------------------------------
    // Exercise 4: Mirror Image
    // ------------------------------------------------------------

    // Swaps the left and right children of every node. Returns the root.
    public static IntTreeNode mirror(IntTreeNode root) {
        // TODO
        return root;
    }

    // Returns true if the tree is identical to its own mirror image.
    // You may write a helper method with two parameters.
    public static boolean isSymmetric(IntTreeNode root) {
        // TODO
        return false;
    }

    // ------------------------------------------------------------
    // Exercise 5 (home assignment): Root-to-Leaf Paths
    // ------------------------------------------------------------

    // Prints every root-to-leaf path on its own line, e.g.  7 -> 4 -> 2
    // You may write a helper method.
    public static void printPaths(IntTreeNode root) {
        printPaths(root, "");
    }

    private static void printPaths(IntTreeNode root, String path) {
        if (root == null) {
            return;
        }
        path = path + root.data;
        if (root.left == null && root.right == null) {
            System.out.println(path);
        } else {
            printPaths(root.left, path + " -> ");
            printPaths(root.right, path + " -> ");
        }
    }

    // Returns true if some root-to-leaf path has values adding up to target.
    public static boolean hasPathSum(IntTreeNode root, int target) {
        if (root == null) {
            return false;
        }
        int remaining = target - root.data;
        if (root.left == null && root.right == null) {
            return remaining == 0;
        }
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }
}

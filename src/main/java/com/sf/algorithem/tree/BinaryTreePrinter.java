package com.sf.algorithem.tree;

public class BinaryTreePrinter {


    public static <T extends Comparable<T>,N extends  AbstractBinaryTreeNode<T,N>> void printTree(AbstractBinaryTree<T,N> tree) {
        printTree(tree.root, "", true);
        System.out.println("--------");
    }
    private static <T extends Comparable<T>,N extends  AbstractBinaryTreeNode<T,N>> void printTree(AbstractBinaryTreeNode<T,N> node, String prefix, boolean isTail) {
        if (node == null) return;

        // 先打印右子树
        if (node.right != null) {
            printTree(node.right, prefix + (isTail ? "│   " : "    "), false);
        }

        // 打印当前节点
        System.out.println(prefix + (isTail ? "└── " : "┌── ") + node.nodeShow());

        // 再打印左子树
        if (node.left != null) {
            printTree(node.left, prefix + (isTail ? "    " : "│   "), true);
        }
    }
}

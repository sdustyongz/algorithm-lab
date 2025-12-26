package com.sf.algorithem.tree;

public class AVLTreeNode<T extends  Comparable<T>> extends AbstractBinaryTreeNode<T,AVLTreeNode<T>> {

    int depth;

    public AVLTreeNode(T value) {
        this.value = value;
        this.depth=1;
    }


    public int computeDepth(){
        AVLTreeNode<T> node = this;
        int leftDepth = node.left == null? 0:node.left.depth;
        int rightDepth = node.right == null? 0:node.right.depth;
        return Math.max(leftDepth,rightDepth)+1;
    }


    public int getDepthDiff(){
        AVLTreeNode<T> node = this;
        int leftDepth = node.left == null?0:node.left.depth;
        int rightDepth = node.right == null?0:node.right.depth;
        return  leftDepth - rightDepth;
    }
    public int getDepth() {
        return depth;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }

    @Override
    public String nodeShow() {
        return this.value.toString();
    }
}

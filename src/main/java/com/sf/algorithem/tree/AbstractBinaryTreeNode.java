package com.sf.algorithem.tree;


/**
 * 二叉树节点
 * @param <T>
 */
public abstract class AbstractBinaryTreeNode<T extends  Comparable<T>,N extends  AbstractBinaryTreeNode<T,N>> {

    protected T value;

    protected N left;
    protected N right;
    protected N parent;


    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public N getLeft() {
        return left;
    }

    public void setLeft(N left) {
        this.left = left;
    }

    public N getRight() {
        return right;
    }

    public void setRight(N right) {
        this.right = right;
    }

    public N getParent() {
        return parent;
    }

    public void setParent(N parent) {
        this.parent = parent;
    }

    abstract public  String nodeShow();
}

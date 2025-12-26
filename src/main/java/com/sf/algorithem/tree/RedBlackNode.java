package com.sf.algorithem.tree;


public class RedBlackNode<T extends  Comparable<T>> extends AbstractBinaryTreeNode<T,RedBlackNode<T>> {
    boolean red;

    public RedBlackNode(T value){
        this.red = true;
        this.value=value;
    }

    public boolean isRed() {
        return red;
    }

    public void setRed(boolean red) {
        this.red = red;
    }

    @Override
    public String nodeShow() {
        return  this.value.toString()+" "+red;
    }
}

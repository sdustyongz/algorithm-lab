package com.sf.algorithem.tree;

public class RedBlackTree<T extends Comparable<T>> extends AbstractBinaryTree<T,RedBlackNode<T>> {

    public int insert(T value) {
        RedBlackNode<T> newNode = new RedBlackNode(value);
        if (root == null) {
            root = newNode;
            root.red=false;
            return 0;
        }
        RedBlackNode<T> current = root, parent = root;
        while (current != null) {
            parent = current;
            if (current.getValue().equals(value)) {
                return 1;
            } else if (current.getValue().compareTo(value) > 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        if (value.compareTo(parent.value) > 0) {
            parent.right = newNode;
        } else {
            parent.left = newNode;
        }
        newNode.parent=parent;
        balanceNode(newNode);
        return 0;
    }

    private void leftRotate(RedBlackNode<T> node) {
        RedBlackNode<T> right = node.right;
        RedBlackNode<T> parent = node.parent;
        node.right = right.left;
        right.parent = parent;
        if (node.right != null) {
            node.right.parent = node;
        }

        node.parent = right;
        right.left = node;
        if (parent == null) {
            root = right;
        } else {
            if (parent.left == node) {
                parent.left = right;
            } else {
                parent.right = right;
            }
        }
    }

    private void rightRotate(RedBlackNode<T> node) {
        RedBlackNode<T> left = node.left;
        RedBlackNode<T> parent = node.parent;
        node.left = left.right;
        if (node.left != null) {
            node.left.parent = node;
        }

        left.parent = node.parent;
        node.parent = left;
        left.right = node;
        if (left.parent == null) {
            root = left;
        } else {
            if (parent.left == node) {
                parent.left = left;
            } else {
                parent.right = left;
            }
        }
    }

    private void balanceNode(RedBlackNode<T> current){

        RedBlackNode<T> parent = current.parent;
        if(parent == null){
            return ;
        }
        if (parent.red) {
            RedBlackNode<T> grandParent = parent.parent;
            RedBlackNode<T> uncle = null;
            if(parent == grandParent.left){
                uncle = grandParent.right;
                if(uncle!= null && uncle.red){
                    parent.red = false;
                    uncle.red=false;
                    grandParent.red=true;
                    if(grandParent.parent == null){
                        grandParent.red=false;
                    }
                    balanceNode(grandParent);
                    return ;
                }
                if(current == parent.left){
                    rightRotate(grandParent);
                    parent.red=false;
                    grandParent.red=true;
                }else{
                    leftRotate(parent);
                    rightRotate(grandParent);
                    grandParent.red=true;
                    current.red=false;
                }
            }else {
                uncle = grandParent.left;
                if(uncle != null && uncle.red){
                    parent.red = false;
                    uncle.red=false;
                    grandParent.red=true;
                    if(grandParent.parent == null){
                        grandParent.red=false;
                    }
                    balanceNode(grandParent);
                    return ;
                }

                if(current == parent.right){
                    leftRotate(grandParent);
                    parent.red=false;
                    grandParent.red=true;
                }else{
                    rightRotate(parent);
                    leftRotate(grandParent);
                    grandParent.red=true;

                }
            }
        }
    }

    public static void main(String[] args) {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(10);
        BinaryTreePrinter.<Integer,RedBlackNode<Integer>>printTree(tree);
        tree.insert(20);
        BinaryTreePrinter.<Integer,RedBlackNode<Integer>>printTree(tree);
        tree.insert(30);
        BinaryTreePrinter.<Integer,RedBlackNode<Integer>>printTree(tree);
        tree.insert(5);
        BinaryTreePrinter.<Integer,RedBlackNode<Integer>>printTree(tree);
        tree.insert(4);
        BinaryTreePrinter.<Integer,RedBlackNode<Integer>>printTree(tree);
        tree.insert(100);
        BinaryTreePrinter.<Integer,RedBlackNode<Integer>>printTree(tree);


    }

}

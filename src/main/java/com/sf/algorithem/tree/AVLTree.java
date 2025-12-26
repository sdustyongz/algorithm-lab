package com.sf.algorithem.tree;

/**
 *  平衡二叉树
 * @param <T>
 */
public class AVLTree<T extends  Comparable<T>> extends AbstractBinaryTree<T,AVLTreeNode<T>> {



    private void leftRotate(AVLTreeNode<T> node){
        AVLTreeNode<T> right =  node.right;
        node.right = right.left;
        AVLTreeNode<T> parent = node.parent;
        if(node.right != null){
            node.right.parent = node;
        }
        right.parent = parent;
        node.parent = right;
        right.left = node;
        if(parent == null){
            root = right;
        }else{
            if(parent.left == node){
                parent.left = right;
            }else{
                parent.right = right;
            }
        }

        node.depth = node.computeDepth();
        right.depth = right.computeDepth();
    }

    private void rightRotate(AVLTreeNode<T> node){
        AVLTreeNode<T> left = node.left;
        AVLTreeNode<T> parent = node.parent;
        node.left = left.right;
        if(node.left !=null){
            node.left.parent = node;
        }

        left.parent=node.parent;
        node.parent = left;
        left.right = node;
        if(left.parent  == null){
            root =left;
        }else{
            if(parent.left == node){
                parent.left = left;
            }else{
                parent.right = left;
            }
        }

        node.depth = node.computeDepth();
        left.depth = left.computeDepth();

    }




    public int insert(T value){
        AVLTreeNode<T> newNode = new AVLTreeNode<>(value);
        if(root == null){
            root = newNode;
            return 0;
        }
        AVLTreeNode<T> current = root,parent =root;
        while(current != null){
            parent = current;
            if(value.compareTo(current.value) > 0){
                current = current.right;
            }else{
                current = current.left;
            }
        }
        if(value.compareTo(parent.getValue()) > 0){
            parent.right = newNode;
            newNode.parent =parent;
        }else if(value.compareTo(parent.getValue()) < 0){
            parent.left = newNode;
            newNode.parent=parent;
        }else{
            return -1;
        }
        rebalanceNode(parent);
        return 0;
    }

    private void rebalanceNode(AVLTreeNode<T> parent){
        while(parent != null){
            parent.depth = parent.computeDepth();
            int depthDiff  = parent.getDepthDiff();
            if(depthDiff<-1){
                if(parent.right.getDepthDiff() > 0){
                    rightRotate(parent.right);
                }
                leftRotate(parent);
            }else if(depthDiff >1){
                if((parent.left).getDepthDiff() < 0){
                    leftRotate(parent.left);
                }
                rightRotate(parent);
            }
            parent = parent.parent;
        }

    }


    public int delete(T value){
        AVLTreeNode<T> current =  root;
        if(root == null || value == null){
            return -1;
        }
        while(current != null && !current.getValue().equals(value)){
            if(current.getValue().compareTo(value) < 0){
                current = current.right;
            }else {
                current = current.left;
            }
        }
        if(current == null){
            return -1;
        }

        AVLTreeNode<T> previous = current.getLeft();
        if(previous != null){
            while(previous.right!=null) {
                previous = previous.right;
            }
        }else{
            previous = current;
        }

        current.value = previous.value;
        AVLTreeNode<T> parent = previous.parent;
        int result = deleteOneNode(previous);
        rebalanceNode(parent);
        return result;
    }

    private int deleteOneNode( AVLTreeNode<T> current){
        if(current == root){
            root =null;
            return 0;
        }
        if(current.parent.right == current){
            current.parent.right = current.right;
        }else{
            current.parent.left = current.right;
        }
        if(current.right != null){
            current.right.parent =   current.parent;
        }
        current.right = null;
        current.left = null;
        current.parent = null;
        current.depth=0;
        return 0;
    }


    public static void main(String[] args) {
        AVLTree<Integer> tree = new AVLTree();
        BinaryTreePrinter printer = new BinaryTreePrinter();
        tree.insert(new Integer(10));
        printer.printTree(tree);

        tree.insert(Integer.valueOf(20));
        printer.printTree(tree);
        tree.insert(Integer.valueOf(30));
        printer.printTree(tree);
        tree.insert(Integer.valueOf(25));
        printer.printTree(tree);
        tree.insert(Integer.valueOf(5));
        printer.printTree(tree);
        tree.insert(Integer.valueOf(6));
        printer.printTree(tree);
        tree.insert(Integer.valueOf(4));
        printer.printTree(tree);

        System.out.println("*********************************");
        tree.delete(4);
        printer.printTree(tree);

        tree.delete(6);
        printer.printTree(tree);

        tree.delete(5);
        printer.printTree(tree);

        tree.delete(25);
        printer.printTree(tree);

        tree.delete(30);
        printer.printTree(tree);

        tree.delete(20);
        printer.printTree(tree);

        tree.delete(10);
        printer.printTree(tree);
    }
}

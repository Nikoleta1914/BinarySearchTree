package com.company.dsa;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class BinarySearchTreeImpl<E extends Comparable<E>> implements BinarySearchTree<E> {
    private E value;
    private BinarySearchTreeImpl<E> left;
    private BinarySearchTreeImpl<E> right;

    public BinarySearchTreeImpl(E value) {
        this.value = value;
        left = null;
        right = null;
    }

    @Override
    public E getRootValue() {
        return value;
    }

    @Override
    public BinarySearchTree<E> getLeftTree() {
        return left;
    }

    @Override
    public BinarySearchTree<E> getRightTree() {
        return right;
    }

    @Override
    public void insert(E value) {
        int cmp = value.compareTo(this.value);

        if (cmp < 0){
            if (left == null){
                left = new BinarySearchTreeImpl<>(value);
            }else {
                left.insert(value);
            }
        } else if (cmp > 0) {
            if (right == null) {
                right = new BinarySearchTreeImpl<>(value);
            }else {
                right.insert(value);
            }
        }
    }

    @Override
    public boolean search(E value) {
        int cmp = value.compareTo(this.value);
        if (cmp == 0) return true;
        if (cmp < 0) return left != null && left.search(value);
        return right != null && right.search(value);
    }

    @Override
    public List<E> inOrder() {
        List<E> res = new ArrayList<>();
        if (left != null) res.addAll(left.inOrder());
        res.add(value);
        if (right != null) res.addAll(right.inOrder());
        return res;
    }

    @Override
    public List<E> postOrder() {
        List<E> res = new ArrayList<>();
        if (left != null) res.addAll(left.postOrder());
        if (right != null) res.addAll(right.postOrder());
        res.add(value);
        return res;
    }

    @Override
    public List<E> preOrder() {
        List<E> res = new ArrayList<>();
        res.add(value);
        if (left != null) res.addAll(left.preOrder());
        if (right != null) res.addAll(right.preOrder());
        return res;
    }

    @Override
    public List<E> bfs() {
        List<E> res = new ArrayList<>();
        Queue<BinarySearchTreeImpl<E>> q = new ArrayDeque<>();
        q.add(this);

        while (!q.isEmpty()){
            BinarySearchTreeImpl<E> cur = q.poll();
            res.add(cur.value);

            if (cur.left != null) q.add(cur.left);
            if (cur.right != null) q.add(cur.right);
        }
        return res;
    }

    @Override
    public int height() {
        int lh = (left == null) ? -1 : left.height();
        int rh = (right == null) ? -1 : right.height();

        return Math.max(lh, rh) +1;
    }

    // Advanced task: implement remove method. To test, uncomment the commented tests in BinaryTreeImplTests
//    @Override
//    public boolean remove(E value) {
//        throw new UnsupportedOperationException();
//    }
}

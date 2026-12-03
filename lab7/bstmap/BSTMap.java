package bstmap;

import edu.princeton.cs.algs4.BST;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class BSTMap<K extends Comparable<K>, V> implements Map61B<K, V>{
    private int size;
    private BSTNode root;

    private class BSTNode {
        K key;
        V value;
        BSTNode left;
        BSTNode right;
        public BSTNode(K key, V value) {
            this.key = key;
            this.value = value;
            left = null;
            right = null;
        }
    }


    /** Removes all of the mappings from this map. */
    @Override
    public void clear() {
        size = 0;
        if (root == null) {
            return;
        } else {
            root.left = null;
            root.right = null;
            root = null;
        }

    }


    /** Returns true if this map contains a mapping for the specified key. */
    @Override
    public boolean containsKey(K key) {
        return get(root, key) != null;
    }

    /** Helper method for get(K key);
     *  Notice that we return BSTNode instead of V, because the value can be null.
     *  If we return V and use get to implement containsKey, the last test will fail.
     */
    private BSTNode get(BSTNode root, K key) {
        if (root == null) {
            return null;
        }

        if (root.key.compareTo(key) > 0) {
            return get(root.left, key);
        } else if (root.key.compareTo(key) < 0) {
            return get(root.right, key);
        } else {
            return root;
        }
    }

    /** Returns the value to which the specified key is mapped, or null if this
     * map contains no mapping for the key.
     */
    @Override
    public V get(K key) {
        BSTNode find = get(root, key);
        if (find == null) {
            return null;
        } else {
            return find.value;
        }
    }


    /** Returns the number of key-value mappings in this map. */
    @Override
    public int size() {
        return size;
    }

    /** Helper method for put. */
    private BSTNode put(BSTNode root, K key, V value) {
        if (root == null) {
            BSTNode insert = new BSTNode(key, value);
            size++; // Size grows only if a new node is inserted.
            return insert;
        }

        if (root.key.compareTo(key) < 0) {
            root.right = put(root.right, key, value);
        } else if (root.key.compareTo(key) > 0) {
            root.left = put(root.left, key, value);
        } else {
            root.value = value;
        }

        return root;
    }


    /** Associates the specified value with the specified key in this map. */
    @Override
    public void put(K key, V value) {
        root = put(root, key, value);
    }

    /** Helper method for keyset. */
    private void insertSet(Set<K> set, BSTNode root) {
        if (root == null) {
            return;
        }
        set.add(root.key);
        insertSet(set, root.left);
        insertSet(set, root.right);
    }

    /** Returns a Set view of the keys contained in this map. Not required for Lab 7.
     * If you don't implement this, throw an UnsupportedOperationException. */
    @Override
    public Set<K> keySet() {
        Set<K> keys = new HashSet<>();
        insertSet(keys, root);
        return keys;
    }

    /** Find the minimum key in the BST. */
    private BSTNode findMin(BSTNode root) {
        if (root == null) {
            return null;
        }
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    /** Helper method for remove. */
    private BSTNode remove(BSTNode root, K key) {
        if (root == null) {
            return null;
        } else if (root.key.compareTo(key) > 0) {
            root.left = remove(root.left, key);
        } else if (root.key.compareTo(key) < 0) {
            root.right = remove(root.right, key);
        } else {
            // Find the deleted node.
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                // The node has two children.
                BSTNode tmp = findMin(root.right);
                root.key = tmp.key;
                root.value = tmp.value;
                root.right = remove(root.right, tmp.key);
            }
        }

        return root;
    }

    /** Removes the mapping for the specified key from this map if present.
     * Not required for Lab 7. If you don't implement this, throw an
     * UnsupportedOperationException. */
    @Override
    public V remove(K key) {
        BSTNode deleted = get(root, key);
        if (deleted == null) {
            return null;
        } else {
            V returnValue = deleted.value;
            root = remove(root, key);
            size--;
            return returnValue;
        }
    }

    /** Removes the entry for the specified key only if it is currently mapped to
     * the specified value. Not required for Lab 7. If you don't implement this,
     * throw an UnsupportedOperationException.*/
    @Override
    public V remove(K key, V value) {
        BSTNode target = get(root, key);
        if (target != null) {
            if (Objects.equals(target.value, value)) {
                root = remove(root, key);
                size--;
                return value;
            }
        }

        return null;
    }


    @Override
    public Iterator<K> iterator() {
        // Mei beng zhu.
        return keySet().iterator();
    }


    /** Helper method for printInOrder. */
    private void printInOrder(BSTNode root) {
        if (root == null) {
            return;
        }
        // Inorder traversal so that in order.
        printInOrder(root.left);
        System.out.println(root.key + " -> " + root.value);
        printInOrder(root.right);
    }

    public void printInOrder() {
        printInOrder(root);
    }
}

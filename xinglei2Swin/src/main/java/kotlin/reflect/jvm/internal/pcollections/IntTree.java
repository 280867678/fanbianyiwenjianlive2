package kotlin.reflect.jvm.internal.pcollections;

final class IntTree<V> {
    static final IntTree<Object> EMPTYNODE = new IntTree();
    private final long key;
    private final IntTree<V> left;
    private final IntTree<V> right;
    private final int size;
    private final V value;

    private IntTree() {
        this.size = 0;
        this.key = 0;
        this.value = null;
        this.left = null;
        this.right = null;
    }

    private IntTree(long j, V v, IntTree<V> intTree, IntTree<V> intTree2) {
        this.key = j;
        this.value = v;
        this.left = intTree;
        this.right = intTree2;
        this.size = (intTree.size + 1) + intTree2.size;
    }

    private IntTree<V> withKey(long j) {
        if (this.size != 0) {
            if (j != this.key) {
                return new IntTree(j, this.value, this.left, this.right);
            }
        }
        return this;
    }

    V get(long j) {
        if (this.size == 0) {
            return null;
        }
        long j2 = this.key;
        if (j < j2) {
            return this.left.get(j - j2);
        }
        if (j > j2) {
            return this.right.get(j - j2);
        }
        return this.value;
    }

    IntTree<V> plus(long j, V v) {
        if (this.size == 0) {
            return new IntTree(j, v, this, this);
        }
        long j2 = this.key;
        if (j < j2) {
            return rebalanced(this.left.plus(j - j2, v), this.right);
        }
        if (j > j2) {
            return rebalanced(this.left, this.right.plus(j - j2, v));
        }
        if (v == this.value) {
            return this;
        }
        return new IntTree(j, v, this.left, this.right);
    }

    IntTree<V> minus(long j) {
        if (this.size == 0) {
            return this;
        }
        long j2 = this.key;
        if (j < j2) {
            return rebalanced(this.left.minus(j - j2), this.right);
        }
        if (j > j2) {
            return rebalanced(this.left, this.right.minus(j - j2));
        }
        j = this.left;
        if (j.size == 0) {
            j = this.right;
            return j.withKey(j.key + j2);
        }
        IntTree intTree = this.right;
        if (intTree.size == 0) {
            return j.withKey(j.key + j2);
        }
        j = intTree.minKey();
        j2 = this.key;
        j += j2;
        Object obj = this.right.get(j - j2);
        IntTree minus = this.right.minus(j - this.key);
        minus = minus.withKey((minus.key + this.key) - j);
        IntTree intTree2 = this.left;
        return rebalanced(j, obj, intTree2.withKey((intTree2.key + this.key) - j), minus);
    }

    private long minKey() {
        IntTree intTree = this.left;
        if (intTree.size == 0) {
            return this.key;
        }
        return intTree.minKey() + this.key;
    }

    private IntTree<V> rebalanced(IntTree<V> intTree, IntTree<V> intTree2) {
        if (intTree == this.left && intTree2 == this.right) {
            return this;
        }
        return rebalanced(this.key, this.value, intTree, intTree2);
    }

    private static <V> IntTree<V> rebalanced(long j, V v, IntTree<V> intTree, IntTree<V> intTree2) {
        IntTree<V> intTree3 = intTree;
        IntTree<V> intTree4 = intTree2;
        int i = intTree3.size;
        int i2 = intTree4.size;
        if (i + i2 > 1) {
            IntTree intTree5;
            long j2;
            IntTree intTree6;
            long j3;
            if (i >= i2 * 5) {
                IntTree intTree7 = intTree3.left;
                intTree5 = intTree3.right;
                if (intTree5.size < intTree7.size * 2) {
                    j2 = intTree3.key;
                    return new IntTree(j2 + j, intTree3.value, intTree7, new IntTree(-j2, v, intTree5.withKey(intTree5.key + j2), intTree2));
                }
                IntTree intTree8 = intTree5.left;
                IntTree intTree9 = intTree5.right;
                long j4 = intTree5.key;
                long j5 = (intTree3.key + j4) + j;
                Object obj = intTree5.value;
                long j6 = -j4;
                j = obj;
                intTree6 = new IntTree(j6, intTree3.value, intTree7, intTree8.withKey(intTree8.key + j4));
                long j7 = intTree3.key;
                long j8 = -j7;
                j3 = intTree5.key;
                return new IntTree(j5, j, intTree6, new IntTree(j8 - j3, v, intTree9.withKey((intTree9.key + j3) + j7), intTree2));
            }
            intTree4 = intTree2;
            if (i2 >= i * 5) {
                intTree6 = intTree4.left;
                IntTree intTree10 = intTree4.right;
                if (intTree6.size < intTree10.size * 2) {
                    j3 = intTree4.key;
                    return new IntTree(j3 + j, intTree4.value, new IntTree(-j3, v, intTree, intTree6.withKey(intTree6.key + j3)), intTree10);
                }
                intTree5 = intTree6.left;
                IntTree intTree11 = intTree6.right;
                j2 = intTree6.key;
                long j9 = intTree4.key;
                long j10 = (j2 + j9) + j;
                Object obj2 = intTree6.value;
                j = j10;
                intTree5 = new IntTree((-j9) - j2, v, intTree, intTree5.withKey((intTree5.key + j2) + j9));
                j3 = intTree6.key;
                return new IntTree(j, obj2, intTree5, new IntTree(-j3, intTree4.value, intTree11.withKey(intTree11.key + j3), intTree10));
            }
        }
        return new IntTree(j, v, intTree, intTree2);
    }
}

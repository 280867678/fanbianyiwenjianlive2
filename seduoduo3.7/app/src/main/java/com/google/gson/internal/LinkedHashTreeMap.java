package com.google.gson.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes2.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    public static final Comparator<Comparable> f27713a = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedHashTreeMap.1
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: b */
    public Comparator<? super K> f27714b;

    /* renamed from: c */
    public Node<K, V>[] f27715c;

    /* renamed from: d */
    public final Node<K, V> f27716d;

    /* renamed from: e */
    public int f27717e;

    /* renamed from: f */
    public int f27718f;

    /* renamed from: g */
    public int f27719g;

    /* renamed from: h */
    public LinkedHashTreeMap<K, V>.EntrySet f27720h;

    /* renamed from: i */
    public LinkedHashTreeMap<K, V>.KeySet f27721i;

    /* loaded from: classes2.dex */
    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.m15339a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedHashTreeMap.EntrySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public Map.Entry<K, V> next() {
                    return m15327a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = LinkedHashTreeMap.this.m15339a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.m15335b(a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.f27717e;
        }
    }

    /* loaded from: classes2.dex */
    final class KeySet extends AbstractSet<K> {
        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedHashTreeMap.KeySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m15327a().f27735f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.m15334b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.f27717e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public Node<K, V> f27727a;

        /* renamed from: b */
        public Node<K, V> f27728b = null;

        /* renamed from: c */
        public int f27729c;

        public LinkedTreeMapIterator() {
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            this.f27727a = linkedHashTreeMap.f27716d.f27733d;
            this.f27729c = linkedHashTreeMap.f27718f;
        }

        /* renamed from: a */
        public final Node<K, V> m15327a() {
            Node<K, V> node = this.f27727a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (node == linkedHashTreeMap.f27716d) {
                throw new NoSuchElementException();
            } else if (linkedHashTreeMap.f27718f == this.f27729c) {
                this.f27727a = node.f27733d;
                this.f27728b = node;
                return node;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f27727a != LinkedHashTreeMap.this.f27716d;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> node = this.f27728b;
            if (node != null) {
                LinkedHashTreeMap.this.m15335b(node, true);
                this.f27728b = null;
                this.f27729c = LinkedHashTreeMap.this.f27718f;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public LinkedHashTreeMap() {
        this(f27713a);
    }

    /* renamed from: a */
    public static int m15346a(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    /* renamed from: a */
    public Node<K, V> m15340a(K k, boolean z) {
        int i;
        Node<K, V> node;
        Node<K, V> node2;
        int i2;
        Comparator<? super K> comparator = this.f27714b;
        Node<K, V>[] nodeArr = this.f27715c;
        int a = m15346a(k.hashCode());
        int length = (nodeArr.length - 1) & a;
        Node<K, V> node3 = nodeArr[length];
        if (node3 != null) {
            Comparable comparable = comparator == f27713a ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i2 = comparable.compareTo(node3.f27735f);
                } else {
                    i2 = comparator.compare(k, (K) node3.f27735f);
                }
                if (i2 == 0) {
                    return node3;
                }
                Node<K, V> node4 = i2 < 0 ? node3.f27731b : node3.f27732c;
                if (node4 == null) {
                    node = node3;
                    i = i2;
                    break;
                }
                node3 = node4;
            }
        } else {
            node = node3;
            i = 0;
        }
        if (!z) {
            return null;
        }
        Node<K, V> node5 = this.f27716d;
        if (node != null) {
            node2 = new Node<>(node, k, a, node5, node5.f27734e);
            if (i < 0) {
                node.f27731b = node2;
            } else {
                node.f27732c = node2;
            }
            m15343a((Node) node, true);
        } else if (comparator != f27713a || (k instanceof Comparable)) {
            node2 = new Node<>(node, k, a, node5, node5.f27734e);
            nodeArr[length] = node2;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        int i3 = this.f27717e;
        this.f27717e = i3 + 1;
        if (i3 > this.f27719g) {
            m15337b();
        }
        this.f27718f++;
        return node2;
    }

    /* renamed from: b */
    public void m15335b(Node<K, V> node, boolean z) {
        int i;
        if (z) {
            Node<K, V> node2 = node.f27734e;
            node2.f27733d = node.f27733d;
            node.f27733d.f27734e = node2;
            node.f27734e = null;
            node.f27733d = null;
        }
        Node<K, V> node3 = node.f27731b;
        Node<K, V> node4 = node.f27732c;
        Node<K, V> node5 = node.f27730a;
        int i2 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                m15344a((Node) node, (Node) node3);
                node.f27731b = null;
            } else if (node4 != null) {
                m15344a((Node) node, (Node) node4);
                node.f27732c = null;
            } else {
                m15344a((Node) node, (Node) null);
            }
            m15343a((Node) node5, false);
            this.f27717e--;
            this.f27718f++;
            return;
        }
        Node<K, V> b = node3.f27738i > node4.f27738i ? node3.m15325b() : node4.m15326a();
        m15335b(b, false);
        Node<K, V> node6 = node.f27731b;
        if (node6 != null) {
            i = node6.f27738i;
            b.f27731b = node6;
            node6.f27730a = b;
            node.f27731b = null;
        } else {
            i = 0;
        }
        Node<K, V> node7 = node.f27732c;
        if (node7 != null) {
            i2 = node7.f27738i;
            b.f27732c = node7;
            node7.f27730a = b;
            node.f27732c = null;
        }
        b.f27738i = Math.max(i, i2) + 1;
        m15344a((Node) node, (Node) b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f27715c, (Object) null);
        this.f27717e = 0;
        this.f27718f++;
        Node<K, V> node = this.f27716d;
        Node<K, V> node2 = node.f27733d;
        while (node2 != node) {
            Node<K, V> node3 = node2.f27733d;
            node2.f27734e = null;
            node2.f27733d = null;
            node2 = node3;
        }
        node.f27734e = node;
        node.f27733d = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m15342a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.EntrySet entrySet = this.f27720h;
        if (entrySet != null) {
            return entrySet;
        }
        LinkedHashTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
        this.f27720h = entrySet2;
        return entrySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Node<K, V> a = m15342a(obj);
        if (a != null) {
            return a.f27737h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.KeySet keySet = this.f27721i;
        if (keySet != null) {
            return keySet;
        }
        LinkedHashTreeMap<K, V>.KeySet keySet2 = new KeySet();
        this.f27721i = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            Node<K, V> a = m15340a((LinkedHashTreeMap<K, V>) k, true);
            V v2 = a.f27737h;
            a.f27737h = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Node<K, V> b = m15334b(obj);
        if (b != null) {
            return b.f27737h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f27717e;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.f27717e = 0;
        this.f27718f = 0;
        this.f27714b = comparator == null ? f27713a : comparator;
        this.f27716d = new Node<>();
        this.f27715c = new Node[16];
        Node<K, V>[] nodeArr = this.f27715c;
        this.f27719g = (nodeArr.length / 2) + (nodeArr.length / 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class AvlIterator<K, V> {

        /* renamed from: a */
        public Node<K, V> f27726a;

        /* renamed from: a */
        public void m15328a(Node<K, V> node) {
            Node<K, V> node2 = null;
            while (true) {
                Node<K, V> node3 = node2;
                node2 = node;
                if (node2 != null) {
                    node2.f27730a = node3;
                    node = node2.f27731b;
                } else {
                    this.f27726a = node3;
                    return;
                }
            }
        }

        /* renamed from: a */
        public Node<K, V> m15329a() {
            Node<K, V> node = this.f27726a;
            if (node == null) {
                return null;
            }
            Node<K, V> node2 = node.f27730a;
            node.f27730a = null;
            Node<K, V> node3 = node.f27732c;
            while (true) {
                Node<K, V> node4 = node2;
                node2 = node3;
                if (node2 != null) {
                    node2.f27730a = node4;
                    node3 = node2.f27731b;
                } else {
                    this.f27726a = node4;
                    return node;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public Node<K, V> f27730a;

        /* renamed from: b */
        public Node<K, V> f27731b;

        /* renamed from: c */
        public Node<K, V> f27732c;

        /* renamed from: d */
        public Node<K, V> f27733d;

        /* renamed from: e */
        public Node<K, V> f27734e;

        /* renamed from: f */
        public final K f27735f;

        /* renamed from: g */
        public final int f27736g;

        /* renamed from: h */
        public V f27737h;

        /* renamed from: i */
        public int f27738i;

        public Node() {
            this.f27735f = null;
            this.f27736g = -1;
            this.f27734e = this;
            this.f27733d = this;
        }

        /* renamed from: a */
        public Node<K, V> m15326a() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f27731b; node2 != null; node2 = node2.f27731b) {
                node = node2;
            }
            return node;
        }

        /* renamed from: b */
        public Node<K, V> m15325b() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f27732c; node2 != null; node2 = node2.f27732c) {
                node = node2;
            }
            return node;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f27735f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f27737h;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f27735f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f27737h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f27735f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f27737h;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f27737h;
            this.f27737h = v;
            return v2;
        }

        public String toString() {
            return this.f27735f + "=" + this.f27737h;
        }

        public Node(Node<K, V> node, K k, int i, Node<K, V> node2, Node<K, V> node3) {
            this.f27730a = node;
            this.f27735f = k;
            this.f27736g = i;
            this.f27738i = 1;
            this.f27733d = node2;
            this.f27734e = node3;
            node3.f27733d = this;
            node2.f27734e = this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class AvlBuilder<K, V> {

        /* renamed from: a */
        public Node<K, V> f27722a;

        /* renamed from: b */
        public int f27723b;

        /* renamed from: c */
        public int f27724c;

        /* renamed from: d */
        public int f27725d;

        /* renamed from: a */
        public void m15331a(int i) {
            this.f27723b = ((Integer.highestOneBit(i) * 2) - 1) - i;
            this.f27725d = 0;
            this.f27724c = 0;
            this.f27722a = null;
        }

        /* renamed from: a */
        public void m15330a(Node<K, V> node) {
            node.f27732c = null;
            node.f27730a = null;
            node.f27731b = null;
            node.f27738i = 1;
            int i = this.f27723b;
            if (i > 0) {
                int i2 = this.f27725d;
                if ((i2 & 1) == 0) {
                    this.f27725d = i2 + 1;
                    this.f27723b = i - 1;
                    this.f27724c++;
                }
            }
            node.f27730a = this.f27722a;
            this.f27722a = node;
            this.f27725d++;
            int i3 = this.f27723b;
            if (i3 > 0) {
                int i4 = this.f27725d;
                if ((i4 & 1) == 0) {
                    this.f27725d = i4 + 1;
                    this.f27723b = i3 - 1;
                    this.f27724c++;
                }
            }
            int i5 = 4;
            while (true) {
                int i6 = i5 - 1;
                if ((this.f27725d & i6) == i6) {
                    int i7 = this.f27724c;
                    if (i7 == 0) {
                        Node<K, V> node2 = this.f27722a;
                        Node<K, V> node3 = node2.f27730a;
                        Node<K, V> node4 = node3.f27730a;
                        node3.f27730a = node4.f27730a;
                        this.f27722a = node3;
                        node3.f27731b = node4;
                        node3.f27732c = node2;
                        node3.f27738i = node2.f27738i + 1;
                        node4.f27730a = node3;
                        node2.f27730a = node3;
                    } else if (i7 == 1) {
                        Node<K, V> node5 = this.f27722a;
                        Node<K, V> node6 = node5.f27730a;
                        this.f27722a = node6;
                        node6.f27732c = node5;
                        node6.f27738i = node5.f27738i + 1;
                        node5.f27730a = node6;
                        this.f27724c = 0;
                    } else if (i7 == 2) {
                        this.f27724c = 0;
                    }
                    i5 *= 2;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public Node<K, V> m15332a() {
            Node<K, V> node = this.f27722a;
            if (node.f27730a == null) {
                return node;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Node<K, V> m15342a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m15340a((LinkedHashTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public Node<K, V> m15339a(Map.Entry<?, ?> entry) {
        Node<K, V> a = m15342a(entry.getKey());
        if (a != null && m15341a(a.f27737h, entry.getValue())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m15341a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public final void m15344a(Node<K, V> node, Node<K, V> node2) {
        Node<K, V> node3 = node.f27730a;
        node.f27730a = null;
        if (node2 != null) {
            node2.f27730a = node3;
        }
        if (node3 == null) {
            int i = node.f27736g;
            Node<K, V>[] nodeArr = this.f27715c;
            nodeArr[i & (nodeArr.length - 1)] = node2;
        } else if (node3.f27731b == node) {
            node3.f27731b = node2;
        } else {
            node3.f27732c = node2;
        }
    }

    /* renamed from: b */
    public Node<K, V> m15334b(Object obj) {
        Node<K, V> a = m15342a(obj);
        if (a != null) {
            m15335b(a, true);
        }
        return a;
    }

    /* renamed from: b */
    public final void m15336b(Node<K, V> node) {
        Node<K, V> node2 = node.f27731b;
        Node<K, V> node3 = node.f27732c;
        Node<K, V> node4 = node2.f27731b;
        Node<K, V> node5 = node2.f27732c;
        node.f27731b = node5;
        if (node5 != null) {
            node5.f27730a = node;
        }
        m15344a((Node) node, (Node) node2);
        node2.f27732c = node;
        node.f27730a = node2;
        int i = 0;
        node.f27738i = Math.max(node3 != null ? node3.f27738i : 0, node5 != null ? node5.f27738i : 0) + 1;
        int i2 = node.f27738i;
        if (node4 != null) {
            i = node4.f27738i;
        }
        node2.f27738i = Math.max(i2, i) + 1;
    }

    /* renamed from: a */
    public final void m15343a(Node<K, V> node, boolean z) {
        while (node != null) {
            Node<K, V> node2 = node.f27731b;
            Node<K, V> node3 = node.f27732c;
            int i = 0;
            int i2 = node2 != null ? node2.f27738i : 0;
            int i3 = node3 != null ? node3.f27738i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                Node<K, V> node4 = node3.f27731b;
                Node<K, V> node5 = node3.f27732c;
                int i5 = node5 != null ? node5.f27738i : 0;
                if (node4 != null) {
                    i = node4.f27738i;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m15345a((Node) node);
                } else {
                    m15336b((Node) node3);
                    m15345a((Node) node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                Node<K, V> node6 = node2.f27731b;
                Node<K, V> node7 = node2.f27732c;
                int i7 = node7 != null ? node7.f27738i : 0;
                if (node6 != null) {
                    i = node6.f27738i;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m15336b((Node) node);
                } else {
                    m15345a((Node) node2);
                    m15336b((Node) node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                node.f27738i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                node.f27738i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.f27730a;
        }
    }

    /* renamed from: b */
    public final void m15337b() {
        this.f27715c = m15338a((Node[]) this.f27715c);
        Node<K, V>[] nodeArr = this.f27715c;
        this.f27719g = (nodeArr.length / 2) + (nodeArr.length / 4);
    }

    /* renamed from: a */
    public final void m15345a(Node<K, V> node) {
        Node<K, V> node2 = node.f27731b;
        Node<K, V> node3 = node.f27732c;
        Node<K, V> node4 = node3.f27731b;
        Node<K, V> node5 = node3.f27732c;
        node.f27732c = node4;
        if (node4 != null) {
            node4.f27730a = node;
        }
        m15344a((Node) node, (Node) node3);
        node3.f27731b = node;
        node.f27730a = node3;
        int i = 0;
        node.f27738i = Math.max(node2 != null ? node2.f27738i : 0, node4 != null ? node4.f27738i : 0) + 1;
        int i2 = node.f27738i;
        if (node5 != null) {
            i = node5.f27738i;
        }
        node3.f27738i = Math.max(i2, i) + 1;
    }

    /* renamed from: a */
    public static <K, V> Node<K, V>[] m15338a(Node<K, V>[] nodeArr) {
        int length = nodeArr.length;
        Node<K, V>[] nodeArr2 = new Node[length * 2];
        AvlIterator avlIterator = new AvlIterator();
        AvlBuilder avlBuilder = new AvlBuilder();
        AvlBuilder avlBuilder2 = new AvlBuilder();
        for (int i = 0; i < length; i++) {
            Node<K, V> node = nodeArr[i];
            if (node != null) {
                avlIterator.m15328a(node);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    Node<K, V> a = avlIterator.m15329a();
                    if (a == null) {
                        break;
                    } else if ((a.f27736g & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                avlBuilder.m15331a(i2);
                avlBuilder2.m15331a(i3);
                avlIterator.m15328a(node);
                while (true) {
                    Node<K, V> a2 = avlIterator.m15329a();
                    if (a2 == null) {
                        break;
                    } else if ((a2.f27736g & length) == 0) {
                        avlBuilder.m15330a(a2);
                    } else {
                        avlBuilder2.m15330a(a2);
                    }
                }
                Node<K, V> node2 = null;
                nodeArr2[i] = i2 > 0 ? avlBuilder.m15332a() : null;
                int i4 = i + length;
                if (i3 > 0) {
                    node2 = avlBuilder2.m15332a();
                }
                nodeArr2[i4] = node2;
            }
        }
        return nodeArr2;
    }
}

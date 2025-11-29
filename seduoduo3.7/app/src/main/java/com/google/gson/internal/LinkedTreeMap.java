package com.google.gson.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes2.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    public static final Comparator<Comparable> f27739a = new Comparator<Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        /* renamed from: a */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* renamed from: b */
    public Comparator<? super K> f27740b;

    /* renamed from: c */
    public Node<K, V> f27741c;

    /* renamed from: d */
    public int f27742d;

    /* renamed from: e */
    public int f27743e;

    /* renamed from: f */
    public final Node<K, V> f27744f;

    /* renamed from: g */
    public LinkedTreeMap<K, V>.EntrySet f27745g;

    /* renamed from: h */
    public LinkedTreeMap<K, V>.KeySet f27746h;

    /* loaded from: classes2.dex */
    class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedTreeMap.this.m15318a((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.EntrySet.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public Map.Entry<K, V> next() {
                    return m15313a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node<K, V> a;
            if (!(obj instanceof Map.Entry) || (a = LinkedTreeMap.this.m15318a((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedTreeMap.this.m15316b(a, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.f27742d;
        }
    }

    /* loaded from: classes2.dex */
    final class KeySet extends AbstractSet<K> {
        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedTreeMap.KeySet.1
                {
                    LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return m15313a().f27755f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedTreeMap.this.m15315b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedTreeMap.this.f27742d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public Node<K, V> f27747a;

        /* renamed from: b */
        public Node<K, V> f27748b = null;

        /* renamed from: c */
        public int f27749c;

        public LinkedTreeMapIterator() {
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            this.f27747a = linkedTreeMap.f27744f.f27753d;
            this.f27749c = linkedTreeMap.f27743e;
        }

        /* renamed from: a */
        public final Node<K, V> m15313a() {
            Node<K, V> node = this.f27747a;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (node == linkedTreeMap.f27744f) {
                throw new NoSuchElementException();
            } else if (linkedTreeMap.f27743e == this.f27749c) {
                this.f27747a = node.f27753d;
                this.f27748b = node;
                return node;
            } else {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f27747a != LinkedTreeMap.this.f27744f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> node = this.f27748b;
            if (node != null) {
                LinkedTreeMap.this.m15316b(node, true);
                this.f27748b = null;
                this.f27749c = LinkedTreeMap.this.f27743e;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public LinkedTreeMap() {
        this(f27739a);
    }

    /* renamed from: a */
    public Node<K, V> m15319a(K k, boolean z) {
        int i;
        Node<K, V> node;
        Comparator<? super K> comparator = this.f27740b;
        Node<K, V> node2 = this.f27741c;
        if (node2 != null) {
            Comparable comparable = comparator == f27739a ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    i = comparable.compareTo(node2.f27755f);
                } else {
                    i = comparator.compare(k, (K) node2.f27755f);
                }
                if (i == 0) {
                    return node2;
                }
                Node<K, V> node3 = i < 0 ? node2.f27751b : node2.f27752c;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            i = 0;
        }
        if (!z) {
            return null;
        }
        Node<K, V> node4 = this.f27744f;
        if (node2 != null) {
            node = new Node<>(node2, k, node4, node4.f27754e);
            if (i < 0) {
                node2.f27751b = node;
            } else {
                node2.f27752c = node;
            }
            m15322a((Node) node2, true);
        } else if (comparator != f27739a || (k instanceof Comparable)) {
            node = new Node<>(node2, k, node4, node4.f27754e);
            this.f27741c = node;
        } else {
            throw new ClassCastException(k.getClass().getName() + " is not Comparable");
        }
        this.f27742d++;
        this.f27743e++;
        return node;
    }

    /* renamed from: b */
    public void m15316b(Node<K, V> node, boolean z) {
        int i;
        if (z) {
            Node<K, V> node2 = node.f27754e;
            node2.f27753d = node.f27753d;
            node.f27753d.f27754e = node2;
        }
        Node<K, V> node3 = node.f27751b;
        Node<K, V> node4 = node.f27752c;
        Node<K, V> node5 = node.f27750a;
        int i2 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                m15323a((Node) node, (Node) node3);
                node.f27751b = null;
            } else if (node4 != null) {
                m15323a((Node) node, (Node) node4);
                node.f27752c = null;
            } else {
                m15323a((Node) node, (Node) null);
            }
            m15322a((Node) node5, false);
            this.f27742d--;
            this.f27743e++;
            return;
        }
        Node<K, V> b = node3.f27757h > node4.f27757h ? node3.m15311b() : node4.m15312a();
        m15316b(b, false);
        Node<K, V> node6 = node.f27751b;
        if (node6 != null) {
            i = node6.f27757h;
            b.f27751b = node6;
            node6.f27750a = b;
            node.f27751b = null;
        } else {
            i = 0;
        }
        Node<K, V> node7 = node.f27752c;
        if (node7 != null) {
            i2 = node7.f27757h;
            b.f27752c = node7;
            node7.f27750a = b;
            node.f27752c = null;
        }
        b.f27757h = Math.max(i, i2) + 1;
        m15323a((Node) node, (Node) b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f27741c = null;
        this.f27742d = 0;
        this.f27743e++;
        Node<K, V> node = this.f27744f;
        node.f27754e = node;
        node.f27753d = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m15321a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedTreeMap<K, V>.EntrySet entrySet = this.f27745g;
        if (entrySet != null) {
            return entrySet;
        }
        LinkedTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
        this.f27745g = entrySet2;
        return entrySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Node<K, V> a = m15321a(obj);
        if (a != null) {
            return a.f27756g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedTreeMap<K, V>.KeySet keySet = this.f27746h;
        if (keySet != null) {
            return keySet;
        }
        LinkedTreeMap<K, V>.KeySet keySet2 = new KeySet();
        this.f27746h = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k != null) {
            Node<K, V> a = m15319a((LinkedTreeMap<K, V>) k, true);
            V v2 = a.f27756g;
            a.f27756g = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Node<K, V> b = m15315b(obj);
        if (b != null) {
            return b.f27756g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f27742d;
    }

    public LinkedTreeMap(Comparator<? super K> comparator) {
        this.f27742d = 0;
        this.f27743e = 0;
        this.f27744f = new Node<>();
        this.f27740b = comparator == null ? f27739a : comparator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node<K, V> implements Map.Entry<K, V> {

        /* renamed from: a */
        public Node<K, V> f27750a;

        /* renamed from: b */
        public Node<K, V> f27751b;

        /* renamed from: c */
        public Node<K, V> f27752c;

        /* renamed from: d */
        public Node<K, V> f27753d;

        /* renamed from: e */
        public Node<K, V> f27754e;

        /* renamed from: f */
        public final K f27755f;

        /* renamed from: g */
        public V f27756g;

        /* renamed from: h */
        public int f27757h;

        public Node() {
            this.f27755f = null;
            this.f27754e = this;
            this.f27753d = this;
        }

        /* renamed from: a */
        public Node<K, V> m15312a() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f27751b; node2 != null; node2 = node2.f27751b) {
                node = node2;
            }
            return node;
        }

        /* renamed from: b */
        public Node<K, V> m15311b() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.f27752c; node2 != null; node2 = node2.f27752c) {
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
            K k = this.f27755f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.f27756g;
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
            return this.f27755f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f27756g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f27755f;
            int i = 0;
            int hashCode = k == null ? 0 : k.hashCode();
            V v = this.f27756g;
            if (v != null) {
                i = v.hashCode();
            }
            return hashCode ^ i;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f27756g;
            this.f27756g = v;
            return v2;
        }

        public String toString() {
            return this.f27755f + "=" + this.f27756g;
        }

        public Node(Node<K, V> node, K k, Node<K, V> node2, Node<K, V> node3) {
            this.f27750a = node;
            this.f27755f = k;
            this.f27757h = 1;
            this.f27753d = node2;
            this.f27754e = node3;
            node3.f27753d = this;
            node2.f27754e = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Node<K, V> m15321a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return m15319a((LinkedTreeMap<K, V>) obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public Node<K, V> m15318a(Map.Entry<?, ?> entry) {
        Node<K, V> a = m15321a(entry.getKey());
        if (a != null && m15320a(a.f27756g, entry.getValue())) {
            return a;
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m15320a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public final void m15323a(Node<K, V> node, Node<K, V> node2) {
        Node<K, V> node3 = node.f27750a;
        node.f27750a = null;
        if (node2 != null) {
            node2.f27750a = node3;
        }
        if (node3 == null) {
            this.f27741c = node2;
        } else if (node3.f27751b == node) {
            node3.f27751b = node2;
        } else {
            node3.f27752c = node2;
        }
    }

    /* renamed from: b */
    public Node<K, V> m15315b(Object obj) {
        Node<K, V> a = m15321a(obj);
        if (a != null) {
            m15316b(a, true);
        }
        return a;
    }

    /* renamed from: a */
    public final void m15322a(Node<K, V> node, boolean z) {
        while (node != null) {
            Node<K, V> node2 = node.f27751b;
            Node<K, V> node3 = node.f27752c;
            int i = 0;
            int i2 = node2 != null ? node2.f27757h : 0;
            int i3 = node3 != null ? node3.f27757h : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                Node<K, V> node4 = node3.f27751b;
                Node<K, V> node5 = node3.f27752c;
                int i5 = node5 != null ? node5.f27757h : 0;
                if (node4 != null) {
                    i = node4.f27757h;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    m15324a((Node) node);
                } else {
                    m15317b((Node) node3);
                    m15324a((Node) node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                Node<K, V> node6 = node2.f27751b;
                Node<K, V> node7 = node2.f27752c;
                int i7 = node7 != null ? node7.f27757h : 0;
                if (node6 != null) {
                    i = node6.f27757h;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    m15317b((Node) node);
                } else {
                    m15324a((Node) node2);
                    m15317b((Node) node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                node.f27757h = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                node.f27757h = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.f27750a;
        }
    }

    /* renamed from: b */
    public final void m15317b(Node<K, V> node) {
        Node<K, V> node2 = node.f27751b;
        Node<K, V> node3 = node.f27752c;
        Node<K, V> node4 = node2.f27751b;
        Node<K, V> node5 = node2.f27752c;
        node.f27751b = node5;
        if (node5 != null) {
            node5.f27750a = node;
        }
        m15323a((Node) node, (Node) node2);
        node2.f27752c = node;
        node.f27750a = node2;
        int i = 0;
        node.f27757h = Math.max(node3 != null ? node3.f27757h : 0, node5 != null ? node5.f27757h : 0) + 1;
        int i2 = node.f27757h;
        if (node4 != null) {
            i = node4.f27757h;
        }
        node2.f27757h = Math.max(i2, i) + 1;
    }

    /* renamed from: a */
    public final void m15324a(Node<K, V> node) {
        Node<K, V> node2 = node.f27751b;
        Node<K, V> node3 = node.f27752c;
        Node<K, V> node4 = node3.f27751b;
        Node<K, V> node5 = node3.f27752c;
        node.f27752c = node4;
        if (node4 != null) {
            node4.f27750a = node;
        }
        m15323a((Node) node, (Node) node3);
        node3.f27751b = node;
        node.f27750a = node3;
        int i = 0;
        node.f27757h = Math.max(node2 != null ? node2.f27757h : 0, node4 != null ? node4.f27757h : 0) + 1;
        int i2 = node.f27757h;
        if (node5 != null) {
            i = node5.f27757h;
        }
        node3.f27757h = Math.max(i2, i) + 1;
    }
}

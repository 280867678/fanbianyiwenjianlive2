package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes2.dex */
public class LinkedListMultimap<K, V> extends AbstractMultimap<K, V> implements ListMultimap<K, V>, Serializable {

    /* renamed from: e */
    public transient Node<K, V> f25176e;

    /* renamed from: f */
    public transient Node<K, V> f25177f;

    /* renamed from: g */
    public transient Map<K, KeyList<K, V>> f25178g;

    /* renamed from: h */
    public transient int f25179h;

    /* renamed from: i */
    public transient int f25180i;

    /* loaded from: classes2.dex */
    private class DistinctKeyIterator implements Iterator<K> {

        /* renamed from: a */
        public final Set<K> f25183a;

        /* renamed from: b */
        public Node<K, V> f25184b;

        /* renamed from: c */
        public Node<K, V> f25185c;

        /* renamed from: d */
        public int f25186d;

        public DistinctKeyIterator() {
            this.f25183a = Sets.m17750a(LinkedListMultimap.this.keySet().size());
            this.f25184b = LinkedListMultimap.this.f25176e;
            this.f25186d = LinkedListMultimap.this.f25180i;
        }

        /* renamed from: a */
        public final void m18207a() {
            if (LinkedListMultimap.this.f25180i != this.f25186d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m18207a();
            return this.f25184b != null;
        }

        @Override // java.util.Iterator
        public K next() {
            Node<K, V> node;
            m18207a();
            LinkedListMultimap.m18213c(this.f25184b);
            this.f25185c = this.f25184b;
            this.f25183a.add(this.f25185c.f25190a);
            do {
                this.f25184b = this.f25184b.f25192c;
                node = this.f25184b;
                if (node == null) {
                    break;
                }
            } while (!this.f25183a.add(node.f25190a));
            return this.f25185c.f25190a;
        }

        @Override // java.util.Iterator
        public void remove() {
            m18207a();
            CollectPreconditions.m18681a(this.f25185c != null);
            LinkedListMultimap.this.m18209e(this.f25185c.f25190a);
            this.f25185c = null;
            this.f25186d = LinkedListMultimap.this.f25180i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class KeyList<K, V> {

        /* renamed from: a */
        public Node<K, V> f25187a;

        /* renamed from: b */
        public Node<K, V> f25188b;

        /* renamed from: c */
        public int f25189c = 1;

        public KeyList(Node<K, V> node) {
            this.f25187a = node;
            this.f25188b = node;
            node.f25195f = null;
            node.f25194e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Node<K, V> extends AbstractMapEntry<K, V> {

        /* renamed from: a */
        public final K f25190a;

        /* renamed from: b */
        public V f25191b;

        /* renamed from: c */
        public Node<K, V> f25192c;

        /* renamed from: d */
        public Node<K, V> f25193d;

        /* renamed from: e */
        public Node<K, V> f25194e;

        /* renamed from: f */
        public Node<K, V> f25195f;

        public Node(K k, V v) {
            this.f25190a = k;
            this.f25191b = v;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.f25190a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            return this.f25191b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f25191b;
            this.f25191b = v;
            return v2;
        }
    }

    /* loaded from: classes2.dex */
    private class NodeIterator implements ListIterator<Map.Entry<K, V>> {

        /* renamed from: a */
        public int f25196a;

        /* renamed from: b */
        public Node<K, V> f25197b;

        /* renamed from: c */
        public Node<K, V> f25198c;

        /* renamed from: d */
        public Node<K, V> f25199d;

        /* renamed from: e */
        public int f25200e;

        public NodeIterator(int i) {
            this.f25200e = LinkedListMultimap.this.f25180i;
            int size = LinkedListMultimap.this.size();
            Preconditions.m19022b(i, size);
            if (i < size / 2) {
                this.f25197b = LinkedListMultimap.this.f25176e;
                while (true) {
                    i--;
                    if (i <= 0) {
                        break;
                    }
                    next();
                }
            } else {
                this.f25199d = LinkedListMultimap.this.f25177f;
                this.f25196a = size;
                while (true) {
                    i++;
                    if (i >= size) {
                        break;
                    }
                    previous();
                }
            }
            this.f25198c = null;
        }

        /* renamed from: a */
        public final void m18206a() {
            if (LinkedListMultimap.this.f25180i != this.f25200e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object obj) {
            m18204a((Map.Entry) ((Map.Entry) obj));
        }

        /* renamed from: b */
        public void set(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            m18206a();
            return this.f25197b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            m18206a();
            return this.f25199d != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f25196a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f25196a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m18206a();
            CollectPreconditions.m18681a(this.f25198c != null);
            Node<K, V> node = this.f25198c;
            if (node != this.f25197b) {
                this.f25199d = node.f25193d;
                this.f25196a--;
            } else {
                this.f25197b = node.f25192c;
            }
            LinkedListMultimap.this.m18222a((Node) this.f25198c);
            this.f25198c = null;
            this.f25200e = LinkedListMultimap.this.f25180i;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Node<K, V> next() {
            m18206a();
            LinkedListMultimap.m18213c(this.f25197b);
            Node<K, V> node = this.f25197b;
            this.f25198c = node;
            this.f25199d = node;
            this.f25197b = node.f25192c;
            this.f25196a++;
            return this.f25198c;
        }

        @Override // java.util.ListIterator
        public Node<K, V> previous() {
            m18206a();
            LinkedListMultimap.m18213c(this.f25199d);
            Node<K, V> node = this.f25199d;
            this.f25198c = node;
            this.f25197b = node;
            this.f25199d = node.f25193d;
            this.f25196a--;
            return this.f25198c;
        }

        /* renamed from: a */
        public void m18204a(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: a */
        public void m18205a(V v) {
            Preconditions.m19019b(this.f25198c != null);
            this.f25198c.f25191b = v;
        }
    }

    public LinkedListMultimap() {
        this(12);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        this.f25176e = null;
        this.f25177f = null;
        this.f25178g.clear();
        this.f25179h = 0;
        this.f25180i++;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.f25178g.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: f */
    public Iterator<Map.Entry<K, V>> mo17925f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean isEmpty() {
        return this.f25176e == null;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean put(K k, V v) {
        m18216a(k, v, null);
        return true;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f25179h;
    }

    public LinkedListMultimap(int i) {
        this.f25178g = Platform.m17838a(i);
    }

    /* renamed from: d */
    public final List<V> m18211d(Object obj) {
        return Collections.unmodifiableList(Lists.m18198a(new ValueForKeyIterator(obj)));
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public List<V> get(final K k) {
        return new AbstractSequentialList<V>() { // from class: com.google.common.collect.LinkedListMultimap.1
            @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public ListIterator<V> listIterator(int i) {
                return new ValueForKeyIterator(k, i);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                KeyList keyList = (KeyList) LinkedListMultimap.this.f25178g.get(k);
                if (keyList == null) {
                    return 0;
                }
                return keyList.f25189c;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public List<V> values() {
        return (List) super.values();
    }

    /* renamed from: c */
    public static void m18213c(Object obj) {
        if (obj == null) {
            throw new NoSuchElementException();
        }
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* renamed from: b */
    public List<V> mo17666b(Object obj) {
        List<V> d = m18211d(obj);
        m18209e(obj);
        return d;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo17927d() {
        return new Sets.ImprovedAbstractSet<K>() { // from class: com.google.common.collect.LinkedListMultimap.1KeySetImpl
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return LinkedListMultimap.this.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<K> iterator() {
                return new DistinctKeyIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                return !LinkedListMultimap.this.mo17666b(obj).isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return LinkedListMultimap.this.f25178g.size();
            }
        };
    }

    /* renamed from: e */
    public final void m18209e(Object obj) {
        Iterators.m18272b(new ValueForKeyIterator(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ValueForKeyIterator implements ListIterator<V> {

        /* renamed from: a */
        public final Object f25201a;

        /* renamed from: b */
        public int f25202b;

        /* renamed from: c */
        public Node<K, V> f25203c;

        /* renamed from: d */
        public Node<K, V> f25204d;

        /* renamed from: e */
        public Node<K, V> f25205e;

        public ValueForKeyIterator(Object obj) {
            this.f25201a = obj;
            KeyList keyList = (KeyList) LinkedListMultimap.this.f25178g.get(obj);
            this.f25203c = keyList == null ? null : keyList.f25187a;
        }

        @Override // java.util.ListIterator
        public void add(V v) {
            this.f25205e = LinkedListMultimap.this.m18216a(this.f25201a, v, this.f25203c);
            this.f25202b++;
            this.f25204d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f25203c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f25205e != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public V next() {
            LinkedListMultimap.m18213c(this.f25203c);
            Node<K, V> node = this.f25203c;
            this.f25204d = node;
            this.f25205e = node;
            this.f25203c = node.f25194e;
            this.f25202b++;
            return this.f25204d.f25191b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f25202b;
        }

        @Override // java.util.ListIterator
        public V previous() {
            LinkedListMultimap.m18213c(this.f25205e);
            Node<K, V> node = this.f25205e;
            this.f25204d = node;
            this.f25203c = node;
            this.f25205e = node.f25195f;
            this.f25202b--;
            return this.f25204d.f25191b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f25202b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(this.f25204d != null);
            Node<K, V> node = this.f25204d;
            if (node != this.f25203c) {
                this.f25205e = node.f25195f;
                this.f25202b--;
            } else {
                this.f25203c = node.f25194e;
            }
            LinkedListMultimap.this.m18222a((Node) this.f25204d);
            this.f25204d = null;
        }

        @Override // java.util.ListIterator
        public void set(V v) {
            Preconditions.m19019b(this.f25204d != null);
            this.f25204d.f25191b = v;
        }

        public ValueForKeyIterator(Object obj, int i) {
            KeyList keyList = (KeyList) LinkedListMultimap.this.f25178g.get(obj);
            int i2 = keyList == null ? 0 : keyList.f25189c;
            Preconditions.m19022b(i, i2);
            if (i < i2 / 2) {
                this.f25203c = keyList == null ? null : keyList.f25187a;
                while (true) {
                    i--;
                    if (i <= 0) {
                        break;
                    }
                    next();
                }
            } else {
                this.f25205e = keyList == null ? null : keyList.f25188b;
                this.f25202b = i2;
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    previous();
                }
            }
            this.f25201a = obj;
            this.f25204d = null;
        }
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: c */
    public List<Map.Entry<K, V>> mo17928c() {
        return new AbstractSequentialList<Map.Entry<K, V>>() { // from class: com.google.common.collect.LinkedListMultimap.1EntriesImpl
            @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public ListIterator<Map.Entry<K, V>> listIterator(int i) {
                return new NodeIterator(i);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return LinkedListMultimap.this.f25179h;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: e */
    public List<V> mo17926e() {
        return new AbstractSequentialList<V>() { // from class: com.google.common.collect.LinkedListMultimap.1ValuesImpl
            @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public ListIterator<V> listIterator(int i) {
                final NodeIterator nodeIterator = new NodeIterator(i);
                return new TransformedListIterator<Map.Entry<K, V>, V>(nodeIterator) { // from class: com.google.common.collect.LinkedListMultimap.1ValuesImpl.1
                    @Override // com.google.common.collect.TransformedIterator
                    /* renamed from: a */
                    public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                        return m18208a((Map.Entry<K, Object>) obj);
                    }

                    @Override // com.google.common.collect.TransformedListIterator, java.util.ListIterator
                    public void set(V v) {
                        nodeIterator.m18205a((NodeIterator) v);
                    }

                    /* renamed from: a */
                    public V m18208a(Map.Entry<K, V> entry) {
                        return entry.getValue();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return LinkedListMultimap.this.f25179h;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: b */
    public Map<K, Collection<V>> mo17632b() {
        return new Multimaps.AsMap(this);
    }

    /* renamed from: a */
    public final Node<K, V> m18216a(K k, V v, Node<K, V> node) {
        Node<K, V> node2 = new Node<>(k, v);
        if (this.f25176e == null) {
            this.f25177f = node2;
            this.f25176e = node2;
            this.f25178g.put(k, new KeyList<>(node2));
            this.f25180i++;
        } else if (node == null) {
            Node<K, V> node3 = this.f25177f;
            node3.f25192c = node2;
            node2.f25193d = node3;
            this.f25177f = node2;
            KeyList<K, V> keyList = this.f25178g.get(k);
            if (keyList == null) {
                this.f25178g.put(k, new KeyList<>(node2));
                this.f25180i++;
            } else {
                keyList.f25189c++;
                Node<K, V> node4 = keyList.f25188b;
                node4.f25194e = node2;
                node2.f25195f = node4;
                keyList.f25188b = node2;
            }
        } else {
            this.f25178g.get(k).f25189c++;
            node2.f25193d = node.f25193d;
            node2.f25195f = node.f25195f;
            node2.f25192c = node;
            node2.f25194e = node;
            Node<K, V> node5 = node.f25195f;
            if (node5 == null) {
                this.f25178g.get(k).f25187a = node2;
            } else {
                node5.f25194e = node2;
            }
            Node<K, V> node6 = node.f25193d;
            if (node6 == null) {
                this.f25176e = node2;
            } else {
                node6.f25192c = node2;
            }
            node.f25193d = node2;
            node.f25195f = node2;
        }
        this.f25179h++;
        return node2;
    }

    /* renamed from: a */
    public final void m18222a(Node<K, V> node) {
        Node<K, V> node2 = node.f25193d;
        if (node2 != null) {
            node2.f25192c = node.f25192c;
        } else {
            this.f25176e = node.f25192c;
        }
        Node<K, V> node3 = node.f25192c;
        if (node3 != null) {
            node3.f25193d = node.f25193d;
        } else {
            this.f25177f = node.f25193d;
        }
        if (node.f25195f == null && node.f25194e == null) {
            this.f25178g.remove(node.f25190a).f25189c = 0;
            this.f25180i++;
        } else {
            KeyList<K, V> keyList = this.f25178g.get(node.f25190a);
            keyList.f25189c--;
            Node<K, V> node4 = node.f25195f;
            if (node4 == null) {
                keyList.f25187a = node.f25194e;
            } else {
                node4.f25194e = node.f25194e;
            }
            Node<K, V> node5 = node.f25194e;
            if (node5 == null) {
                keyList.f25188b = node.f25195f;
            } else {
                node5.f25195f = node.f25195f;
            }
        }
        this.f25179h--;
    }
}

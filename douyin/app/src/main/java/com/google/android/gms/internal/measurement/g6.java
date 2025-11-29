package com.google.android.gms.internal.measurement;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public class g6<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private final int o0;
    private List<l6> p0;
    private Map<K, V> q0;
    private boolean r0;
    private volatile n6 s0;
    private Map<K, V> t0;
    private volatile h6 u0;

    private g6(int i) {
        this.o0 = i;
        this.p0 = Collections.emptyList();
        this.q0 = Collections.emptyMap();
        this.t0 = Collections.emptyMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <FieldDescriptorType extends x3<FieldDescriptorType>> g6<FieldDescriptorType, Object> b(int i) {
        return new f6(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (this.r0) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> g() {
        f();
        if (this.q0.isEmpty() && !(this.q0 instanceof TreeMap)) {
            this.q0 = new TreeMap();
            this.t0 = ((TreeMap) this.q0).descendingMap();
        }
        return (SortedMap) this.q0;
    }

    public void a() {
        Map<K, V> map;
        Map<K, V> map2;
        if (!this.r0) {
            if (this.q0.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.q0);
            }
            this.q0 = map;
            if (this.t0.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(this.t0);
            }
            this.t0 = map2;
            this.r0 = true;
        }
    }

    public final int c() {
        return this.p0.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        f();
        if (!this.p0.isEmpty()) {
            this.p0.clear();
        }
        if (!this.q0.isEmpty()) {
            this.q0.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a((g6<K, V>) comparable) >= 0 || this.q0.containsKey(comparable);
    }

    public final Iterable<Map.Entry<K, V>> d() {
        if (this.q0.isEmpty()) {
            return k6.a();
        }
        return this.q0.entrySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Set<Map.Entry<K, V>> e() {
        if (this.u0 == null) {
            this.u0 = new h6(this, null);
        }
        return this.u0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.s0 == null) {
            this.s0 = new n6(this, null);
        }
        return this.s0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return super.equals(obj);
        }
        g6 g6Var = (g6) obj;
        int size = size();
        if (size != g6Var.size()) {
            return false;
        }
        int c2 = c();
        if (c2 != g6Var.c()) {
            return entrySet().equals(g6Var.entrySet());
        }
        for (int i = 0; i < c2; i++) {
            if (!a(i).equals(g6Var.a(i))) {
                return false;
            }
        }
        if (c2 != size) {
            return this.q0.equals(g6Var.q0);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a2 = a((g6<K, V>) comparable);
        if (a2 >= 0) {
            return (V) this.p0.get(a2).getValue();
        }
        return this.q0.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int c2 = c();
        int i = 0;
        for (int i2 = 0; i2 < c2; i2++) {
            i += this.p0.get(i2).hashCode();
        }
        return this.q0.size() > 0 ? i + this.q0.hashCode() : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return a((g6<K, V>) ((Comparable) obj), (Comparable) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int a2 = a((g6<K, V>) comparable);
        if (a2 >= 0) {
            return (V) c(a2);
        }
        if (this.q0.isEmpty()) {
            return null;
        }
        return this.q0.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.p0.size() + this.q0.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V c(int i) {
        f();
        V v = (V) this.p0.remove(i).getValue();
        if (!this.q0.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = g().entrySet().iterator();
            this.p0.add(new l6(this, it.next()));
            it.remove();
        }
        return v;
    }

    public final boolean b() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ g6(int i, f6 f6Var) {
        this(i);
    }

    public final Map.Entry<K, V> a(int i) {
        return this.p0.get(i);
    }

    public final V a(K k, V v) {
        f();
        int a2 = a((g6<K, V>) k);
        if (a2 >= 0) {
            return (V) this.p0.get(a2).setValue(v);
        }
        f();
        if (this.p0.isEmpty() && !(this.p0 instanceof ArrayList)) {
            this.p0 = new ArrayList(this.o0);
        }
        int i = -(a2 + 1);
        if (i >= this.o0) {
            return g().put(k, v);
        }
        int size = this.p0.size();
        int i2 = this.o0;
        if (size == i2) {
            l6 remove = this.p0.remove(i2 - 1);
            g().put((K) ((Comparable) remove.getKey()), (V) remove.getValue());
        }
        this.p0.add(i, new l6(this, k, v));
        return null;
    }

    private final int a(K k) {
        int size = this.p0.size() - 1;
        if (size >= 0) {
            int compareTo = k.compareTo((Comparable) this.p0.get(size).getKey());
            if (compareTo > 0) {
                return -(size + 2);
            }
            if (compareTo == 0) {
                return size;
            }
        }
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            int compareTo2 = k.compareTo((Comparable) this.p0.get(i2).getKey());
            if (compareTo2 < 0) {
                size = i2 - 1;
            } else if (compareTo2 <= 0) {
                return i2;
            } else {
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }
}

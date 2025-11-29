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
/* renamed from: com.google.android.gms.internal.measurement.gg */
/* loaded from: classes.dex */
public class C3250gg<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a */
    private final int f20207a;

    /* renamed from: b */
    private List<C3255gl> f20208b;

    /* renamed from: c */
    private Map<K, V> f20209c;

    /* renamed from: d */
    private boolean f20210d;

    /* renamed from: e */
    private volatile C3257gn f20211e;

    /* renamed from: f */
    private Map<K, V> f20212f;

    /* renamed from: g */
    private volatile C3251gh f20213g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <FieldDescriptorType extends AbstractC3180dx<FieldDescriptorType>> C3250gg<FieldDescriptorType, Object> m17717a(int i) {
        return new C3249gf(i);
    }

    private C3250gg(int i) {
        this.f20207a = i;
        this.f20208b = Collections.emptyList();
        this.f20209c = Collections.emptyMap();
        this.f20212f = Collections.emptyMap();
    }

    /* renamed from: a */
    public void mo17718a() {
        Map<K, V> map;
        Map<K, V> map2;
        if (!this.f20210d) {
            if (this.f20209c.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.f20209c);
            }
            this.f20209c = map;
            if (this.f20212f.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(this.f20212f);
            }
            this.f20212f = map2;
            this.f20210d = true;
        }
    }

    /* renamed from: b */
    public final boolean m17712b() {
        return this.f20210d;
    }

    /* renamed from: c */
    public final int m17709c() {
        return this.f20208b.size();
    }

    /* renamed from: b */
    public final Map.Entry<K, V> m17711b(int i) {
        return this.f20208b.get(i);
    }

    /* renamed from: d */
    public final Iterable<Map.Entry<K, V>> m17706d() {
        if (this.f20209c.isEmpty()) {
            return C3254gk.m17700a();
        }
        return this.f20209c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f20208b.size() + this.f20209c.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m17714a((C3250gg<K, V>) comparable) >= 0 || this.f20209c.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a = m17714a((C3250gg<K, V>) comparable);
        if (a >= 0) {
            return (V) this.f20208b.get(a).getValue();
        }
        return this.f20209c.get(comparable);
    }

    /* renamed from: a */
    public final V m17713a(K k, V v) {
        m17703f();
        int a = m17714a((C3250gg<K, V>) k);
        if (a >= 0) {
            return (V) this.f20208b.get(a).setValue(v);
        }
        m17703f();
        if (this.f20208b.isEmpty() && !(this.f20208b instanceof ArrayList)) {
            this.f20208b = new ArrayList(this.f20207a);
        }
        int i = -(a + 1);
        if (i >= this.f20207a) {
            return m17702g().put(k, v);
        }
        int size = this.f20208b.size();
        int i2 = this.f20207a;
        if (size == i2) {
            C3255gl remove = this.f20208b.remove(i2 - 1);
            m17702g().put((K) ((Comparable) remove.getKey()), (V) remove.getValue());
        }
        this.f20208b.add(i, new C3255gl(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m17703f();
        if (!this.f20208b.isEmpty()) {
            this.f20208b.clear();
        }
        if (!this.f20209c.isEmpty()) {
            this.f20209c.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m17703f();
        Comparable comparable = (Comparable) obj;
        int a = m17714a((C3250gg<K, V>) comparable);
        if (a >= 0) {
            return (V) m17708c(a);
        }
        if (this.f20209c.isEmpty()) {
            return null;
        }
        return this.f20209c.remove(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final V m17708c(int i) {
        m17703f();
        V v = (V) this.f20208b.remove(i).getValue();
        if (!this.f20209c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m17702g().entrySet().iterator();
            this.f20208b.add(new C3255gl(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* renamed from: a */
    private final int m17714a(K k) {
        int size = this.f20208b.size() - 1;
        if (size >= 0) {
            int compareTo = k.compareTo((Comparable) this.f20208b.get(size).getKey());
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
            int compareTo2 = k.compareTo((Comparable) this.f20208b.get(i2).getKey());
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

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f20211e == null) {
            this.f20211e = new C3257gn(this, null);
        }
        return this.f20211e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final Set<Map.Entry<K, V>> m17704e() {
        if (this.f20213g == null) {
            this.f20213g = new C3251gh(this, null);
        }
        return this.f20213g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m17703f() {
        if (this.f20210d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: g */
    private final SortedMap<K, V> m17702g() {
        m17703f();
        if (this.f20209c.isEmpty() && !(this.f20209c instanceof TreeMap)) {
            this.f20209c = new TreeMap();
            this.f20212f = ((TreeMap) this.f20209c).descendingMap();
        }
        return (SortedMap) this.f20209c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3250gg)) {
            return super.equals(obj);
        }
        C3250gg ggVar = (C3250gg) obj;
        int size = size();
        if (size != ggVar.size()) {
            return false;
        }
        int c = m17709c();
        if (c != ggVar.m17709c()) {
            return entrySet().equals(ggVar.entrySet());
        }
        for (int i = 0; i < c; i++) {
            if (!m17711b(i).equals(ggVar.m17711b(i))) {
                return false;
            }
        }
        if (c != size) {
            return this.f20209c.equals(ggVar.f20209c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int c = m17709c();
        int i = 0;
        for (int i2 = 0; i2 < c; i2++) {
            i += this.f20208b.get(i2).hashCode();
        }
        return this.f20209c.size() > 0 ? i + this.f20209c.hashCode() : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return m17713a((C3250gg<K, V>) ((Comparable) obj), (Comparable) obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3250gg(int i, C3249gf gfVar) {
        this(i);
    }
}

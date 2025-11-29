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
public class C3613gg<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a */
    private final int f22233a;

    /* renamed from: b */
    private List<C3618gl> f22234b;

    /* renamed from: c */
    private Map<K, V> f22235c;

    /* renamed from: d */
    private boolean f22236d;

    /* renamed from: e */
    private volatile C3620gn f22237e;

    /* renamed from: f */
    private Map<K, V> f22238f;

    /* renamed from: g */
    private volatile C3614gh f22239g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <FieldDescriptorType extends AbstractC3543dx<FieldDescriptorType>> C3613gg<FieldDescriptorType, Object> m20302a(int i) {
        return new C3612gf(i);
    }

    private C3613gg(int i) {
        this.f22233a = i;
        this.f22234b = Collections.emptyList();
        this.f22235c = Collections.emptyMap();
        this.f22238f = Collections.emptyMap();
    }

    /* renamed from: a */
    public void mo20303a() {
        Map<K, V> map;
        Map<K, V> map2;
        if (!this.f22236d) {
            if (this.f22235c.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.f22235c);
            }
            this.f22235c = map;
            if (this.f22238f.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(this.f22238f);
            }
            this.f22238f = map2;
            this.f22236d = true;
        }
    }

    /* renamed from: b */
    public final boolean m20297b() {
        return this.f22236d;
    }

    /* renamed from: c */
    public final int m20294c() {
        return this.f22234b.size();
    }

    /* renamed from: b */
    public final Map.Entry<K, V> m20296b(int i) {
        return this.f22234b.get(i);
    }

    /* renamed from: d */
    public final Iterable<Map.Entry<K, V>> m20291d() {
        if (this.f22235c.isEmpty()) {
            return C3617gk.m20285a();
        }
        return this.f22235c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f22234b.size() + this.f22235c.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m20299a((C3613gg<K, V>) comparable) >= 0 || this.f22235c.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a = m20299a((C3613gg<K, V>) comparable);
        if (a >= 0) {
            return (V) this.f22234b.get(a).getValue();
        }
        return this.f22235c.get(comparable);
    }

    /* renamed from: a */
    public final V m20298a(K k, V v) {
        m20288f();
        int a = m20299a((C3613gg<K, V>) k);
        if (a >= 0) {
            return (V) this.f22234b.get(a).setValue(v);
        }
        m20288f();
        if (this.f22234b.isEmpty() && !(this.f22234b instanceof ArrayList)) {
            this.f22234b = new ArrayList(this.f22233a);
        }
        int i = -(a + 1);
        if (i >= this.f22233a) {
            return m20287g().put(k, v);
        }
        int size = this.f22234b.size();
        int i2 = this.f22233a;
        if (size == i2) {
            C3618gl remove = this.f22234b.remove(i2 - 1);
            m20287g().put((K) ((Comparable) remove.getKey()), (V) remove.getValue());
        }
        this.f22234b.add(i, new C3618gl(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m20288f();
        if (!this.f22234b.isEmpty()) {
            this.f22234b.clear();
        }
        if (!this.f22235c.isEmpty()) {
            this.f22235c.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m20288f();
        Comparable comparable = (Comparable) obj;
        int a = m20299a((C3613gg<K, V>) comparable);
        if (a >= 0) {
            return (V) m20293c(a);
        }
        if (this.f22235c.isEmpty()) {
            return null;
        }
        return this.f22235c.remove(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final V m20293c(int i) {
        m20288f();
        V v = (V) this.f22234b.remove(i).getValue();
        if (!this.f22235c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m20287g().entrySet().iterator();
            this.f22234b.add(new C3618gl(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* renamed from: a */
    private final int m20299a(K k) {
        int size = this.f22234b.size() - 1;
        if (size >= 0) {
            int compareTo = k.compareTo((Comparable) this.f22234b.get(size).getKey());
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
            int compareTo2 = k.compareTo((Comparable) this.f22234b.get(i2).getKey());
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
        if (this.f22237e == null) {
            this.f22237e = new C3620gn(this, null);
        }
        return this.f22237e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final Set<Map.Entry<K, V>> m20289e() {
        if (this.f22239g == null) {
            this.f22239g = new C3614gh(this, null);
        }
        return this.f22239g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m20288f() {
        if (this.f22236d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: g */
    private final SortedMap<K, V> m20287g() {
        m20288f();
        if (this.f22235c.isEmpty() && !(this.f22235c instanceof TreeMap)) {
            this.f22235c = new TreeMap();
            this.f22238f = ((TreeMap) this.f22235c).descendingMap();
        }
        return (SortedMap) this.f22235c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3613gg)) {
            return super.equals(obj);
        }
        C3613gg ggVar = (C3613gg) obj;
        int size = size();
        if (size != ggVar.size()) {
            return false;
        }
        int c = m20294c();
        if (c != ggVar.m20294c()) {
            return entrySet().equals(ggVar.entrySet());
        }
        for (int i = 0; i < c; i++) {
            if (!m20296b(i).equals(ggVar.m20296b(i))) {
                return false;
            }
        }
        if (c != size) {
            return this.f22235c.equals(ggVar.f22235c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int c = m20294c();
        int i = 0;
        for (int i2 = 0; i2 < c; i2++) {
            i += this.f22234b.get(i2).hashCode();
        }
        return this.f22235c.size() > 0 ? i + this.f22235c.hashCode() : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return m20298a((C3613gg<K, V>) ((Comparable) obj), (Comparable) obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3613gg(int i, C3612gf gfVar) {
        this(i);
    }
}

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

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zzka<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* renamed from: a */
    public final int f20755a;

    /* renamed from: b */
    public List<zzkf> f20756b;

    /* renamed from: c */
    public Map<K, V> f20757c;

    /* renamed from: d */
    public boolean f20758d;

    /* renamed from: e */
    public volatile zzkh f20759e;

    /* renamed from: f */
    public Map<K, V> f20760f;

    /* renamed from: g */
    public volatile zzkb f20761g;

    public zzka(int i) {
        this.f20755a = i;
        this.f20756b = Collections.emptyList();
        this.f20757c = Collections.emptyMap();
        this.f20760f = Collections.emptyMap();
    }

    /* renamed from: a */
    public static <FieldDescriptorType extends zzhq<FieldDescriptorType>> zzka<FieldDescriptorType, Object> m23288a(int i) {
        return new zzjz(i);
    }

    /* renamed from: b */
    public final boolean m23283b() {
        return this.f20758d;
    }

    /* renamed from: c */
    public final int m23280c() {
        return this.f20756b.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m23274f();
        if (!this.f20756b.isEmpty()) {
            this.f20756b.clear();
        }
        if (!this.f20757c.isEmpty()) {
            this.f20757c.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m23285a((zzka<K, V>) comparable) >= 0 || this.f20757c.containsKey(comparable);
    }

    /* renamed from: d */
    public final Iterable<Map.Entry<K, V>> m23277d() {
        if (this.f20757c.isEmpty()) {
            return zzke.m23271a();
        }
        return this.f20757c.entrySet();
    }

    /* renamed from: e */
    public final Set<Map.Entry<K, V>> m23275e() {
        if (this.f20761g == null) {
            this.f20761g = new zzkb(this, null);
        }
        return this.f20761g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f20759e == null) {
            this.f20759e = new zzkh(this, null);
        }
        return this.f20759e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzka)) {
            return super.equals(obj);
        }
        zzka zzkaVar = (zzka) obj;
        int size = size();
        if (size != zzkaVar.size()) {
            return false;
        }
        int c = m23280c();
        if (c != zzkaVar.m23280c()) {
            return entrySet().equals(zzkaVar.entrySet());
        }
        for (int i = 0; i < c; i++) {
            if (!m23282b(i).equals(zzkaVar.m23282b(i))) {
                return false;
            }
        }
        if (c != size) {
            return this.f20757c.equals(zzkaVar.f20757c);
        }
        return true;
    }

    /* renamed from: f */
    public final void m23274f() {
        if (this.f20758d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: g */
    public final SortedMap<K, V> m23273g() {
        m23274f();
        if (this.f20757c.isEmpty() && !(this.f20757c instanceof TreeMap)) {
            this.f20757c = new TreeMap();
            this.f20760f = ((TreeMap) this.f20757c).descendingMap();
        }
        return (SortedMap) this.f20757c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a = m23285a((zzka<K, V>) comparable);
        if (a >= 0) {
            return (V) this.f20756b.get(a).getValue();
        }
        return this.f20757c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int c = m23280c();
        int i = 0;
        for (int i2 = 0; i2 < c; i2++) {
            i += this.f20756b.get(i2).hashCode();
        }
        return this.f20757c.size() > 0 ? i + this.f20757c.hashCode() : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return m23284a((zzka<K, V>) ((Comparable) obj), (Comparable) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m23274f();
        Comparable comparable = (Comparable) obj;
        int a = m23285a((zzka<K, V>) comparable);
        if (a >= 0) {
            return (V) m23279c(a);
        }
        if (this.f20757c.isEmpty()) {
            return null;
        }
        return this.f20757c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f20756b.size() + this.f20757c.size();
    }

    /* renamed from: a */
    public void mo23289a() {
        Map<K, V> map;
        Map<K, V> map2;
        if (!this.f20758d) {
            if (this.f20757c.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = Collections.unmodifiableMap(this.f20757c);
            }
            this.f20757c = map;
            if (this.f20760f.isEmpty()) {
                map2 = Collections.emptyMap();
            } else {
                map2 = Collections.unmodifiableMap(this.f20760f);
            }
            this.f20760f = map2;
            this.f20758d = true;
        }
    }

    /* renamed from: b */
    public final Map.Entry<K, V> m23282b(int i) {
        return this.f20756b.get(i);
    }

    /* renamed from: c */
    public final V m23279c(int i) {
        m23274f();
        V v = (V) this.f20756b.remove(i).getValue();
        if (!this.f20757c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m23273g().entrySet().iterator();
            this.f20756b.add(new zzkf(this, it.next()));
            it.remove();
        }
        return v;
    }

    public /* synthetic */ zzka(int i, zzjz zzjzVar) {
        this(i);
    }

    /* renamed from: a */
    public final V m23284a(K k, V v) {
        m23274f();
        int a = m23285a((zzka<K, V>) k);
        if (a >= 0) {
            return (V) this.f20756b.get(a).setValue(v);
        }
        m23274f();
        if (this.f20756b.isEmpty() && !(this.f20756b instanceof ArrayList)) {
            this.f20756b = new ArrayList(this.f20755a);
        }
        int i = -(a + 1);
        if (i >= this.f20755a) {
            return m23273g().put(k, v);
        }
        int size = this.f20756b.size();
        int i2 = this.f20755a;
        if (size == i2) {
            zzkf remove = this.f20756b.remove(i2 - 1);
            m23273g().put((K) remove.getKey(), (V) remove.getValue());
        }
        this.f20756b.add(i, new zzkf(this, k, v));
        return null;
    }

    /* renamed from: a */
    public final int m23285a(K k) {
        int size = this.f20756b.size() - 1;
        if (size >= 0) {
            int compareTo = k.compareTo((Comparable) this.f20756b.get(size).getKey());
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
            int compareTo2 = k.compareTo((Comparable) this.f20756b.get(i2).getKey());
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

package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p184b.AbstractC2709o;

/* renamed from: c.i.b.b.s */
/* loaded from: classes.dex */
public abstract class AbstractC2724s<K, V> implements Map<K, V>, Serializable {

    /* renamed from: a */
    static final Map.Entry<?, ?>[] f12118a = new Map.Entry[0];
    @LazyInit

    /* renamed from: b */
    private transient AbstractC2732u<Map.Entry<K, V>> f12119b;
    @RetainedWith
    @LazyInit

    /* renamed from: c */
    private transient AbstractC2732u<K> f12120c;
    @RetainedWith
    @LazyInit

    /* renamed from: d */
    private transient AbstractC2709o<V> f12121d;

    /* renamed from: c.i.b.b.s$a */
    /* loaded from: classes.dex */
    public static class C2725a<K, V> {
        @MonotonicNonNullDecl

        /* renamed from: a */
        Comparator<? super V> f12122a;

        /* renamed from: b */
        Object[] f12123b;

        /* renamed from: c */
        int f12124c;

        /* renamed from: d */
        boolean f12125d;

        public C2725a() {
            this(4);
        }

        public C2725a(int i) {
            this.f12123b = new Object[i * 2];
            this.f12124c = 0;
            this.f12125d = false;
        }

        /* renamed from: b */
        private void m13373b(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f12123b;
            if (i2 > objArr.length) {
                this.f12123b = Arrays.copyOf(objArr, AbstractC2709o.AbstractC2711b.m13314a(objArr.length, i2));
                this.f12125d = false;
            }
        }

        /* renamed from: a */
        public AbstractC2724s<K, V> mo9778a() {
            mo9782f();
            this.f12125d = true;
            return C2700l0.m13271l(this.f12124c, this.f12123b);
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C2725a<K, V> mo9779c(K k, V v) {
            m13373b(this.f12124c + 1);
            C2681h.m13189a(k, v);
            Object[] objArr = this.f12123b;
            int i = this.f12124c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.f12124c = i + 1;
            return this;
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2725a<K, V> mo9780d(Map.Entry<? extends K, ? extends V> entry) {
            return mo9779c(entry.getKey(), entry.getValue());
        }

        @CanIgnoreReturnValue
        /* renamed from: e */
        public C2725a<K, V> mo9781e(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m13373b(this.f12124c + ((Collection) iterable).size());
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                mo9780d(entry);
            }
            return this;
        }

        /* renamed from: f */
        void mo9782f() {
            int i;
            if (this.f12122a != null) {
                if (this.f12125d) {
                    this.f12123b = Arrays.copyOf(this.f12123b, this.f12124c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f12124c];
                int i2 = 0;
                while (true) {
                    i = this.f12124c;
                    if (i2 >= i) {
                        break;
                    }
                    Object[] objArr = this.f12123b;
                    int i3 = i2 * 2;
                    entryArr[i2] = new AbstractMap.SimpleImmutableEntry(objArr[i3], objArr[i3 + 1]);
                    i2++;
                }
                Arrays.sort(entryArr, 0, i, AbstractC2684i0.m13198a(this.f12122a).mo9634e(C2637a0.m13096j()));
                for (int i4 = 0; i4 < this.f12124c; i4++) {
                    int i5 = i4 * 2;
                    this.f12123b[i5] = entryArr[i4].getKey();
                    this.f12123b[i5 + 1] = entryArr[i4].getValue();
                }
            }
        }
    }

    /* renamed from: a */
    public static <K, V> C2725a<K, V> m13362a() {
        return new C2725a<>();
    }

    /* renamed from: b */
    public static <K, V> AbstractC2724s<K, V> m13363b(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C2725a c2725a = new C2725a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        c2725a.mo9781e(iterable);
        return c2725a.mo9778a();
    }

    /* renamed from: c */
    public static <K, V> AbstractC2724s<K, V> m13364c(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC2724s) && !(map instanceof SortedMap)) {
            AbstractC2724s<K, V> abstractC2724s = (AbstractC2724s) map;
            if (!abstractC2724s.mo9700h()) {
                return abstractC2724s;
            }
        }
        return m13363b(map.entrySet());
    }

    /* renamed from: j */
    public static <K, V> AbstractC2724s<K, V> m13365j() {
        return (AbstractC2724s<K, V>) C2700l0.f12081e;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        return values().contains(obj);
    }

    /* renamed from: d */
    abstract AbstractC2732u<Map.Entry<K, V>> mo9696d();

    /* renamed from: e */
    abstract AbstractC2732u<K> mo9697e();

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        return C2637a0.m13088b(this, obj);
    }

    /* renamed from: f */
    abstract AbstractC2709o<V> mo9698f();

    @Override // java.util.Map
    /* renamed from: g */
    public AbstractC2732u<Map.Entry<K, V>> entrySet() {
        AbstractC2732u<Map.Entry<K, V>> abstractC2732u = this.f12119b;
        if (abstractC2732u == null) {
            AbstractC2732u<Map.Entry<K, V>> mo9696d = mo9696d();
            this.f12119b = mo9696d;
            return mo9696d;
        }
        return abstractC2732u;
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    /* renamed from: h */
    abstract boolean mo9700h();

    @Override // java.util.Map
    public int hashCode() {
        return C2714p0.m13317b(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i */
    public AbstractC2732u<K> keySet() {
        AbstractC2732u<K> abstractC2732u = this.f12120c;
        if (abstractC2732u == null) {
            AbstractC2732u<K> mo9697e = mo9697e();
            this.f12120c = mo9697e;
            return mo9697e;
        }
        return abstractC2732u;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* renamed from: k */
    public AbstractC2709o<V> values() {
        AbstractC2709o<V> abstractC2709o = this.f12121d;
        if (abstractC2709o == null) {
            AbstractC2709o<V> mo9698f = mo9698f();
            this.f12121d = mo9698f;
            return mo9698f;
        }
        return abstractC2709o;
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CanIgnoreReturnValue
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C2637a0.m13095i(this);
    }
}

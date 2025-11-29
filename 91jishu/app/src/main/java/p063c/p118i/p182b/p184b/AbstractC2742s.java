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
import p063c.p118i.p182b.p184b.AbstractC2727o;

/* renamed from: c.i.b.b.s */
/* loaded from: classes.dex */
public abstract class AbstractC2742s<K, V> implements Map<K, V>, Serializable {

    /* renamed from: a */
    static final Map.Entry<?, ?>[] f12124a = new Map.Entry[0];
    @LazyInit

    /* renamed from: b */
    private transient AbstractC2750u<Map.Entry<K, V>> f12125b;
    @RetainedWith
    @LazyInit

    /* renamed from: c */
    private transient AbstractC2750u<K> f12126c;
    @RetainedWith
    @LazyInit

    /* renamed from: d */
    private transient AbstractC2727o<V> f12127d;

    /* renamed from: c.i.b.b.s$a */
    /* loaded from: classes.dex */
    public static class C2743a<K, V> {
        @MonotonicNonNullDecl

        /* renamed from: a */
        Comparator<? super V> f12128a;

        /* renamed from: b */
        Object[] f12129b;

        /* renamed from: c */
        int f12130c;

        /* renamed from: d */
        boolean f12131d;

        public C2743a() {
            this(4);
        }

        public C2743a(int i) {
            this.f12129b = new Object[i * 2];
            this.f12130c = 0;
            this.f12131d = false;
        }

        /* renamed from: b */
        private void m16166b(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f12129b;
            if (i2 > objArr.length) {
                this.f12129b = Arrays.copyOf(objArr, AbstractC2727o.AbstractC2729b.m16215a(objArr.length, i2));
                this.f12131d = false;
            }
        }

        /* renamed from: a */
        public AbstractC2742s<K, V> m16167a() {
            m16162f();
            this.f12131d = true;
            return C2718l0.m16228l(this.f12130c, this.f12129b);
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C2743a<K, V> m16165c(K k, V v) {
            m16166b(this.f12130c + 1);
            C2699h.m16289a(k, v);
            Object[] objArr = this.f12129b;
            int i = this.f12130c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.f12130c = i + 1;
            return this;
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2743a<K, V> m16164d(Map.Entry<? extends K, ? extends V> entry) {
            return m16165c(entry.getKey(), entry.getValue());
        }

        @CanIgnoreReturnValue
        /* renamed from: e */
        public C2743a<K, V> m16163e(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m16166b(this.f12130c + ((Collection) iterable).size());
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                m16164d(entry);
            }
            return this;
        }

        /* renamed from: f */
        void m16162f() {
            int i;
            if (this.f12128a != null) {
                if (this.f12131d) {
                    this.f12129b = Arrays.copyOf(this.f12129b, this.f12130c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f12130c];
                int i2 = 0;
                while (true) {
                    i = this.f12130c;
                    if (i2 >= i) {
                        break;
                    }
                    Object[] objArr = this.f12129b;
                    int i3 = i2 * 2;
                    entryArr[i2] = new AbstractMap.SimpleImmutableEntry(objArr[i3], objArr[i3 + 1]);
                    i2++;
                }
                Arrays.sort(entryArr, 0, i, AbstractC2702i0.m16280a(this.f12128a).m16276e(C2655a0.m16356j()));
                for (int i4 = 0; i4 < this.f12130c; i4++) {
                    int i5 = i4 * 2;
                    this.f12129b[i5] = entryArr[i4].getKey();
                    this.f12129b[i5 + 1] = entryArr[i4].getValue();
                }
            }
        }
    }

    /* renamed from: a */
    public static <K, V> C2743a<K, V> m16178a() {
        return new C2743a<>();
    }

    /* renamed from: b */
    public static <K, V> AbstractC2742s<K, V> m16177b(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C2743a c2743a = new C2743a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        c2743a.m16163e(iterable);
        return c2743a.m16167a();
    }

    /* renamed from: c */
    public static <K, V> AbstractC2742s<K, V> m16176c(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC2742s) && !(map instanceof SortedMap)) {
            AbstractC2742s<K, V> abstractC2742s = (AbstractC2742s) map;
            if (!abstractC2742s.mo16171h()) {
                return abstractC2742s;
            }
        }
        return m16177b(map.entrySet());
    }

    /* renamed from: j */
    public static <K, V> AbstractC2742s<K, V> m16169j() {
        return (AbstractC2742s<K, V>) C2718l0.f12087e;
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
    abstract AbstractC2750u<Map.Entry<K, V>> mo16175d();

    /* renamed from: e */
    abstract AbstractC2750u<K> mo16174e();

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        return C2655a0.m16364b(this, obj);
    }

    /* renamed from: f */
    abstract AbstractC2727o<V> mo16173f();

    @Override // java.util.Map
    /* renamed from: g */
    public AbstractC2750u<Map.Entry<K, V>> entrySet() {
        AbstractC2750u<Map.Entry<K, V>> abstractC2750u = this.f12125b;
        if (abstractC2750u == null) {
            AbstractC2750u<Map.Entry<K, V>> mo16175d = mo16175d();
            this.f12125b = mo16175d;
            return mo16175d;
        }
        return abstractC2750u;
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    /* renamed from: h */
    abstract boolean mo16171h();

    @Override // java.util.Map
    public int hashCode() {
        return C2732p0.m16212b(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i */
    public AbstractC2750u<K> keySet() {
        AbstractC2750u<K> abstractC2750u = this.f12126c;
        if (abstractC2750u == null) {
            AbstractC2750u<K> mo16174e = mo16174e();
            this.f12126c = mo16174e;
            return mo16174e;
        }
        return abstractC2750u;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* renamed from: k */
    public AbstractC2727o<V> values() {
        AbstractC2727o<V> abstractC2727o = this.f12127d;
        if (abstractC2727o == null) {
            AbstractC2727o<V> mo16173f = mo16173f();
            this.f12127d = mo16173f;
            return mo16173f;
        }
        return abstractC2727o;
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
        return C2655a0.m16357i(this);
    }
}

package p063c.p120j.p184b.p186b;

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
import p063c.p120j.p184b.p186b.AbstractC2751o;

/* renamed from: c.j.b.b.s */
/* loaded from: classes.dex */
public abstract class AbstractC2766s<K, V> implements Map<K, V>, Serializable {

    /* renamed from: a */
    static final Map.Entry<?, ?>[] f12152a = new Map.Entry[0];
    @LazyInit

    /* renamed from: b */
    private transient AbstractC2774u<Map.Entry<K, V>> f12153b;
    @RetainedWith
    @LazyInit

    /* renamed from: c */
    private transient AbstractC2774u<K> f12154c;
    @RetainedWith
    @LazyInit

    /* renamed from: d */
    private transient AbstractC2751o<V> f12155d;

    /* renamed from: c.j.b.b.s$a */
    /* loaded from: classes.dex */
    public static class C2767a<K, V> {
        @MonotonicNonNullDecl

        /* renamed from: a */
        Comparator<? super V> f12156a;

        /* renamed from: b */
        Object[] f12157b;

        /* renamed from: c */
        int f12158c;

        /* renamed from: d */
        boolean f12159d;

        public C2767a() {
            this(4);
        }

        public C2767a(int i) {
            this.f12157b = new Object[i * 2];
            this.f12158c = 0;
            this.f12159d = false;
        }

        /* renamed from: b */
        private void m17173b(int i) {
            int i2 = i * 2;
            Object[] objArr = this.f12157b;
            if (i2 > objArr.length) {
                this.f12157b = Arrays.copyOf(objArr, AbstractC2751o.AbstractC2753b.m17222a(objArr.length, i2));
                this.f12159d = false;
            }
        }

        /* renamed from: a */
        public AbstractC2766s<K, V> m17174a() {
            m17169f();
            this.f12159d = true;
            return C2742l0.m17235l(this.f12158c, this.f12157b);
        }

        @CanIgnoreReturnValue
        /* renamed from: c */
        public C2767a<K, V> m17172c(K k, V v) {
            m17173b(this.f12158c + 1);
            C2723h.m17296a(k, v);
            Object[] objArr = this.f12157b;
            int i = this.f12158c;
            objArr[i * 2] = k;
            objArr[(i * 2) + 1] = v;
            this.f12158c = i + 1;
            return this;
        }

        @CanIgnoreReturnValue
        /* renamed from: d */
        public C2767a<K, V> m17171d(Map.Entry<? extends K, ? extends V> entry) {
            return m17172c(entry.getKey(), entry.getValue());
        }

        @CanIgnoreReturnValue
        /* renamed from: e */
        public C2767a<K, V> m17170e(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m17173b(this.f12158c + ((Collection) iterable).size());
            }
            for (Map.Entry<? extends K, ? extends V> entry : iterable) {
                m17171d(entry);
            }
            return this;
        }

        /* renamed from: f */
        void m17169f() {
            int i;
            if (this.f12156a != null) {
                if (this.f12159d) {
                    this.f12157b = Arrays.copyOf(this.f12157b, this.f12158c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f12158c];
                int i2 = 0;
                while (true) {
                    i = this.f12158c;
                    if (i2 >= i) {
                        break;
                    }
                    Object[] objArr = this.f12157b;
                    int i3 = i2 * 2;
                    entryArr[i2] = new AbstractMap.SimpleImmutableEntry(objArr[i3], objArr[i3 + 1]);
                    i2++;
                }
                Arrays.sort(entryArr, 0, i, AbstractC2726i0.m17287a(this.f12156a).m17283e(C2679a0.m17363j()));
                for (int i4 = 0; i4 < this.f12158c; i4++) {
                    int i5 = i4 * 2;
                    this.f12157b[i5] = entryArr[i4].getKey();
                    this.f12157b[i5 + 1] = entryArr[i4].getValue();
                }
            }
        }
    }

    /* renamed from: a */
    public static <K, V> C2767a<K, V> m17185a() {
        return new C2767a<>();
    }

    /* renamed from: b */
    public static <K, V> AbstractC2766s<K, V> m17184b(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        C2767a c2767a = new C2767a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        c2767a.m17170e(iterable);
        return c2767a.m17174a();
    }

    /* renamed from: c */
    public static <K, V> AbstractC2766s<K, V> m17183c(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC2766s) && !(map instanceof SortedMap)) {
            AbstractC2766s<K, V> abstractC2766s = (AbstractC2766s) map;
            if (!abstractC2766s.mo17178h()) {
                return abstractC2766s;
            }
        }
        return m17184b(map.entrySet());
    }

    /* renamed from: j */
    public static <K, V> AbstractC2766s<K, V> m17176j() {
        return (AbstractC2766s<K, V>) C2742l0.f12115e;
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
    abstract AbstractC2774u<Map.Entry<K, V>> mo17182d();

    /* renamed from: e */
    abstract AbstractC2774u<K> mo17181e();

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        return C2679a0.m17371b(this, obj);
    }

    /* renamed from: f */
    abstract AbstractC2751o<V> mo17180f();

    @Override // java.util.Map
    /* renamed from: g */
    public AbstractC2774u<Map.Entry<K, V>> entrySet() {
        AbstractC2774u<Map.Entry<K, V>> abstractC2774u = this.f12153b;
        if (abstractC2774u == null) {
            AbstractC2774u<Map.Entry<K, V>> mo17182d = mo17182d();
            this.f12153b = mo17182d;
            return mo17182d;
        }
        return abstractC2774u;
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    /* renamed from: h */
    abstract boolean mo17178h();

    @Override // java.util.Map
    public int hashCode() {
        return C2756p0.m17219b(entrySet());
    }

    @Override // java.util.Map
    /* renamed from: i */
    public AbstractC2774u<K> keySet() {
        AbstractC2774u<K> abstractC2774u = this.f12154c;
        if (abstractC2774u == null) {
            AbstractC2774u<K> mo17181e = mo17181e();
            this.f12154c = mo17181e;
            return mo17181e;
        }
        return abstractC2774u;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* renamed from: k */
    public AbstractC2751o<V> values() {
        AbstractC2751o<V> abstractC2751o = this.f12155d;
        if (abstractC2751o == null) {
            AbstractC2751o<V> mo17180f = mo17180f();
            this.f12155d = mo17180f;
            return mo17180f;
        }
        return abstractC2751o;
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
        return C2679a0.m17364i(this);
    }
}

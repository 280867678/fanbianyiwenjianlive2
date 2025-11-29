package p063c.p118i.p182b.p184b;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2644f;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.j */
/* loaded from: classes.dex */
public class C2703j<K, V> extends AbstractMap<K, V> implements Serializable {
    @MonotonicNonNullDecl

    /* renamed from: a */
    private transient int[] f12055a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    transient long[] f12056b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    transient Object[] f12057c;
    @MonotonicNonNullDecl

    /* renamed from: d */
    transient Object[] f12058d;

    /* renamed from: e */
    transient float f12059e;

    /* renamed from: f */
    transient int f12060f;

    /* renamed from: g */
    private transient int f12061g;

    /* renamed from: h */
    private transient int f12062h;
    @MonotonicNonNullDecl

    /* renamed from: i */
    private transient Set<K> f12063i;
    @MonotonicNonNullDecl

    /* renamed from: j */
    private transient Set<Map.Entry<K, V>> f12064j;
    @MonotonicNonNullDecl

    /* renamed from: k */
    private transient Collection<V> f12065k;

    /* renamed from: c.i.b.b.j$a */
    /* loaded from: classes.dex */
    public class C2704a extends C2703j<K, V>.AbstractC2708e<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2704a() {
            super(r2, null);
            C2703j.this = r2;
        }

        @Override // p063c.p118i.p182b.p184b.C2703j.AbstractC2708e
        /* renamed from: b */
        K mo16244b(int i) {
            return (K) C2703j.this.f12057c[i];
        }
    }

    /* renamed from: c.i.b.b.j$b */
    /* loaded from: classes.dex */
    public class C2705b extends C2703j<K, V>.AbstractC2708e<Map.Entry<K, V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2705b() {
            super(r2, null);
            C2703j.this = r2;
        }

        @Override // p063c.p118i.p182b.p184b.C2703j.AbstractC2708e
        /* renamed from: c */
        public Map.Entry<K, V> mo16244b(int i) {
            return new C2710g(i);
        }
    }

    /* renamed from: c.i.b.b.j$c */
    /* loaded from: classes.dex */
    public class C2706c extends C2703j<K, V>.AbstractC2708e<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2706c() {
            super(r2, null);
            C2703j.this = r2;
        }

        @Override // p063c.p118i.p182b.p184b.C2703j.AbstractC2708e
        /* renamed from: b */
        V mo16244b(int i) {
            return (V) C2703j.this.f12058d[i];
        }
    }

    /* renamed from: c.i.b.b.j$d */
    /* loaded from: classes.dex */
    public class C2707d extends AbstractSet<Map.Entry<K, V>> {
        C2707d() {
            C2703j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2703j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int m16257p = C2703j.this.m16257p(entry.getKey());
                return m16257p != -1 && C2644f.m16396a(C2703j.this.f12058d[m16257p], entry.getValue());
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C2703j.this.m16263j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int m16257p = C2703j.this.m16257p(entry.getKey());
                if (m16257p == -1 || !C2644f.m16396a(C2703j.this.f12058d[m16257p], entry.getValue())) {
                    return false;
                }
                C2703j.this.m16249x(m16257p);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2703j.this.f12062h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.j$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC2708e<T> implements Iterator<T> {

        /* renamed from: a */
        int f12070a;

        /* renamed from: b */
        int f12071b;

        /* renamed from: c */
        int f12072c;

        private AbstractC2708e() {
            C2703j.this = r2;
            this.f12070a = r2.f12060f;
            this.f12071b = r2.m16262k();
            this.f12072c = -1;
        }

        /* synthetic */ AbstractC2708e(C2703j c2703j, C2704a c2704a) {
            this();
        }

        /* renamed from: a */
        private void m16245a() {
            if (C2703j.this.f12060f == this.f12070a) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        /* renamed from: b */
        abstract T mo16244b(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12071b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m16245a();
            if (hasNext()) {
                int i = this.f12071b;
                this.f12072c = i;
                T mo16244b = mo16244b(i);
                this.f12071b = C2703j.this.m16259n(this.f12071b);
                return mo16244b;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            m16245a();
            C2699h.m16287c(this.f12072c >= 0);
            this.f12070a++;
            C2703j.this.m16249x(this.f12072c);
            this.f12071b = C2703j.this.m16268e(this.f12071b, this.f12072c);
            this.f12072c = -1;
        }
    }

    /* renamed from: c.i.b.b.j$f */
    /* loaded from: classes.dex */
    public class C2709f extends AbstractSet<K> {
        C2709f() {
            C2703j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2703j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2703j.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C2703j.this.m16254s();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            int m16257p = C2703j.this.m16257p(obj);
            if (m16257p == -1) {
                return false;
            }
            C2703j.this.m16249x(m16257p);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2703j.this.f12062h;
        }
    }

    /* renamed from: c.i.b.b.j$g */
    /* loaded from: classes.dex */
    public final class C2710g extends AbstractC2684d<K, V> {
        @NullableDecl

        /* renamed from: a */
        private final K f12075a;

        /* renamed from: b */
        private int f12076b;

        C2710g(int i) {
            C2703j.this = r1;
            this.f12075a = (K) r1.f12057c[i];
            this.f12076b = i;
        }

        /* renamed from: a */
        private void m16243a() {
            int i = this.f12076b;
            if (i == -1 || i >= C2703j.this.size() || !C2644f.m16396a(this.f12075a, C2703j.this.f12057c[this.f12076b])) {
                this.f12076b = C2703j.this.m16257p(this.f12075a);
            }
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2684d, java.util.Map.Entry
        public K getKey() {
            return this.f12075a;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2684d, java.util.Map.Entry
        public V getValue() {
            m16243a();
            int i = this.f12076b;
            if (i == -1) {
                return null;
            }
            return (V) C2703j.this.f12058d[i];
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            m16243a();
            int i = this.f12076b;
            if (i == -1) {
                C2703j.this.put(this.f12075a, v);
                return null;
            }
            Object[] objArr = C2703j.this.f12058d;
            V v2 = (V) objArr[i];
            objArr[i] = v;
            return v2;
        }
    }

    /* renamed from: c.i.b.b.j$h */
    /* loaded from: classes.dex */
    public class C2711h extends AbstractCollection<V> {
        C2711h() {
            C2703j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C2703j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C2703j.this.m16273C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C2703j.this.f12062h;
        }
    }

    C2703j() {
        m16256q(3, 1.0f);
    }

    /* renamed from: A */
    private void m16275A(int i) {
        if (this.f12055a.length >= 1073741824) {
            this.f12061g = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            return;
        }
        int i2 = ((int) (i * this.f12059e)) + 1;
        int[] m16251v = m16251v(i);
        long[] jArr = this.f12056b;
        int length = m16251v.length - 1;
        for (int i3 = 0; i3 < this.f12062h; i3++) {
            int m16261l = m16261l(jArr[i3]);
            int i4 = m16261l & length;
            int i5 = m16251v[i4];
            m16251v[i4] = i3;
            jArr[i3] = (m16261l << 32) | (i5 & 4294967295L);
        }
        this.f12061g = i2;
        this.f12055a = m16251v;
    }

    /* renamed from: B */
    private static long m16274B(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* renamed from: f */
    public static <K, V> C2703j<K, V> m16267f() {
        return new C2703j<>();
    }

    /* renamed from: l */
    private static int m16261l(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: m */
    private static int m16260m(long j) {
        return (int) j;
    }

    /* renamed from: o */
    private int m16258o() {
        return this.f12055a.length - 1;
    }

    /* renamed from: p */
    public int m16257p(@NullableDecl Object obj) {
        int m16219c = C2725n.m16219c(obj);
        int i = this.f12055a[m16258o() & m16219c];
        while (i != -1) {
            long j = this.f12056b[i];
            if (m16261l(j) == m16219c && C2644f.m16396a(obj, this.f12057c[i])) {
                return i;
            }
            i = m16260m(j);
        }
        return -1;
    }

    /* renamed from: u */
    private static long[] m16252u(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: v */
    private static int[] m16251v(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    @NullableDecl
    /* renamed from: w */
    private V m16250w(@NullableDecl Object obj, int i) {
        int m16258o = m16258o() & i;
        int i2 = this.f12055a[m16258o];
        if (i2 == -1) {
            return null;
        }
        int i3 = -1;
        while (true) {
            if (m16261l(this.f12056b[i2]) == i && C2644f.m16396a(obj, this.f12057c[i2])) {
                V v = (V) this.f12058d[i2];
                if (i3 == -1) {
                    this.f12055a[m16258o] = m16260m(this.f12056b[i2]);
                } else {
                    long[] jArr = this.f12056b;
                    jArr[i3] = m16274B(jArr[i3], m16260m(jArr[i2]));
                }
                m16253t(i2);
                this.f12062h--;
                this.f12060f++;
                return v;
            }
            int m16260m = m16260m(this.f12056b[i2]);
            if (m16260m == -1) {
                return null;
            }
            i3 = i2;
            i2 = m16260m;
        }
    }

    @CanIgnoreReturnValue
    /* renamed from: x */
    public V m16249x(int i) {
        return m16250w(this.f12057c[i], m16261l(this.f12056b[i]));
    }

    /* renamed from: z */
    private void m16247z(int i) {
        int length = this.f12056b.length;
        if (i > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            }
            if (max == length) {
                return;
            }
            m16248y(max);
        }
    }

    /* renamed from: C */
    Iterator<V> m16273C() {
        return new C2706c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f12060f++;
        Arrays.fill(this.f12057c, 0, this.f12062h, (Object) null);
        Arrays.fill(this.f12058d, 0, this.f12062h, (Object) null);
        Arrays.fill(this.f12055a, -1);
        Arrays.fill(this.f12056b, -1L);
        this.f12062h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return m16257p(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        for (int i = 0; i < this.f12062h; i++) {
            if (C2644f.m16396a(obj, this.f12058d[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    void m16269d(int i) {
    }

    /* renamed from: e */
    int m16268e(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f12064j;
        if (set == null) {
            Set<Map.Entry<K, V>> m16266g = m16266g();
            this.f12064j = m16266g;
            return m16266g;
        }
        return set;
    }

    /* renamed from: g */
    Set<Map.Entry<K, V>> m16266g() {
        return new C2707d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        int m16257p = m16257p(obj);
        m16269d(m16257p);
        if (m16257p == -1) {
            return null;
        }
        return (V) this.f12058d[m16257p];
    }

    /* renamed from: h */
    Set<K> m16265h() {
        return new C2709f();
    }

    /* renamed from: i */
    Collection<V> m16264i() {
        return new C2711h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f12062h == 0;
    }

    /* renamed from: j */
    Iterator<Map.Entry<K, V>> m16263j() {
        return new C2705b();
    }

    /* renamed from: k */
    int m16262k() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f12063i;
        if (set == null) {
            Set<K> m16265h = m16265h();
            this.f12063i = m16265h;
            return m16265h;
        }
        return set;
    }

    /* renamed from: n */
    int m16259n(int i) {
        int i2 = i + 1;
        if (i2 < this.f12062h) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V put(@NullableDecl K k, @NullableDecl V v) {
        long[] jArr = this.f12056b;
        Object[] objArr = this.f12057c;
        Object[] objArr2 = this.f12058d;
        int m16219c = C2725n.m16219c(k);
        int m16258o = m16258o() & m16219c;
        int i = this.f12062h;
        int[] iArr = this.f12055a;
        int i2 = iArr[m16258o];
        if (i2 == -1) {
            iArr[m16258o] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (m16261l(j) == m16219c && C2644f.m16396a(k, objArr[i2])) {
                    V v2 = (V) objArr2[i2];
                    objArr2[i2] = v;
                    m16269d(i2);
                    return v2;
                }
                int m16260m = m16260m(j);
                if (m16260m == -1) {
                    jArr[i2] = m16274B(j, i);
                    break;
                }
                i2 = m16260m;
            }
        }
        if (i != Integer.MAX_VALUE) {
            int i3 = i + 1;
            m16247z(i3);
            m16255r(i, k, v, m16219c);
            this.f12062h = i3;
            if (i >= this.f12061g) {
                m16275A(this.f12055a.length * 2);
            }
            this.f12060f++;
            return null;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    /* renamed from: q */
    void m16256q(int i, float f) {
        boolean z = false;
        C2645g.m16390e(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        C2645g.m16390e(z, "Illegal load factor");
        int m16221a = C2725n.m16221a(i, f);
        this.f12055a = m16251v(m16221a);
        this.f12059e = f;
        this.f12057c = new Object[i];
        this.f12058d = new Object[i];
        this.f12056b = m16252u(i);
        this.f12061g = Math.max(1, (int) (m16221a * f));
    }

    /* renamed from: r */
    void m16255r(int i, @NullableDecl K k, @NullableDecl V v, int i2) {
        this.f12056b[i] = (i2 << 32) | 4294967295L;
        this.f12057c[i] = k;
        this.f12058d[i] = v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V remove(@NullableDecl Object obj) {
        return m16250w(obj, C2725n.m16219c(obj));
    }

    /* renamed from: s */
    Iterator<K> m16254s() {
        return new C2704a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12062h;
    }

    /* renamed from: t */
    void m16253t(int i) {
        int size = size() - 1;
        if (i >= size) {
            this.f12057c[i] = null;
            this.f12058d[i] = null;
            this.f12056b[i] = -1;
            return;
        }
        Object[] objArr = this.f12057c;
        objArr[i] = objArr[size];
        Object[] objArr2 = this.f12058d;
        objArr2[i] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        long[] jArr = this.f12056b;
        long j = jArr[size];
        jArr[i] = j;
        jArr[size] = -1;
        int m16261l = m16261l(j) & m16258o();
        int[] iArr = this.f12055a;
        int i2 = iArr[m16261l];
        if (i2 == size) {
            iArr[m16261l] = i;
            return;
        }
        while (true) {
            long j2 = this.f12056b[i2];
            int m16260m = m16260m(j2);
            if (m16260m == size) {
                this.f12056b[i2] = m16274B(j2, i);
                return;
            }
            i2 = m16260m;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f12065k;
        if (collection == null) {
            Collection<V> m16264i = m16264i();
            this.f12065k = m16264i;
            return m16264i;
        }
        return collection;
    }

    /* renamed from: y */
    void m16248y(int i) {
        this.f12057c = Arrays.copyOf(this.f12057c, i);
        this.f12058d = Arrays.copyOf(this.f12058d, i);
        long[] jArr = this.f12056b;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1L);
        }
        this.f12056b = copyOf;
    }
}

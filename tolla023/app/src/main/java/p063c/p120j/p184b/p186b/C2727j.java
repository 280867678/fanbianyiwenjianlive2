package p063c.p120j.p184b.p186b;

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
import p063c.p120j.p184b.p185a.C2668f;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.j */
/* loaded from: classes.dex */
public class C2727j<K, V> extends AbstractMap<K, V> implements Serializable {
    @MonotonicNonNullDecl

    /* renamed from: a */
    private transient int[] f12083a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    transient long[] f12084b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    transient Object[] f12085c;
    @MonotonicNonNullDecl

    /* renamed from: d */
    transient Object[] f12086d;

    /* renamed from: e */
    transient float f12087e;

    /* renamed from: f */
    transient int f12088f;

    /* renamed from: g */
    private transient int f12089g;

    /* renamed from: h */
    private transient int f12090h;
    @MonotonicNonNullDecl

    /* renamed from: i */
    private transient Set<K> f12091i;
    @MonotonicNonNullDecl

    /* renamed from: j */
    private transient Set<Map.Entry<K, V>> f12092j;
    @MonotonicNonNullDecl

    /* renamed from: k */
    private transient Collection<V> f12093k;

    /* renamed from: c.j.b.b.j$a */
    /* loaded from: classes.dex */
    public class C2728a extends C2727j<K, V>.AbstractC2732e<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2728a() {
            super(r2, null);
            C2727j.this = r2;
        }

        @Override // p063c.p120j.p184b.p186b.C2727j.AbstractC2732e
        /* renamed from: b */
        K mo17251b(int i) {
            return (K) C2727j.this.f12085c[i];
        }
    }

    /* renamed from: c.j.b.b.j$b */
    /* loaded from: classes.dex */
    public class C2729b extends C2727j<K, V>.AbstractC2732e<Map.Entry<K, V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2729b() {
            super(r2, null);
            C2727j.this = r2;
        }

        @Override // p063c.p120j.p184b.p186b.C2727j.AbstractC2732e
        /* renamed from: c */
        public Map.Entry<K, V> mo17251b(int i) {
            return new C2734g(i);
        }
    }

    /* renamed from: c.j.b.b.j$c */
    /* loaded from: classes.dex */
    public class C2730c extends C2727j<K, V>.AbstractC2732e<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2730c() {
            super(r2, null);
            C2727j.this = r2;
        }

        @Override // p063c.p120j.p184b.p186b.C2727j.AbstractC2732e
        /* renamed from: b */
        V mo17251b(int i) {
            return (V) C2727j.this.f12086d[i];
        }
    }

    /* renamed from: c.j.b.b.j$d */
    /* loaded from: classes.dex */
    public class C2731d extends AbstractSet<Map.Entry<K, V>> {
        C2731d() {
            C2727j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2727j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int m17264p = C2727j.this.m17264p(entry.getKey());
                return m17264p != -1 && C2668f.m17403a(C2727j.this.f12086d[m17264p], entry.getValue());
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C2727j.this.m17270j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int m17264p = C2727j.this.m17264p(entry.getKey());
                if (m17264p == -1 || !C2668f.m17403a(C2727j.this.f12086d[m17264p], entry.getValue())) {
                    return false;
                }
                C2727j.this.m17256x(m17264p);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2727j.this.f12090h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.b.j$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC2732e<T> implements Iterator<T> {

        /* renamed from: a */
        int f12098a;

        /* renamed from: b */
        int f12099b;

        /* renamed from: c */
        int f12100c;

        private AbstractC2732e() {
            C2727j.this = r2;
            this.f12098a = r2.f12088f;
            this.f12099b = r2.m17269k();
            this.f12100c = -1;
        }

        /* synthetic */ AbstractC2732e(C2727j c2727j, C2728a c2728a) {
            this();
        }

        /* renamed from: a */
        private void m17252a() {
            if (C2727j.this.f12088f == this.f12098a) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        /* renamed from: b */
        abstract T mo17251b(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12099b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m17252a();
            if (hasNext()) {
                int i = this.f12099b;
                this.f12100c = i;
                T mo17251b = mo17251b(i);
                this.f12099b = C2727j.this.m17266n(this.f12099b);
                return mo17251b;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            m17252a();
            C2723h.m17294c(this.f12100c >= 0);
            this.f12098a++;
            C2727j.this.m17256x(this.f12100c);
            this.f12099b = C2727j.this.m17275e(this.f12099b, this.f12100c);
            this.f12100c = -1;
        }
    }

    /* renamed from: c.j.b.b.j$f */
    /* loaded from: classes.dex */
    public class C2733f extends AbstractSet<K> {
        C2733f() {
            C2727j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2727j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2727j.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C2727j.this.m17261s();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            int m17264p = C2727j.this.m17264p(obj);
            if (m17264p == -1) {
                return false;
            }
            C2727j.this.m17256x(m17264p);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2727j.this.f12090h;
        }
    }

    /* renamed from: c.j.b.b.j$g */
    /* loaded from: classes.dex */
    public final class C2734g extends AbstractC2708d<K, V> {
        @NullableDecl

        /* renamed from: a */
        private final K f12103a;

        /* renamed from: b */
        private int f12104b;

        C2734g(int i) {
            C2727j.this = r1;
            this.f12103a = (K) r1.f12085c[i];
            this.f12104b = i;
        }

        /* renamed from: a */
        private void m17250a() {
            int i = this.f12104b;
            if (i == -1 || i >= C2727j.this.size() || !C2668f.m17403a(this.f12103a, C2727j.this.f12085c[this.f12104b])) {
                this.f12104b = C2727j.this.m17264p(this.f12103a);
            }
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2708d, java.util.Map.Entry
        public K getKey() {
            return this.f12103a;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2708d, java.util.Map.Entry
        public V getValue() {
            m17250a();
            int i = this.f12104b;
            if (i == -1) {
                return null;
            }
            return (V) C2727j.this.f12086d[i];
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            m17250a();
            int i = this.f12104b;
            if (i == -1) {
                C2727j.this.put(this.f12103a, v);
                return null;
            }
            Object[] objArr = C2727j.this.f12086d;
            V v2 = (V) objArr[i];
            objArr[i] = v;
            return v2;
        }
    }

    /* renamed from: c.j.b.b.j$h */
    /* loaded from: classes.dex */
    public class C2735h extends AbstractCollection<V> {
        C2735h() {
            C2727j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C2727j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C2727j.this.m17280C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C2727j.this.f12090h;
        }
    }

    C2727j() {
        m17263q(3, 1.0f);
    }

    /* renamed from: A */
    private void m17282A(int i) {
        if (this.f12083a.length >= 1073741824) {
            this.f12089g = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            return;
        }
        int i2 = ((int) (i * this.f12087e)) + 1;
        int[] m17258v = m17258v(i);
        long[] jArr = this.f12084b;
        int length = m17258v.length - 1;
        for (int i3 = 0; i3 < this.f12090h; i3++) {
            int m17268l = m17268l(jArr[i3]);
            int i4 = m17268l & length;
            int i5 = m17258v[i4];
            m17258v[i4] = i3;
            jArr[i3] = (m17268l << 32) | (i5 & 4294967295L);
        }
        this.f12089g = i2;
        this.f12083a = m17258v;
    }

    /* renamed from: B */
    private static long m17281B(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* renamed from: f */
    public static <K, V> C2727j<K, V> m17274f() {
        return new C2727j<>();
    }

    /* renamed from: l */
    private static int m17268l(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: m */
    private static int m17267m(long j) {
        return (int) j;
    }

    /* renamed from: o */
    private int m17265o() {
        return this.f12083a.length - 1;
    }

    /* renamed from: p */
    public int m17264p(@NullableDecl Object obj) {
        int m17226c = C2749n.m17226c(obj);
        int i = this.f12083a[m17265o() & m17226c];
        while (i != -1) {
            long j = this.f12084b[i];
            if (m17268l(j) == m17226c && C2668f.m17403a(obj, this.f12085c[i])) {
                return i;
            }
            i = m17267m(j);
        }
        return -1;
    }

    /* renamed from: u */
    private static long[] m17259u(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: v */
    private static int[] m17258v(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    @NullableDecl
    /* renamed from: w */
    private V m17257w(@NullableDecl Object obj, int i) {
        int m17265o = m17265o() & i;
        int i2 = this.f12083a[m17265o];
        if (i2 == -1) {
            return null;
        }
        int i3 = -1;
        while (true) {
            if (m17268l(this.f12084b[i2]) == i && C2668f.m17403a(obj, this.f12085c[i2])) {
                V v = (V) this.f12086d[i2];
                if (i3 == -1) {
                    this.f12083a[m17265o] = m17267m(this.f12084b[i2]);
                } else {
                    long[] jArr = this.f12084b;
                    jArr[i3] = m17281B(jArr[i3], m17267m(jArr[i2]));
                }
                m17260t(i2);
                this.f12090h--;
                this.f12088f++;
                return v;
            }
            int m17267m = m17267m(this.f12084b[i2]);
            if (m17267m == -1) {
                return null;
            }
            i3 = i2;
            i2 = m17267m;
        }
    }

    @CanIgnoreReturnValue
    /* renamed from: x */
    public V m17256x(int i) {
        return m17257w(this.f12085c[i], m17268l(this.f12084b[i]));
    }

    /* renamed from: z */
    private void m17254z(int i) {
        int length = this.f12084b.length;
        if (i > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            }
            if (max == length) {
                return;
            }
            m17255y(max);
        }
    }

    /* renamed from: C */
    Iterator<V> m17280C() {
        return new C2730c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f12088f++;
        Arrays.fill(this.f12085c, 0, this.f12090h, (Object) null);
        Arrays.fill(this.f12086d, 0, this.f12090h, (Object) null);
        Arrays.fill(this.f12083a, -1);
        Arrays.fill(this.f12084b, -1L);
        this.f12090h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return m17264p(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        for (int i = 0; i < this.f12090h; i++) {
            if (C2668f.m17403a(obj, this.f12086d[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    void m17276d(int i) {
    }

    /* renamed from: e */
    int m17275e(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f12092j;
        if (set == null) {
            Set<Map.Entry<K, V>> m17273g = m17273g();
            this.f12092j = m17273g;
            return m17273g;
        }
        return set;
    }

    /* renamed from: g */
    Set<Map.Entry<K, V>> m17273g() {
        return new C2731d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        int m17264p = m17264p(obj);
        m17276d(m17264p);
        if (m17264p == -1) {
            return null;
        }
        return (V) this.f12086d[m17264p];
    }

    /* renamed from: h */
    Set<K> m17272h() {
        return new C2733f();
    }

    /* renamed from: i */
    Collection<V> m17271i() {
        return new C2735h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f12090h == 0;
    }

    /* renamed from: j */
    Iterator<Map.Entry<K, V>> m17270j() {
        return new C2729b();
    }

    /* renamed from: k */
    int m17269k() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f12091i;
        if (set == null) {
            Set<K> m17272h = m17272h();
            this.f12091i = m17272h;
            return m17272h;
        }
        return set;
    }

    /* renamed from: n */
    int m17266n(int i) {
        int i2 = i + 1;
        if (i2 < this.f12090h) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V put(@NullableDecl K k, @NullableDecl V v) {
        long[] jArr = this.f12084b;
        Object[] objArr = this.f12085c;
        Object[] objArr2 = this.f12086d;
        int m17226c = C2749n.m17226c(k);
        int m17265o = m17265o() & m17226c;
        int i = this.f12090h;
        int[] iArr = this.f12083a;
        int i2 = iArr[m17265o];
        if (i2 == -1) {
            iArr[m17265o] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (m17268l(j) == m17226c && C2668f.m17403a(k, objArr[i2])) {
                    V v2 = (V) objArr2[i2];
                    objArr2[i2] = v;
                    m17276d(i2);
                    return v2;
                }
                int m17267m = m17267m(j);
                if (m17267m == -1) {
                    jArr[i2] = m17281B(j, i);
                    break;
                }
                i2 = m17267m;
            }
        }
        if (i != Integer.MAX_VALUE) {
            int i3 = i + 1;
            m17254z(i3);
            m17262r(i, k, v, m17226c);
            this.f12090h = i3;
            if (i >= this.f12089g) {
                m17282A(this.f12083a.length * 2);
            }
            this.f12088f++;
            return null;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    /* renamed from: q */
    void m17263q(int i, float f) {
        boolean z = false;
        C2669g.m17397e(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        C2669g.m17397e(z, "Illegal load factor");
        int m17228a = C2749n.m17228a(i, f);
        this.f12083a = m17258v(m17228a);
        this.f12087e = f;
        this.f12085c = new Object[i];
        this.f12086d = new Object[i];
        this.f12084b = m17259u(i);
        this.f12089g = Math.max(1, (int) (m17228a * f));
    }

    /* renamed from: r */
    void m17262r(int i, @NullableDecl K k, @NullableDecl V v, int i2) {
        this.f12084b[i] = (i2 << 32) | 4294967295L;
        this.f12085c[i] = k;
        this.f12086d[i] = v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V remove(@NullableDecl Object obj) {
        return m17257w(obj, C2749n.m17226c(obj));
    }

    /* renamed from: s */
    Iterator<K> m17261s() {
        return new C2728a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12090h;
    }

    /* renamed from: t */
    void m17260t(int i) {
        int size = size() - 1;
        if (i >= size) {
            this.f12085c[i] = null;
            this.f12086d[i] = null;
            this.f12084b[i] = -1;
            return;
        }
        Object[] objArr = this.f12085c;
        objArr[i] = objArr[size];
        Object[] objArr2 = this.f12086d;
        objArr2[i] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        long[] jArr = this.f12084b;
        long j = jArr[size];
        jArr[i] = j;
        jArr[size] = -1;
        int m17268l = m17268l(j) & m17265o();
        int[] iArr = this.f12083a;
        int i2 = iArr[m17268l];
        if (i2 == size) {
            iArr[m17268l] = i;
            return;
        }
        while (true) {
            long j2 = this.f12084b[i2];
            int m17267m = m17267m(j2);
            if (m17267m == size) {
                this.f12084b[i2] = m17281B(j2, i);
                return;
            }
            i2 = m17267m;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f12093k;
        if (collection == null) {
            Collection<V> m17271i = m17271i();
            this.f12093k = m17271i;
            return m17271i;
        }
        return collection;
    }

    /* renamed from: y */
    void m17255y(int i) {
        this.f12085c = Arrays.copyOf(this.f12085c, i);
        this.f12086d = Arrays.copyOf(this.f12086d, i);
        long[] jArr = this.f12084b;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1L);
        }
        this.f12084b = copyOf;
    }
}

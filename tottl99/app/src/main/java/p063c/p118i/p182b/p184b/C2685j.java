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
import p063c.p118i.p182b.p183a.C2626f;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.j */
/* loaded from: classes.dex */
public class C2685j<K, V> extends AbstractMap<K, V> implements Serializable {
    @MonotonicNonNullDecl

    /* renamed from: a */
    private transient int[] f12049a;
    @MonotonicNonNullDecl

    /* renamed from: b */
    transient long[] f12050b;
    @MonotonicNonNullDecl

    /* renamed from: c */
    transient Object[] f12051c;
    @MonotonicNonNullDecl

    /* renamed from: d */
    transient Object[] f12052d;

    /* renamed from: e */
    transient float f12053e;

    /* renamed from: f */
    transient int f12054f;

    /* renamed from: g */
    private transient int f12055g;

    /* renamed from: h */
    private transient int f12056h;
    @MonotonicNonNullDecl

    /* renamed from: i */
    private transient Set<K> f12057i;
    @MonotonicNonNullDecl

    /* renamed from: j */
    private transient Set<Map.Entry<K, V>> f12058j;
    @MonotonicNonNullDecl

    /* renamed from: k */
    private transient Collection<V> f12059k;

    /* renamed from: c.i.b.b.j$a */
    /* loaded from: classes.dex */
    public class C2686a extends C2685j<K, V>.AbstractC2690e<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2686a() {
            super(r2, null);
            C2685j.this = r2;
        }

        @Override // p063c.p118i.p182b.p184b.C2685j.AbstractC2690e
        /* renamed from: b */
        K mo9660b(int i) {
            return (K) C2685j.this.f12051c[i];
        }
    }

    /* renamed from: c.i.b.b.j$b */
    /* loaded from: classes.dex */
    public class C2687b extends C2685j<K, V>.AbstractC2690e<Map.Entry<K, V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2687b() {
            super(r2, null);
            C2685j.this = r2;
        }

        @Override // p063c.p118i.p182b.p184b.C2685j.AbstractC2690e
        /* renamed from: c */
        public Map.Entry<K, V> mo9660b(int i) {
            return new C2692g(i);
        }
    }

    /* renamed from: c.i.b.b.j$c */
    /* loaded from: classes.dex */
    public class C2688c extends C2685j<K, V>.AbstractC2690e<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2688c() {
            super(r2, null);
            C2685j.this = r2;
        }

        @Override // p063c.p118i.p182b.p184b.C2685j.AbstractC2690e
        /* renamed from: b */
        V mo9660b(int i) {
            return (V) C2685j.this.f12052d[i];
        }
    }

    /* renamed from: c.i.b.b.j$d */
    /* loaded from: classes.dex */
    public class C2689d extends AbstractSet<Map.Entry<K, V>> {
        C2689d() {
            C2685j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2685j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int m13213p = C2685j.this.m13213p(entry.getKey());
                return m13213p != -1 && C2626f.m13052a(C2685j.this.f12052d[m13213p], entry.getValue());
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return C2685j.this.mo9647j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int m13213p = C2685j.this.m13213p(entry.getKey());
                if (m13213p == -1 || !C2626f.m13052a(C2685j.this.f12052d[m13213p], entry.getValue())) {
                    return false;
                }
                C2685j.this.m13217x(m13213p);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2685j.this.f12056h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.j$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC2690e<T> implements Iterator<T> {

        /* renamed from: a */
        int f12064a;

        /* renamed from: b */
        int f12065b;

        /* renamed from: c */
        int f12066c;

        private AbstractC2690e() {
            C2685j.this = r2;
            this.f12064a = r2.f12054f;
            this.f12065b = r2.mo9648k();
            this.f12066c = -1;
        }

        /* synthetic */ AbstractC2690e(C2685j c2685j, C2686a c2686a) {
            this();
        }

        /* renamed from: a */
        private void m13237a() {
            if (C2685j.this.f12054f == this.f12064a) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        /* renamed from: b */
        abstract T mo9660b(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12065b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            m13237a();
            if (hasNext()) {
                int i = this.f12065b;
                this.f12066c = i;
                T mo9660b = mo9660b(i);
                this.f12065b = C2685j.this.mo9650n(this.f12065b);
                return mo9660b;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            m13237a();
            C2681h.m13191c(this.f12066c >= 0);
            this.f12064a++;
            C2685j.this.m13217x(this.f12066c);
            this.f12065b = C2685j.this.mo9640e(this.f12065b, this.f12066c);
            this.f12066c = -1;
        }
    }

    /* renamed from: c.i.b.b.j$f */
    /* loaded from: classes.dex */
    public class C2691f extends AbstractSet<K> {
        C2691f() {
            C2685j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2685j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C2685j.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return C2685j.this.mo9655s();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@NullableDecl Object obj) {
            int m13213p = C2685j.this.m13213p(obj);
            if (m13213p == -1) {
                return false;
            }
            C2685j.this.m13217x(m13213p);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C2685j.this.f12056h;
        }
    }

    /* renamed from: c.i.b.b.j$g */
    /* loaded from: classes.dex */
    public final class C2692g extends AbstractC2666d<K, V> {
        @NullableDecl

        /* renamed from: a */
        private final K f12069a;

        /* renamed from: b */
        private int f12070b;

        C2692g(int i) {
            C2685j.this = r1;
            this.f12069a = (K) r1.f12051c[i];
            this.f12070b = i;
        }

        /* renamed from: a */
        private void m13239a() {
            int i = this.f12070b;
            if (i == -1 || i >= C2685j.this.size() || !C2626f.m13052a(this.f12069a, C2685j.this.f12051c[this.f12070b])) {
                this.f12070b = C2685j.this.m13213p(this.f12069a);
            }
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666d, java.util.Map.Entry
        public K getKey() {
            return this.f12069a;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666d, java.util.Map.Entry
        public V getValue() {
            m13239a();
            int i = this.f12070b;
            if (i == -1) {
                return null;
            }
            return (V) C2685j.this.f12052d[i];
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            m13239a();
            int i = this.f12070b;
            if (i == -1) {
                C2685j.this.put(this.f12069a, v);
                return null;
            }
            Object[] objArr = C2685j.this.f12052d;
            V v2 = (V) objArr[i];
            objArr[i] = v;
            return v2;
        }
    }

    /* renamed from: c.i.b.b.j$h */
    /* loaded from: classes.dex */
    public class C2693h extends AbstractCollection<V> {
        C2693h() {
            C2685j.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C2685j.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return C2685j.this.mo9635C();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C2685j.this.f12056h;
        }
    }

    C2685j() {
        mo9652q(3, 1.0f);
    }

    /* renamed from: A */
    private void m13204A(int i) {
        if (this.f12049a.length >= 1073741824) {
            this.f12055g = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            return;
        }
        int i2 = ((int) (i * this.f12053e)) + 1;
        int[] m13215v = m13215v(i);
        long[] jArr = this.f12050b;
        int length = m13215v.length - 1;
        for (int i3 = 0; i3 < this.f12056h; i3++) {
            int m13210l = m13210l(jArr[i3]);
            int i4 = m13210l & length;
            int i5 = m13215v[i4];
            m13215v[i4] = i3;
            jArr[i3] = (m13210l << 32) | (i5 & 4294967295L);
        }
        this.f12055g = i2;
        this.f12049a = m13215v;
    }

    /* renamed from: B */
    private static long m13205B(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* renamed from: f */
    public static <K, V> C2685j<K, V> m13209f() {
        return new C2685j<>();
    }

    /* renamed from: l */
    private static int m13210l(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: m */
    private static int m13211m(long j) {
        return (int) j;
    }

    /* renamed from: o */
    private int m13212o() {
        return this.f12049a.length - 1;
    }

    /* renamed from: p */
    public int m13213p(@NullableDecl Object obj) {
        int m13302c = C2707n.m13302c(obj);
        int i = this.f12049a[m13212o() & m13302c];
        while (i != -1) {
            long j = this.f12050b[i];
            if (m13210l(j) == m13302c && C2626f.m13052a(obj, this.f12051c[i])) {
                return i;
            }
            i = m13211m(j);
        }
        return -1;
    }

    /* renamed from: u */
    private static long[] m13214u(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: v */
    private static int[] m13215v(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    @NullableDecl
    /* renamed from: w */
    private V m13216w(@NullableDecl Object obj, int i) {
        int m13212o = m13212o() & i;
        int i2 = this.f12049a[m13212o];
        if (i2 == -1) {
            return null;
        }
        int i3 = -1;
        while (true) {
            if (m13210l(this.f12050b[i2]) == i && C2626f.m13052a(obj, this.f12051c[i2])) {
                V v = (V) this.f12052d[i2];
                if (i3 == -1) {
                    this.f12049a[m13212o] = m13211m(this.f12050b[i2]);
                } else {
                    long[] jArr = this.f12050b;
                    jArr[i3] = m13205B(jArr[i3], m13211m(jArr[i2]));
                }
                mo9657t(i2);
                this.f12056h--;
                this.f12054f++;
                return v;
            }
            int m13211m = m13211m(this.f12050b[i2]);
            if (m13211m == -1) {
                return null;
            }
            i3 = i2;
            i2 = m13211m;
        }
    }

    @CanIgnoreReturnValue
    /* renamed from: x */
    public V m13217x(int i) {
        return m13216w(this.f12051c[i], m13210l(this.f12050b[i]));
    }

    /* renamed from: z */
    private void m13218z(int i) {
        int length = this.f12050b.length;
        if (i > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            }
            if (max == length) {
                return;
            }
            mo9659y(max);
        }
    }

    /* renamed from: C */
    Iterator<V> mo9635C() {
        return new C2688c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f12054f++;
        Arrays.fill(this.f12051c, 0, this.f12056h, (Object) null);
        Arrays.fill(this.f12052d, 0, this.f12056h, (Object) null);
        Arrays.fill(this.f12049a, -1);
        Arrays.fill(this.f12050b, -1L);
        this.f12056h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return m13213p(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        for (int i = 0; i < this.f12056h; i++) {
            if (C2626f.m13052a(obj, this.f12052d[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    void mo9639d(int i) {
    }

    /* renamed from: e */
    int mo9640e(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f12058j;
        if (set == null) {
            Set<Map.Entry<K, V>> mo9642g = mo9642g();
            this.f12058j = mo9642g;
            return mo9642g;
        }
        return set;
    }

    /* renamed from: g */
    Set<Map.Entry<K, V>> mo9642g() {
        return new C2689d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        int m13213p = m13213p(obj);
        mo9639d(m13213p);
        if (m13213p == -1) {
            return null;
        }
        return (V) this.f12052d[m13213p];
    }

    /* renamed from: h */
    Set<K> mo9644h() {
        return new C2691f();
    }

    /* renamed from: i */
    Collection<V> mo9645i() {
        return new C2693h();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f12056h == 0;
    }

    /* renamed from: j */
    Iterator<Map.Entry<K, V>> mo9647j() {
        return new C2687b();
    }

    /* renamed from: k */
    int mo9648k() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f12057i;
        if (set == null) {
            Set<K> mo9644h = mo9644h();
            this.f12057i = mo9644h;
            return mo9644h;
        }
        return set;
    }

    /* renamed from: n */
    int mo9650n(int i) {
        int i2 = i + 1;
        if (i2 < this.f12056h) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V put(@NullableDecl K k, @NullableDecl V v) {
        long[] jArr = this.f12050b;
        Object[] objArr = this.f12051c;
        Object[] objArr2 = this.f12052d;
        int m13302c = C2707n.m13302c(k);
        int m13212o = m13212o() & m13302c;
        int i = this.f12056h;
        int[] iArr = this.f12049a;
        int i2 = iArr[m13212o];
        if (i2 == -1) {
            iArr[m13212o] = i;
        } else {
            while (true) {
                long j = jArr[i2];
                if (m13210l(j) == m13302c && C2626f.m13052a(k, objArr[i2])) {
                    V v2 = (V) objArr2[i2];
                    objArr2[i2] = v;
                    mo9639d(i2);
                    return v2;
                }
                int m13211m = m13211m(j);
                if (m13211m == -1) {
                    jArr[i2] = m13205B(j, i);
                    break;
                }
                i2 = m13211m;
            }
        }
        if (i != Integer.MAX_VALUE) {
            int i3 = i + 1;
            m13218z(i3);
            mo9653r(i, k, v, m13302c);
            this.f12056h = i3;
            if (i >= this.f12055g) {
                m13204A(this.f12049a.length * 2);
            }
            this.f12054f++;
            return null;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    /* renamed from: q */
    void mo9652q(int i, float f) {
        boolean z = false;
        C2627g.m13058e(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        C2627g.m13058e(z, "Illegal load factor");
        int m13300a = C2707n.m13300a(i, f);
        this.f12049a = m13215v(m13300a);
        this.f12053e = f;
        this.f12051c = new Object[i];
        this.f12052d = new Object[i];
        this.f12050b = m13214u(i);
        this.f12055g = Math.max(1, (int) (m13300a * f));
    }

    /* renamed from: r */
    void mo9653r(int i, @NullableDecl K k, @NullableDecl V v, int i2) {
        this.f12050b[i] = (i2 << 32) | 4294967295L;
        this.f12051c[i] = k;
        this.f12052d[i] = v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @NullableDecl
    public V remove(@NullableDecl Object obj) {
        return m13216w(obj, C2707n.m13302c(obj));
    }

    /* renamed from: s */
    Iterator<K> mo9655s() {
        return new C2686a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12056h;
    }

    /* renamed from: t */
    void mo9657t(int i) {
        int size = size() - 1;
        if (i >= size) {
            this.f12051c[i] = null;
            this.f12052d[i] = null;
            this.f12050b[i] = -1;
            return;
        }
        Object[] objArr = this.f12051c;
        objArr[i] = objArr[size];
        Object[] objArr2 = this.f12052d;
        objArr2[i] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        long[] jArr = this.f12050b;
        long j = jArr[size];
        jArr[i] = j;
        jArr[size] = -1;
        int m13210l = m13210l(j) & m13212o();
        int[] iArr = this.f12049a;
        int i2 = iArr[m13210l];
        if (i2 == size) {
            iArr[m13210l] = i;
            return;
        }
        while (true) {
            long j2 = this.f12050b[i2];
            int m13211m = m13211m(j2);
            if (m13211m == size) {
                this.f12050b[i2] = m13205B(j2, i);
                return;
            }
            i2 = m13211m;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f12059k;
        if (collection == null) {
            Collection<V> mo9645i = mo9645i();
            this.f12059k = mo9645i;
            return mo9645i;
        }
        return collection;
    }

    /* renamed from: y */
    void mo9659y(int i) {
        this.f12051c = Arrays.copyOf(this.f12051c, i);
        this.f12052d = Arrays.copyOf(this.f12052d, i);
        long[] jArr = this.f12050b;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1L);
        }
        this.f12050b = copyOf;
    }
}

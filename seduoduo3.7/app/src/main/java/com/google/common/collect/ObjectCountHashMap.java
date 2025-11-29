package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class ObjectCountHashMap<K> {

    /* renamed from: a */
    public transient Object[] f25426a;

    /* renamed from: b */
    public transient int[] f25427b;

    /* renamed from: c */
    public transient int f25428c;

    /* renamed from: d */
    public transient int f25429d;

    /* renamed from: e */
    public transient int[] f25430e;
    @VisibleForTesting

    /* renamed from: f */
    public transient long[] f25431f;

    /* renamed from: g */
    public transient float f25432g;

    /* renamed from: h */
    public transient int f25433h;

    /* loaded from: classes2.dex */
    class MapEntry extends Multisets.AbstractEntry<K> {

        /* renamed from: a */
        public final K f25434a;

        /* renamed from: b */
        public int f25435b;

        public MapEntry(int i) {
            this.f25434a = (K) ObjectCountHashMap.this.f25426a[i];
            this.f25435b = i;
        }

        @Override // com.google.common.collect.Multiset.Entry
        /* renamed from: b */
        public K mo17603b() {
            return this.f25434a;
        }

        /* renamed from: c */
        public void m17862c() {
            int i = this.f25435b;
            if (i == -1 || i >= ObjectCountHashMap.this.m17869e() || !Objects.m19052a(this.f25434a, ObjectCountHashMap.this.f25426a[this.f25435b])) {
                this.f25435b = ObjectCountHashMap.this.m17875b(this.f25434a);
            }
        }

        @Override // com.google.common.collect.Multiset.Entry
        public int getCount() {
            m17862c();
            int i = this.f25435b;
            if (i == -1) {
                return 0;
            }
            return ObjectCountHashMap.this.f25427b[i];
        }
    }

    public ObjectCountHashMap() {
        mo17860a(3, 1.0f);
    }

    /* renamed from: a */
    public static int m17883a(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: a */
    public static long m17882a(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* renamed from: a */
    public static <K> ObjectCountHashMap<K> m17884a(int i) {
        return new ObjectCountHashMap<>(i);
    }

    /* renamed from: b */
    public static int m17876b(long j) {
        return (int) j;
    }

    /* renamed from: b */
    public static <K> ObjectCountHashMap<K> m17879b() {
        return new ObjectCountHashMap<>();
    }

    /* renamed from: g */
    public static long[] m17867g(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: h */
    public static int[] m17866h(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* renamed from: a */
    public int mo17859a(int i, int i2) {
        return i - 1;
    }

    /* renamed from: c */
    public int mo17857c() {
        return this.f25428c == 0 ? -1 : 0;
    }

    /* renamed from: d */
    public final int m17871d() {
        return this.f25430e.length - 1;
    }

    /* renamed from: e */
    public int m17869e() {
        return this.f25428c;
    }

    /* renamed from: f */
    public void mo17853f(int i) {
        int e = m17869e() - 1;
        if (i < e) {
            Object[] objArr = this.f25426a;
            objArr[i] = objArr[e];
            int[] iArr = this.f25427b;
            iArr[i] = iArr[e];
            objArr[e] = null;
            iArr[e] = 0;
            long[] jArr = this.f25431f;
            long j = jArr[e];
            jArr[i] = j;
            jArr[e] = -1;
            int a = m17883a(j) & m17871d();
            int[] iArr2 = this.f25430e;
            int i2 = iArr2[a];
            if (i2 == e) {
                iArr2[a] = i;
                return;
            }
            while (true) {
                long j2 = this.f25431f[i2];
                int b = m17876b(j2);
                if (b == e) {
                    this.f25431f[i2] = m17882a(j2, i);
                    return;
                }
                i2 = b;
            }
        } else {
            this.f25426a[i] = null;
            this.f25427b[i] = 0;
            this.f25431f[i] = -1;
        }
    }

    /* renamed from: i */
    public int mo17852i(int i) {
        int i2 = i + 1;
        if (i2 < this.f25428c) {
            return i2;
        }
        return -1;
    }

    /* renamed from: j */
    public int m17865j(int i) {
        return m17874b(this.f25426a[i], m17883a(this.f25431f[i]));
    }

    /* renamed from: k */
    public void mo17851k(int i) {
        this.f25426a = Arrays.copyOf(this.f25426a, i);
        this.f25427b = Arrays.copyOf(this.f25427b, i);
        long[] jArr = this.f25431f;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1L);
        }
        this.f25431f = copyOf;
    }

    /* renamed from: l */
    public final void m17864l(int i) {
        int length = this.f25431f.length;
        if (i > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = Integer.MAX_VALUE;
            }
            if (max != length) {
                mo17851k(max);
            }
        }
    }

    /* renamed from: m */
    public final void m17863m(int i) {
        if (this.f25430e.length >= 1073741824) {
            this.f25433h = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.f25432g)) + 1;
        int[] h = m17866h(i);
        long[] jArr = this.f25431f;
        int length = h.length - 1;
        for (int i3 = 0; i3 < this.f25428c; i3++) {
            int a = m17883a(jArr[i3]);
            int i4 = a & length;
            int i5 = h[i4];
            h[i4] = i3;
            jArr[i3] = (a << 32) | (i5 & 4294967295L);
        }
        this.f25433h = i2;
        this.f25430e = h;
    }

    /* renamed from: a */
    public void mo17860a(int i, float f) {
        boolean z = false;
        Preconditions.m19031a(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        Preconditions.m19031a(z, "Illegal load factor");
        int a = Hashing.m18433a(i, f);
        this.f25430e = m17866h(a);
        this.f25432g = f;
        this.f25426a = new Object[i];
        this.f25427b = new int[i];
        this.f25431f = m17867g(i);
        this.f25433h = Math.max(1, (int) (a * f));
    }

    /* renamed from: b */
    public void m17877b(int i, int i2) {
        Preconditions.m19038a(i, this.f25428c);
        this.f25427b[i] = i2;
    }

    /* renamed from: c */
    public Multiset.Entry<K> m17873c(int i) {
        Preconditions.m19038a(i, this.f25428c);
        return new MapEntry(i);
    }

    /* renamed from: d */
    public K m17870d(int i) {
        Preconditions.m19038a(i, this.f25428c);
        return (K) this.f25426a[i];
    }

    /* renamed from: e */
    public int m17868e(int i) {
        Preconditions.m19038a(i, this.f25428c);
        return this.f25427b[i];
    }

    public ObjectCountHashMap(ObjectCountHashMap<? extends K> objectCountHashMap) {
        mo17860a(objectCountHashMap.m17869e(), 1.0f);
        int c = objectCountHashMap.mo17857c();
        while (c != -1) {
            m17880a((ObjectCountHashMap<K>) objectCountHashMap.m17870d(c), objectCountHashMap.m17868e(c));
            c = objectCountHashMap.mo17852i(c);
        }
    }

    /* renamed from: b */
    public void m17878b(int i) {
        if (i > this.f25431f.length) {
            mo17851k(i);
        }
        if (i >= this.f25433h) {
            m17863m(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    /* renamed from: c */
    public int m17872c(Object obj) {
        return m17874b(obj, Hashing.m18431a(obj));
    }

    public ObjectCountHashMap(int i) {
        this(i, 1.0f);
    }

    public ObjectCountHashMap(int i, float f) {
        mo17860a(i, f);
    }

    /* renamed from: b */
    public int m17875b(Object obj) {
        int a = Hashing.m18431a(obj);
        int i = this.f25430e[m17871d() & a];
        while (i != -1) {
            long j = this.f25431f[i];
            if (m17883a(j) == a && Objects.m19052a(obj, this.f25426a[i])) {
                return i;
            }
            i = m17876b(j);
        }
        return -1;
    }

    /* renamed from: a */
    public int m17880a(K k, int i) {
        CollectPreconditions.m18680b(i, "count");
        long[] jArr = this.f25431f;
        Object[] objArr = this.f25426a;
        int[] iArr = this.f25427b;
        int a = Hashing.m18431a(k);
        int d = m17871d() & a;
        int i2 = this.f25428c;
        int[] iArr2 = this.f25430e;
        int i3 = iArr2[d];
        if (i3 == -1) {
            iArr2[d] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (m17883a(j) != a || !Objects.m19052a(k, objArr[i3])) {
                    int b = m17876b(j);
                    if (b == -1) {
                        jArr[i3] = m17882a(j, i2);
                        break;
                    }
                    i3 = b;
                } else {
                    int i4 = iArr[i3];
                    iArr[i3] = i;
                    return i4;
                }
            }
        }
        if (i2 != Integer.MAX_VALUE) {
            int i5 = i2 + 1;
            m17864l(i5);
            mo17858a(i2, k, i, a);
            this.f25428c = i5;
            if (i2 >= this.f25433h) {
                m17863m(this.f25430e.length * 2);
            }
            this.f25429d++;
            return 0;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    /* renamed from: b */
    public final int m17874b(Object obj, int i) {
        int d = m17871d() & i;
        int i2 = this.f25430e[d];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (m17883a(this.f25431f[i2]) != i || !Objects.m19052a(obj, this.f25426a[i2])) {
                int b = m17876b(this.f25431f[i2]);
                if (b == -1) {
                    return 0;
                }
                i3 = i2;
                i2 = b;
            } else {
                int i4 = this.f25427b[i2];
                if (i3 == -1) {
                    this.f25430e[d] = m17876b(this.f25431f[i2]);
                } else {
                    long[] jArr = this.f25431f;
                    jArr[i3] = m17882a(jArr[i3], m17876b(jArr[i2]));
                }
                mo17853f(i2);
                this.f25428c--;
                this.f25429d++;
                return i4;
            }
        }
    }

    /* renamed from: a */
    public void mo17858a(int i, K k, int i2, int i3) {
        this.f25431f[i] = (i3 << 32) | 4294967295L;
        this.f25426a[i] = k;
        this.f25427b[i] = i2;
    }

    /* renamed from: a */
    public int m17881a(Object obj) {
        int b = m17875b(obj);
        if (b == -1) {
            return 0;
        }
        return this.f25427b[b];
    }

    /* renamed from: a */
    public void mo17861a() {
        this.f25429d++;
        Arrays.fill(this.f25426a, 0, this.f25428c, (Object) null);
        Arrays.fill(this.f25427b, 0, this.f25428c, 0);
        Arrays.fill(this.f25430e, -1);
        Arrays.fill(this.f25431f, -1L);
        this.f25428c = 0;
    }
}

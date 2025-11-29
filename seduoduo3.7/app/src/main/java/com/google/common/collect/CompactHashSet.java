package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

@GwtIncompatible
/* loaded from: classes2.dex */
public class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    /* renamed from: a */
    public transient int[] f24867a;

    /* renamed from: b */
    public transient long[] f24868b;

    /* renamed from: c */
    public transient Object[] f24869c;

    /* renamed from: d */
    public transient float f24870d;

    /* renamed from: e */
    public transient int f24871e;

    /* renamed from: f */
    public transient int f24872f;

    /* renamed from: g */
    public transient int f24873g;

    public CompactHashSet() {
        mo18609a(3, 1.0f);
    }

    /* renamed from: a */
    public static long m18636a(long j, int i) {
        return (j & (-4294967296L)) | (i & 4294967295L);
    }

    /* renamed from: b */
    public static int m18633b(long j) {
        return (int) (j >>> 32);
    }

    /* renamed from: c */
    public static int m18631c(long j) {
        return (int) j;
    }

    /* renamed from: d */
    public static <E> CompactHashSet<E> m18630d(int i) {
        return new CompactHashSet<>(i);
    }

    /* renamed from: e */
    public static <E> CompactHashSet<E> m18629e() {
        return new CompactHashSet<>();
    }

    /* renamed from: g */
    public static long[] m18628g(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* renamed from: h */
    public static int[] m18627h(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* renamed from: a */
    public int mo18608a(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        long[] jArr = this.f24868b;
        Object[] objArr = this.f24869c;
        int a = Hashing.m18431a(e);
        int i = m18626i() & a;
        int i2 = this.f24873g;
        int[] iArr = this.f24867a;
        int i3 = iArr[i];
        if (i3 == -1) {
            iArr[i] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (m18633b(j) == a && Objects.m19052a(e, objArr[i3])) {
                    return false;
                }
                int c = m18631c(j);
                if (c == -1) {
                    jArr[i3] = m18636a(j, i2);
                    break;
                }
                i3 = c;
            }
        }
        if (i2 != Integer.MAX_VALUE) {
            int i4 = i2 + 1;
            m18625j(i4);
            mo18607a(i2, (int) e, a);
            this.f24873g = i4;
            if (i2 >= this.f24872f) {
                m18624k(this.f24867a.length * 2);
            }
            this.f24871e++;
            return true;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    /* renamed from: b */
    public final boolean m18632b(Object obj, int i) {
        int i2 = m18626i() & i;
        int i3 = this.f24867a[i2];
        if (i3 == -1) {
            return false;
        }
        int i4 = -1;
        while (true) {
            if (m18633b(this.f24868b[i3]) != i || !Objects.m19052a(obj, this.f24869c[i3])) {
                int c = m18631c(this.f24868b[i3]);
                if (c == -1) {
                    return false;
                }
                i4 = i3;
                i3 = c;
            } else {
                if (i4 == -1) {
                    this.f24867a[i2] = m18631c(this.f24868b[i3]);
                } else {
                    long[] jArr = this.f24868b;
                    jArr[i4] = m18636a(jArr[i4], m18631c(jArr[i3]));
                }
                mo18603f(i3);
                this.f24873g--;
                this.f24871e++;
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f24871e++;
        Arrays.fill(this.f24869c, 0, this.f24873g, (Object) null);
        Arrays.fill(this.f24867a, -1);
        Arrays.fill(this.f24868b, -1L);
        this.f24873g = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int a = Hashing.m18431a(obj);
        int i = this.f24867a[m18626i() & a];
        while (i != -1) {
            long j = this.f24868b[i];
            if (m18633b(j) == a && Objects.m19052a(obj, this.f24869c[i])) {
                return true;
            }
            i = m18631c(j);
        }
        return false;
    }

    /* renamed from: f */
    public void mo18603f(int i) {
        int size = size() - 1;
        if (i < size) {
            Object[] objArr = this.f24869c;
            objArr[i] = objArr[size];
            objArr[size] = null;
            long[] jArr = this.f24868b;
            long j = jArr[size];
            jArr[i] = j;
            jArr[size] = -1;
            int b = m18633b(j) & m18626i();
            int[] iArr = this.f24867a;
            int i2 = iArr[b];
            if (i2 == size) {
                iArr[b] = i;
                return;
            }
            while (true) {
                long j2 = this.f24868b[i2];
                int c = m18631c(j2);
                if (c == size) {
                    this.f24868b[i2] = m18636a(j2, i);
                    return;
                }
                i2 = c;
            }
        } else {
            this.f24869c[i] = null;
            this.f24868b[i] = -1;
        }
    }

    /* renamed from: i */
    public final int m18626i() {
        return this.f24867a.length - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f24873g == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Iterator<E>() { // from class: com.google.common.collect.CompactHashSet.1

            /* renamed from: a */
            public int f24874a;

            /* renamed from: b */
            public int f24875b;

            /* renamed from: c */
            public int f24876c = -1;

            {
                CompactHashSet compactHashSet = CompactHashSet.this;
                this.f24874a = compactHashSet.f24871e;
                this.f24875b = compactHashSet.mo18602h();
            }

            /* renamed from: a */
            public final void m18623a() {
                if (CompactHashSet.this.f24871e != this.f24874a) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f24875b >= 0;
            }

            @Override // java.util.Iterator
            public E next() {
                m18623a();
                if (hasNext()) {
                    int i = this.f24875b;
                    this.f24876c = i;
                    CompactHashSet compactHashSet = CompactHashSet.this;
                    E e = (E) compactHashSet.f24869c[i];
                    this.f24875b = compactHashSet.mo18604e(i);
                    return e;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                m18623a();
                CollectPreconditions.m18681a(this.f24876c >= 0);
                this.f24874a++;
                CompactHashSet compactHashSet = CompactHashSet.this;
                compactHashSet.m18632b(compactHashSet.f24869c[this.f24876c], CompactHashSet.m18633b(compactHashSet.f24868b[this.f24876c]));
                this.f24875b = CompactHashSet.this.mo18608a(this.f24875b, this.f24876c);
                this.f24876c = -1;
            }
        };
    }

    /* renamed from: j */
    public final void m18625j(int i) {
        int length = this.f24868b.length;
        if (i > length) {
            int max = Math.max(1, length >>> 1) + length;
            if (max < 0) {
                max = Integer.MAX_VALUE;
            }
            if (max != length) {
                mo18601i(max);
            }
        }
    }

    /* renamed from: k */
    public final void m18624k(int i) {
        if (this.f24867a.length >= 1073741824) {
            this.f24872f = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.f24870d)) + 1;
        int[] h = m18627h(i);
        long[] jArr = this.f24868b;
        int length = h.length - 1;
        for (int i3 = 0; i3 < this.f24873g; i3++) {
            int b = m18633b(jArr[i3]);
            int i4 = b & length;
            int i5 = h[i4];
            h[i4] = i3;
            jArr[i3] = (b << 32) | (i5 & 4294967295L);
        }
        this.f24872f = i2;
        this.f24867a = h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return m18632b(obj, Hashing.m18431a(obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f24873g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return Arrays.copyOf(this.f24869c, this.f24873g);
    }

    /* renamed from: e */
    public int mo18604e(int i) {
        int i2 = i + 1;
        if (i2 < this.f24873g) {
            return i2;
        }
        return -1;
    }

    /* renamed from: i */
    public void mo18601i(int i) {
        this.f24869c = Arrays.copyOf(this.f24869c, i);
        long[] jArr = this.f24868b;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1L);
        }
        this.f24868b = copyOf;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ObjectArrays.m17887a(this.f24869c, 0, this.f24873g, tArr);
    }

    public CompactHashSet(int i) {
        mo18609a(i, 1.0f);
    }

    /* renamed from: h */
    public int mo18602h() {
        return isEmpty() ? -1 : 0;
    }

    /* renamed from: a */
    public void mo18609a(int i, float f) {
        boolean z = false;
        Preconditions.m19031a(i >= 0, "Initial capacity must be non-negative");
        if (f > 0.0f) {
            z = true;
        }
        Preconditions.m19031a(z, "Illegal load factor");
        int a = Hashing.m18433a(i, f);
        this.f24867a = m18627h(a);
        this.f24870d = f;
        this.f24869c = new Object[i];
        this.f24868b = m18628g(i);
        this.f24872f = Math.max(1, (int) (a * f));
    }

    /* renamed from: a */
    public void mo18607a(int i, E e, int i2) {
        this.f24868b[i] = (i2 << 32) | 4294967295L;
        this.f24869c[i] = e;
    }
}

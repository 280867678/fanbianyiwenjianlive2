package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {

    /* renamed from: a */
    public static final int f39596a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: b */
    public static final Object f39597b = new Object();

    /* renamed from: d */
    public int f39599d;

    /* renamed from: e */
    public long f39600e;

    /* renamed from: f */
    public final int f39601f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f39602g;

    /* renamed from: h */
    public final int f39603h;

    /* renamed from: i */
    public AtomicReferenceArray<Object> f39604i;

    /* renamed from: c */
    public final AtomicLong f39598c = new AtomicLong();

    /* renamed from: j */
    public final AtomicLong f39605j = new AtomicLong();

    public SpscLinkedArrayQueue(int i) {
        int a = Pow2.m4640a(Math.max(8, i));
        int i2 = a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(a + 1);
        this.f39602g = atomicReferenceArray;
        this.f39601f = i2;
        m4804a(a);
        this.f39604i = atomicReferenceArray;
        this.f39603h = i2;
        this.f39600e = i2 - 1;
        m4792b(0L);
    }

    /* renamed from: b */
    public static int m4793b(int i) {
        return i;
    }

    /* renamed from: a */
    public final boolean m4796a(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        m4799a(atomicReferenceArray, i, t);
        m4792b(j + 1);
        return true;
    }

    /* renamed from: b */
    public final AtomicReferenceArray<Object> m4791b(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        m4793b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m4800a(atomicReferenceArray, i);
        m4799a(atomicReferenceArray, i, (Object) null);
        return atomicReferenceArray2;
    }

    /* renamed from: c */
    public final long m4789c() {
        return this.f39605j.get();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: d */
    public final long m4788d() {
        return this.f39598c.get();
    }

    /* renamed from: e */
    public T m4787e() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f39604i;
        long a = m4805a();
        int i = this.f39603h;
        T t = (T) m4800a(atomicReferenceArray, m4802a(a, i));
        return t == f39597b ? m4798a(m4791b(atomicReferenceArray, i + 1), a, i) : t;
    }

    /* renamed from: f */
    public int m4786f() {
        long c = m4789c();
        while (true) {
            long d = m4788d();
            long c2 = m4789c();
            if (c == c2) {
                return (int) (d - c2);
            }
            c = c2;
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return m4788d() == m4789c();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(T t) {
        if (t != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f39602g;
            long b = m4794b();
            int i = this.f39601f;
            int a = m4802a(b, i);
            if (b < this.f39600e) {
                return m4796a(atomicReferenceArray, t, b, a);
            }
            long j = this.f39599d + b;
            if (m4800a(atomicReferenceArray, m4802a(j, i)) == null) {
                this.f39600e = j - 1;
                return m4796a(atomicReferenceArray, t, b, a);
            } else if (m4800a(atomicReferenceArray, m4802a(1 + b, i)) == null) {
                return m4796a(atomicReferenceArray, t, b, a);
            } else {
                m4797a(atomicReferenceArray, b, a, t, i);
                return true;
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f39604i;
        long a = m4805a();
        int i = this.f39603h;
        int a2 = m4802a(a, i);
        T t = (T) m4800a(atomicReferenceArray, a2);
        boolean z = t == f39597b;
        if (t != null && !z) {
            m4799a(atomicReferenceArray, a2, (Object) null);
            m4803a(a + 1);
            return t;
        } else if (z) {
            return m4790b(m4791b(atomicReferenceArray, i + 1), a, i);
        } else {
            return null;
        }
    }

    /* renamed from: a */
    public final void m4797a(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f39602g = atomicReferenceArray2;
        this.f39600e = (j2 + j) - 1;
        m4799a(atomicReferenceArray2, i, t);
        m4795a(atomicReferenceArray, atomicReferenceArray2);
        m4799a(atomicReferenceArray, i, f39597b);
        m4792b(j + 1);
    }

    /* renamed from: b */
    public final T m4790b(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f39604i = atomicReferenceArray;
        int a = m4802a(j, i);
        T t = (T) m4800a(atomicReferenceArray, a);
        if (t != null) {
            m4799a(atomicReferenceArray, a, (Object) null);
            m4803a(j + 1);
        }
        return t;
    }

    /* renamed from: b */
    public final long m4794b() {
        return this.f39598c.get();
    }

    /* renamed from: b */
    public final void m4792b(long j) {
        this.f39598c.lazySet(j);
    }

    /* renamed from: a */
    public final void m4795a(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        int length = atomicReferenceArray.length() - 1;
        m4793b(length);
        m4799a(atomicReferenceArray, length, atomicReferenceArray2);
    }

    /* renamed from: a */
    public final T m4798a(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f39604i = atomicReferenceArray;
        return (T) m4800a(atomicReferenceArray, m4802a(j, i));
    }

    /* renamed from: a */
    public final void m4804a(int i) {
        this.f39599d = Math.min(i / 4, f39596a);
    }

    /* renamed from: a */
    public final long m4805a() {
        return this.f39605j.get();
    }

    /* renamed from: a */
    public final void m4803a(long j) {
        this.f39605j.lazySet(j);
    }

    /* renamed from: a */
    public static int m4802a(long j, int i) {
        int i2 = ((int) j) & i;
        m4793b(i2);
        return i2;
    }

    /* renamed from: a */
    public static void m4799a(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    /* renamed from: a */
    public static <E> Object m4800a(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    /* renamed from: a */
    public boolean m4801a(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f39602g;
        long d = m4788d();
        int i = this.f39601f;
        long j = 2 + d;
        if (m4800a(atomicReferenceArray, m4802a(j, i)) == null) {
            int a = m4802a(d, i);
            m4799a(atomicReferenceArray, a + 1, t2);
            m4799a(atomicReferenceArray, a, t);
            m4792b(j);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f39602g = atomicReferenceArray2;
        int a2 = m4802a(d, i);
        m4799a(atomicReferenceArray2, a2 + 1, t2);
        m4799a(atomicReferenceArray2, a2, t);
        m4795a(atomicReferenceArray, atomicReferenceArray2);
        m4799a(atomicReferenceArray, a2, f39597b);
        m4792b(j);
        return true;
    }
}

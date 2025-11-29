package io1.reactivex.p484b0.p494f;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import io1.reactivex.p484b0.p487c.SimplePlainQueue;
import io1.reactivex.p484b0.p497i.Pow2;

/* renamed from: f.a.b0.f.a */
/* loaded from: classes2.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {

    /* renamed from: j */
    public static final int f20673j = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: k */
    public static final Object f20674k = new Object();

    /* renamed from: c */
    public int f20676c;

    /* renamed from: d */
    public long f20677d;

    /* renamed from: e */
    public final int f20678e;

    /* renamed from: f */
    public AtomicReferenceArray<Object> f20679f;

    /* renamed from: g */
    public final int f20680g;

    /* renamed from: h */
    public AtomicReferenceArray<Object> f20681h;

    /* renamed from: b */
    public final AtomicLong f20675b = new AtomicLong();

    /* renamed from: i */
    public final AtomicLong f20682i = new AtomicLong();

    public SpscLinkedArrayQueue(int i) {
        int a = Pow2.m609a(Math.max(8, i));
        int i2 = a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(a + 1);
        this.f20679f = atomicReferenceArray;
        this.f20678e = i2;
        m685a(a);
        this.f20681h = atomicReferenceArray;
        this.f20680g = i2;
        this.f20677d = i2 - 1;
        m674b(0L);
    }

    /* renamed from: b */
    public static int m675b(int i) {
        return i;
    }

    /* renamed from: a */
    public final boolean m678a(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        m681a(atomicReferenceArray, i, t);
        m674b(j + 1);
        return true;
    }

    /* renamed from: b */
    public final long m676b() {
        return this.f20675b.get();
    }

    /* renamed from: c */
    public final long m672c() {
        return this.f20682i.get();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: d */
    public final long m671d() {
        return this.f20675b.get();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return m671d() == m672c();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean offer(T t) {
        if (t != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f20679f;
            long b = m676b();
            int i = this.f20678e;
            int a = m683a(b, i);
            if (b < this.f20677d) {
                return m678a(atomicReferenceArray, t, b, a);
            }
            long j = this.f20676c + b;
            if (m673b(atomicReferenceArray, m683a(j, i)) == null) {
                this.f20677d = j - 1;
                return m678a(atomicReferenceArray, t, b, a);
            } else if (m673b(atomicReferenceArray, m683a(1 + b, i)) == null) {
                return m678a(atomicReferenceArray, t, b, a);
            } else {
                m679a(atomicReferenceArray, b, a, t, i);
                return true;
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    @Override // p481f.p482a.p484b0.p487c.SimplePlainQueue, p481f.p482a.p484b0.p487c.SimpleQueue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f20681h;
        long a = m686a();
        int i = this.f20680g;
        int a2 = m683a(a, i);
        T t = (T) m673b(atomicReferenceArray, a2);
        boolean z = t == f20674k;
        if (t != null && !z) {
            m681a(atomicReferenceArray, a2, (Object) null);
            m684a(a + 1);
            return t;
        } else if (z) {
            return m680a(m682a(atomicReferenceArray, i + 1), a, i);
        } else {
            return null;
        }
    }

    /* renamed from: b */
    public final void m674b(long j) {
        this.f20675b.lazySet(j);
    }

    /* renamed from: b */
    public static <E> Object m673b(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    /* renamed from: a */
    public final void m679a(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f20679f = atomicReferenceArray2;
        this.f20677d = (j2 + j) - 1;
        m681a(atomicReferenceArray2, i, t);
        m677a(atomicReferenceArray, atomicReferenceArray2);
        m681a(atomicReferenceArray, i, f20674k);
        m674b(j + 1);
    }

    /* renamed from: a */
    public final void m677a(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        int length = atomicReferenceArray.length() - 1;
        m675b(length);
        m681a(atomicReferenceArray, length, atomicReferenceArray2);
    }

    /* renamed from: a */
    public final AtomicReferenceArray<Object> m682a(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        m675b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m673b(atomicReferenceArray, i);
        m681a(atomicReferenceArray, i, (Object) null);
        return atomicReferenceArray2;
    }

    /* renamed from: a */
    public final T m680a(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f20681h = atomicReferenceArray;
        int a = m683a(j, i);
        T t = (T) m673b(atomicReferenceArray, a);
        if (t != null) {
            m681a(atomicReferenceArray, a, (Object) null);
            m684a(j + 1);
        }
        return t;
    }

    /* renamed from: a */
    public final void m685a(int i) {
        this.f20676c = Math.min(i / 4, f20673j);
    }

    /* renamed from: a */
    public final long m686a() {
        return this.f20682i.get();
    }

    /* renamed from: a */
    public final void m684a(long j) {
        this.f20682i.lazySet(j);
    }

    /* renamed from: a */
    public static int m683a(long j, int i) {
        int i2 = ((int) j) & i;
        m675b(i2);
        return i2;
    }

    /* renamed from: a */
    public static void m681a(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }
}

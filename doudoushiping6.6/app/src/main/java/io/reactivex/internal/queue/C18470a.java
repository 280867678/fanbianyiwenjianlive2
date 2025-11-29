package io.reactivex.internal.queue;

import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.util.C18531l;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: io.reactivex.internal.queue.a */
/* loaded from: classes3.dex */
public final class C18470a<T> implements AbstractC17830n<T> {

    /* renamed from: a */
    static final int f58786a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j */
    private static final Object f58787j = new Object();

    /* renamed from: c */
    int f58789c;

    /* renamed from: d */
    long f58790d;

    /* renamed from: e */
    final int f58791e;

    /* renamed from: f */
    AtomicReferenceArray<Object> f58792f;

    /* renamed from: g */
    final int f58793g;

    /* renamed from: h */
    AtomicReferenceArray<Object> f58794h;

    /* renamed from: b */
    final AtomicLong f58788b = new AtomicLong();

    /* renamed from: i */
    final AtomicLong f58795i = new AtomicLong();

    /* renamed from: b */
    private static int m16650b(int i) {
        return i;
    }

    public C18470a(int i) {
        int a = C18531l.m16539a(Math.max(8, i));
        int i2 = a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(a + 1);
        this.f58792f = atomicReferenceArray;
        this.f58791e = i2;
        m16660a(a);
        this.f58794h = atomicReferenceArray;
        this.f58793g = i2;
        this.f58790d = i2 - 1;
        m16659a(0L);
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(T t) {
        if (t != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f58792f;
            long e = m16644e();
            int i = this.f58791e;
            int a = m16658a(e, i);
            if (e < this.f58790d) {
                return m16653a(atomicReferenceArray, t, e, a);
            }
            long j = this.f58789c + e;
            if (m16648b(atomicReferenceArray, m16658a(j, i)) == null) {
                this.f58790d = j - 1;
                return m16653a(atomicReferenceArray, t, e, a);
            } else if (m16648b(atomicReferenceArray, m16658a(1 + e, i)) == null) {
                return m16653a(atomicReferenceArray, t, e, a);
            } else {
                m16654a(atomicReferenceArray, e, a, t, i);
                return true;
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    /* renamed from: a */
    private boolean m16653a(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        m16656a(atomicReferenceArray, i, t);
        m16659a(j + 1);
        return true;
    }

    /* renamed from: a */
    private void m16654a(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f58792f = atomicReferenceArray2;
        this.f58790d = (j2 + j) - 1;
        m16656a(atomicReferenceArray2, i, t);
        m16652a(atomicReferenceArray, atomicReferenceArray2);
        m16656a(atomicReferenceArray, i, f58787j);
        m16659a(j + 1);
    }

    /* renamed from: a */
    private void m16652a(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m16656a(atomicReferenceArray, m16650b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: a */
    private AtomicReferenceArray<Object> m16657a(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        int b = m16650b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m16648b(atomicReferenceArray, b);
        m16656a(atomicReferenceArray, b, (Object) null);
        return atomicReferenceArray2;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17830n, io.reactivex.internal.p472a.AbstractC17831o
    @AbstractC17759f
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f58794h;
        long f = m16643f();
        int i = this.f58793g;
        int a = m16658a(f, i);
        T t = (T) m16648b(atomicReferenceArray, a);
        boolean z = t == f58787j;
        if (t != null && !z) {
            m16656a(atomicReferenceArray, a, (Object) null);
            m16649b(f + 1);
            return t;
        } else if (z) {
            return m16655a(m16657a(atomicReferenceArray, i + 1), f, i);
        } else {
            return null;
        }
    }

    /* renamed from: a */
    private T m16655a(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f58794h = atomicReferenceArray;
        int a = m16658a(j, i);
        T t = (T) m16648b(atomicReferenceArray, a);
        if (t != null) {
            m16656a(atomicReferenceArray, a, (Object) null);
            m16649b(j + 1);
        }
        return t;
    }

    /* renamed from: a */
    public T m16661a() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f58794h;
        long f = m16643f();
        int i = this.f58793g;
        T t = (T) m16648b(atomicReferenceArray, m16658a(f, i));
        return t == f58787j ? m16647b(m16657a(atomicReferenceArray, i + 1), f, i) : t;
    }

    /* renamed from: b */
    private T m16647b(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f58794h = atomicReferenceArray;
        return (T) m16648b(atomicReferenceArray, m16658a(j, i));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: b */
    public int m16651b() {
        long d = m16645d();
        while (true) {
            long c = m16646c();
            long d2 = m16645d();
            if (d == d2) {
                return (int) (c - d2);
            }
            d = d2;
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return m16646c() == m16645d();
    }

    /* renamed from: a */
    private void m16660a(int i) {
        this.f58789c = Math.min(i / 4, f58786a);
    }

    /* renamed from: c */
    private long m16646c() {
        return this.f58788b.get();
    }

    /* renamed from: d */
    private long m16645d() {
        return this.f58795i.get();
    }

    /* renamed from: e */
    private long m16644e() {
        return this.f58788b.get();
    }

    /* renamed from: f */
    private long m16643f() {
        return this.f58795i.get();
    }

    /* renamed from: a */
    private void m16659a(long j) {
        this.f58788b.lazySet(j);
    }

    /* renamed from: b */
    private void m16649b(long j) {
        this.f58795i.lazySet(j);
    }

    /* renamed from: a */
    private static int m16658a(long j, int i) {
        return m16650b(((int) j) & i);
    }

    /* renamed from: a */
    private static void m16656a(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    /* renamed from: b */
    private static <E> Object m16648b(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f58792f;
        long c = m16646c();
        int i = this.f58791e;
        long j = 2 + c;
        if (m16648b(atomicReferenceArray, m16658a(j, i)) == null) {
            int a = m16658a(c, i);
            m16656a(atomicReferenceArray, a + 1, t2);
            m16656a(atomicReferenceArray, a, t);
            m16659a(j);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f58792f = atomicReferenceArray2;
        int a2 = m16658a(c, i);
        m16656a(atomicReferenceArray2, a2 + 1, t2);
        m16656a(atomicReferenceArray2, a2, t);
        m16652a(atomicReferenceArray, atomicReferenceArray2);
        m16656a(atomicReferenceArray, a2, f58787j);
        m16659a(j);
        return true;
    }
}

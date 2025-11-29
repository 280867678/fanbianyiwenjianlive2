package p397d.p398a.p405r.p414f;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p397d.p398a.p405r.p408c.AbstractC7314c;
import p397d.p398a.p405r.p416h.C7401g;

/* renamed from: d.a.r.f.a */
/* loaded from: classes2.dex */
public final class C7364a<T> implements AbstractC7314c {

    /* renamed from: a */
    static final int f29677a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: b */
    private static final Object f29678b = new Object();

    /* renamed from: d */
    int f29680d;

    /* renamed from: e */
    long f29681e;

    /* renamed from: f */
    final int f29682f;

    /* renamed from: g */
    AtomicReferenceArray<Object> f29683g;

    /* renamed from: h */
    final int f29684h;

    /* renamed from: i */
    AtomicReferenceArray<Object> f29685i;

    /* renamed from: c */
    final AtomicLong f29679c = new AtomicLong();

    /* renamed from: j */
    final AtomicLong f29686j = new AtomicLong();

    public C7364a(int i) {
        int m2422a = C7401g.m2422a(Math.max(8, i));
        int i2 = m2422a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(m2422a + 1);
        this.f29683g = atomicReferenceArray;
        this.f29682f = i2;
        m2488a(m2422a);
        this.f29685i = atomicReferenceArray;
        this.f29684h = i2;
        this.f29681e = i2 - 1;
        m2474o(0L);
    }

    /* renamed from: a */
    private void m2488a(int i) {
        this.f29680d = Math.min(i / 4, f29677a);
    }

    /* renamed from: b */
    private static int m2487b(int i) {
        return i;
    }

    /* renamed from: c */
    private static int m2486c(long j, int i) {
        return m2487b(((int) j) & i);
    }

    /* renamed from: d */
    private long m2485d() {
        return this.f29686j.get();
    }

    /* renamed from: e */
    private long m2484e() {
        return this.f29679c.get();
    }

    /* renamed from: f */
    private long m2483f() {
        return this.f29686j.get();
    }

    /* renamed from: g */
    private static <E> Object m2482g(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    /* renamed from: h */
    private AtomicReferenceArray<Object> m2481h(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        int m2487b = m2487b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m2482g(atomicReferenceArray, m2487b);
        m2476m(atomicReferenceArray, m2487b, null);
        return atomicReferenceArray2;
    }

    /* renamed from: i */
    private long m2480i() {
        return this.f29679c.get();
    }

    /* renamed from: j */
    private T m2479j(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f29685i = atomicReferenceArray;
        int m2486c = m2486c(j, i);
        T t = (T) m2482g(atomicReferenceArray, m2486c);
        if (t != null) {
            m2476m(atomicReferenceArray, m2486c, null);
            m2477l(j + 1);
        }
        return t;
    }

    /* renamed from: k */
    private void m2478k(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f29683g = atomicReferenceArray2;
        this.f29681e = (j2 + j) - 1;
        m2476m(atomicReferenceArray2, i, t);
        m2475n(atomicReferenceArray, atomicReferenceArray2);
        m2476m(atomicReferenceArray, i, f29678b);
        m2474o(j + 1);
    }

    /* renamed from: l */
    private void m2477l(long j) {
        this.f29686j.lazySet(j);
    }

    /* renamed from: m */
    private static void m2476m(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    /* renamed from: n */
    private void m2475n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m2476m(atomicReferenceArray, m2487b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: o */
    private void m2474o(long j) {
        this.f29679c.lazySet(j);
    }

    /* renamed from: p */
    private boolean m2473p(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        m2476m(atomicReferenceArray, i, t);
        m2474o(j + 1);
        return true;
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public boolean isEmpty() {
        return m2480i() == m2483f();
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public boolean offer(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.f29683g;
        long m2484e = m2484e();
        int i = this.f29682f;
        int m2486c = m2486c(m2484e, i);
        if (m2484e < this.f29681e) {
            return m2473p(atomicReferenceArray, t, m2484e, m2486c);
        }
        long j = this.f29680d + m2484e;
        if (m2482g(atomicReferenceArray, m2486c(j, i)) == null) {
            this.f29681e = j - 1;
            return m2473p(atomicReferenceArray, t, m2484e, m2486c);
        } else if (m2482g(atomicReferenceArray, m2486c(1 + m2484e, i)) == null) {
            return m2473p(atomicReferenceArray, t, m2484e, m2486c);
        } else {
            m2478k(atomicReferenceArray, m2484e, m2486c, t, i);
            return true;
        }
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f29685i;
        long m2485d = m2485d();
        int i = this.f29684h;
        int m2486c = m2486c(m2485d, i);
        T t = (T) m2482g(atomicReferenceArray, m2486c);
        boolean z = t == f29678b;
        if (t == null || z) {
            if (!z) {
                return null;
            }
            return m2479j(m2481h(atomicReferenceArray, i + 1), m2485d, i);
        }
        m2476m(atomicReferenceArray, m2486c, null);
        m2477l(m2485d + 1);
        return t;
    }
}

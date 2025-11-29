package p392d.p393a.p400r.p409f;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p392d.p393a.p400r.p403c.AbstractC6972c;
import p392d.p393a.p400r.p411h.C7059g;

/* renamed from: d.a.r.f.a */
/* loaded from: classes2.dex */
public final class C7022a<T> implements AbstractC6972c {

    /* renamed from: a */
    static final int f28919a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: b */
    private static final Object f28920b = new Object();

    /* renamed from: d */
    int f28922d;

    /* renamed from: e */
    long f28923e;

    /* renamed from: f */
    final int f28924f;

    /* renamed from: g */
    AtomicReferenceArray<Object> f28925g;

    /* renamed from: h */
    final int f28926h;

    /* renamed from: i */
    AtomicReferenceArray<Object> f28927i;

    /* renamed from: c */
    final AtomicLong f28921c = new AtomicLong();

    /* renamed from: j */
    final AtomicLong f28928j = new AtomicLong();

    public C7022a(int i) {
        int m2293a = C7059g.m2293a(Math.max(8, i));
        int i2 = m2293a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(m2293a + 1);
        this.f28925g = atomicReferenceArray;
        this.f28924f = i2;
        m2359a(m2293a);
        this.f28927i = atomicReferenceArray;
        this.f28926h = i2;
        this.f28923e = i2 - 1;
        m2345o(0L);
    }

    /* renamed from: a */
    private void m2359a(int i) {
        this.f28922d = Math.min(i / 4, f28919a);
    }

    /* renamed from: b */
    private static int m2358b(int i) {
        return i;
    }

    /* renamed from: c */
    private static int m2357c(long j, int i) {
        return m2358b(((int) j) & i);
    }

    /* renamed from: d */
    private long m2356d() {
        return this.f28928j.get();
    }

    /* renamed from: e */
    private long m2355e() {
        return this.f28921c.get();
    }

    /* renamed from: f */
    private long m2354f() {
        return this.f28928j.get();
    }

    /* renamed from: g */
    private static <E> Object m2353g(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    /* renamed from: h */
    private AtomicReferenceArray<Object> m2352h(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        int m2358b = m2358b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m2353g(atomicReferenceArray, m2358b);
        m2347m(atomicReferenceArray, m2358b, null);
        return atomicReferenceArray2;
    }

    /* renamed from: i */
    private long m2351i() {
        return this.f28921c.get();
    }

    /* renamed from: j */
    private T m2350j(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f28927i = atomicReferenceArray;
        int m2357c = m2357c(j, i);
        T t = (T) m2353g(atomicReferenceArray, m2357c);
        if (t != null) {
            m2347m(atomicReferenceArray, m2357c, null);
            m2348l(j + 1);
        }
        return t;
    }

    /* renamed from: k */
    private void m2349k(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f28925g = atomicReferenceArray2;
        this.f28923e = (j2 + j) - 1;
        m2347m(atomicReferenceArray2, i, t);
        m2346n(atomicReferenceArray, atomicReferenceArray2);
        m2347m(atomicReferenceArray, i, f28920b);
        m2345o(j + 1);
    }

    /* renamed from: l */
    private void m2348l(long j) {
        this.f28928j.lazySet(j);
    }

    /* renamed from: m */
    private static void m2347m(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    /* renamed from: n */
    private void m2346n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m2347m(atomicReferenceArray, m2358b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: o */
    private void m2345o(long j) {
        this.f28921c.lazySet(j);
    }

    /* renamed from: p */
    private boolean m2344p(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        m2347m(atomicReferenceArray, i, t);
        m2345o(j + 1);
        return true;
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public boolean isEmpty() {
        return m2351i() == m2354f();
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public boolean offer(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.f28925g;
        long m2355e = m2355e();
        int i = this.f28924f;
        int m2357c = m2357c(m2355e, i);
        if (m2355e < this.f28923e) {
            return m2344p(atomicReferenceArray, t, m2355e, m2357c);
        }
        long j = this.f28922d + m2355e;
        if (m2353g(atomicReferenceArray, m2357c(j, i)) == null) {
            this.f28923e = j - 1;
            return m2344p(atomicReferenceArray, t, m2355e, m2357c);
        } else if (m2353g(atomicReferenceArray, m2357c(1 + m2355e, i)) == null) {
            return m2344p(atomicReferenceArray, t, m2355e, m2357c);
        } else {
            m2349k(atomicReferenceArray, m2355e, m2357c, t, i);
            return true;
        }
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f28927i;
        long m2356d = m2356d();
        int i = this.f28926h;
        int m2357c = m2357c(m2356d, i);
        T t = (T) m2353g(atomicReferenceArray, m2357c);
        boolean z = t == f28920b;
        if (t == null || z) {
            if (!z) {
                return null;
            }
            return m2350j(m2352h(atomicReferenceArray, i + 1), m2356d, i);
        }
        m2347m(atomicReferenceArray, m2357c, null);
        m2348l(m2356d + 1);
        return t;
    }
}

package p393d.p394a.p401r.p410f;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p393d.p394a.p401r.p404c.AbstractC6945c;
import p393d.p394a.p401r.p412h.C7032g;

/* renamed from: d.a.r.f.a */
/* loaded from: classes2.dex */
public final class C6995a<T> implements AbstractC6945c {

    /* renamed from: a */
    static final int f26070a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: b */
    private static final Object f26071b = new Object();

    /* renamed from: d */
    int f26073d;

    /* renamed from: e */
    long f26074e;

    /* renamed from: f */
    final int f26075f;

    /* renamed from: g */
    AtomicReferenceArray<Object> f26076g;

    /* renamed from: h */
    final int f26077h;

    /* renamed from: i */
    AtomicReferenceArray<Object> f26078i;

    /* renamed from: c */
    final AtomicLong f26072c = new AtomicLong();

    /* renamed from: j */
    final AtomicLong f26079j = new AtomicLong();

    public C6995a(int i) {
        int m30160a = C7032g.m30160a(Math.max(8, i));
        int i2 = m30160a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(m30160a + 1);
        this.f26076g = atomicReferenceArray;
        this.f26075f = i2;
        m30081a(m30160a);
        this.f26078i = atomicReferenceArray;
        this.f26077h = i2;
        this.f26074e = i2 - 1;
        m30095o(0L);
    }

    /* renamed from: a */
    private void m30081a(int i) {
        this.f26073d = Math.min(i / 4, f26070a);
    }

    /* renamed from: b */
    private static int m30082b(int i) {
        return i;
    }

    /* renamed from: c */
    private static int m30083c(long j, int i) {
        return m30082b(((int) j) & i);
    }

    /* renamed from: d */
    private long m30084d() {
        return this.f26079j.get();
    }

    /* renamed from: e */
    private long m30085e() {
        return this.f26072c.get();
    }

    /* renamed from: f */
    private long m30086f() {
        return this.f26079j.get();
    }

    /* renamed from: g */
    private static <E> Object m30087g(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    /* renamed from: h */
    private AtomicReferenceArray<Object> m30088h(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        int m30082b = m30082b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m30087g(atomicReferenceArray, m30082b);
        m30093m(atomicReferenceArray, m30082b, null);
        return atomicReferenceArray2;
    }

    /* renamed from: i */
    private long m30089i() {
        return this.f26072c.get();
    }

    /* renamed from: j */
    private T m30090j(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.f26078i = atomicReferenceArray;
        int m30083c = m30083c(j, i);
        T t = (T) m30087g(atomicReferenceArray, m30083c);
        if (t != null) {
            m30093m(atomicReferenceArray, m30083c, null);
            m30092l(j + 1);
        }
        return t;
    }

    /* renamed from: k */
    private void m30091k(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i, T t, long j2) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f26076g = atomicReferenceArray2;
        this.f26074e = (j2 + j) - 1;
        m30093m(atomicReferenceArray2, i, t);
        m30094n(atomicReferenceArray, atomicReferenceArray2);
        m30093m(atomicReferenceArray, i, f26071b);
        m30095o(j + 1);
    }

    /* renamed from: l */
    private void m30092l(long j) {
        this.f26079j.lazySet(j);
    }

    /* renamed from: m */
    private static void m30093m(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    /* renamed from: n */
    private void m30094n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m30093m(atomicReferenceArray, m30082b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: o */
    private void m30095o(long j) {
        this.f26072c.lazySet(j);
    }

    /* renamed from: p */
    private boolean m30096p(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j, int i) {
        m30093m(atomicReferenceArray, i, t);
        m30095o(j + 1);
        return true;
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public boolean isEmpty() {
        return m30089i() == m30086f();
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public boolean offer(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.f26076g;
        long m30085e = m30085e();
        int i = this.f26075f;
        int m30083c = m30083c(m30085e, i);
        if (m30085e < this.f26074e) {
            return m30096p(atomicReferenceArray, t, m30085e, m30083c);
        }
        long j = this.f26073d + m30085e;
        if (m30087g(atomicReferenceArray, m30083c(j, i)) == null) {
            this.f26074e = j - 1;
            return m30096p(atomicReferenceArray, t, m30085e, m30083c);
        } else if (m30087g(atomicReferenceArray, m30083c(1 + m30085e, i)) == null) {
            return m30096p(atomicReferenceArray, t, m30085e, m30083c);
        } else {
            m30091k(atomicReferenceArray, m30085e, m30083c, t, i);
            return true;
        }
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f26078i;
        long m30084d = m30084d();
        int i = this.f26077h;
        int m30083c = m30083c(m30084d, i);
        T t = (T) m30087g(atomicReferenceArray, m30083c);
        boolean z = t == f26071b;
        if (t == null || z) {
            if (!z) {
                return null;
            }
            return m30090j(m30088h(atomicReferenceArray, i + 1), m30084d, i);
        }
        m30093m(atomicReferenceArray, m30083c, null);
        m30092l(m30084d + 1);
        return t;
    }
}

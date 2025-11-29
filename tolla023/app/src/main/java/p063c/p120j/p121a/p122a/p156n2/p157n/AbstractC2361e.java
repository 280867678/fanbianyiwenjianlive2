package p063c.p120j.p121a.p122a.p156n2.p157n;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p063c.p120j.p121a.p122a.p126e2.AbstractC1793h;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2344g;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2349k;
import p063c.p120j.p121a.p122a.p156n2.C2348j;
import p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.n2.n.e */
/* loaded from: classes.dex */
public abstract class AbstractC2361e implements AbstractC2344g {

    /* renamed from: a */
    private final ArrayDeque<C2363b> f9982a = new ArrayDeque<>();

    /* renamed from: b */
    private final ArrayDeque<AbstractC2349k> f9983b;

    /* renamed from: c */
    private final PriorityQueue<C2363b> f9984c;

    /* renamed from: d */
    private C2363b f9985d;

    /* renamed from: e */
    private long f9986e;

    /* renamed from: f */
    private long f9987f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.n.e$b */
    /* loaded from: classes.dex */
    public static final class C2363b extends C2348j implements Comparable<C2363b> {

        /* renamed from: j */
        private long f9988j;

        private C2363b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: v */
        public int compareTo(C2363b c2363b) {
            if (m20850k() != c2363b.m20850k()) {
                return m20850k() ? 1 : -1;
            }
            long j = this.f7759e - c2363b.f7759e;
            if (j == 0) {
                j = this.f9988j - c2363b.f9988j;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.n2.n.e$c */
    /* loaded from: classes.dex */
    public static final class C2364c extends AbstractC2349k {

        /* renamed from: f */
        private AbstractC1793h.AbstractC1794a<C2364c> f9989f;

        public C2364c(AbstractC1793h.AbstractC1794a<C2364c> abstractC1794a) {
            this.f9989f = abstractC1794a;
        }

        @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1793h
        /* renamed from: n */
        public final void mo11733n() {
            this.f9989f.mo19109a(this);
        }
    }

    public AbstractC2361e() {
        for (int i = 0; i < 10; i++) {
            this.f9982a.add(new C2363b());
        }
        this.f9983b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f9983b.add(new C2364c(new AbstractC1793h.AbstractC1794a() { // from class: c.j.a.a.n2.n.b
                @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1793h.AbstractC1794a
                /* renamed from: a */
                public final void mo19109a(AbstractC1793h abstractC1793h) {
                    AbstractC2361e.this.m19015n((AbstractC2361e.C2364c) abstractC1793h);
                }
            }));
        }
        this.f9984c = new PriorityQueue<>();
    }

    /* renamed from: m */
    private void m19016m(C2363b c2363b) {
        c2363b.mo19120f();
        this.f9982a.add(c2363b);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2344g
    /* renamed from: a */
    public void mo19028a(long j) {
        this.f9986e = j;
    }

    /* renamed from: e */
    protected abstract AbstractC2343f mo19024e();

    /* renamed from: f */
    protected abstract void mo19023f(C2348j c2348j);

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public void flush() {
        this.f9987f = 0L;
        this.f9986e = 0L;
        while (!this.f9984c.isEmpty()) {
            m19016m((C2363b) C2500p0.m18394i(this.f9984c.poll()));
        }
        C2363b c2363b = this.f9985d;
        if (c2363b != null) {
            m19016m(c2363b);
            this.f9985d = null;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: g */
    public C2348j mo19026c() {
        C2469f.m18566f(this.f9985d == null);
        if (this.f9982a.isEmpty()) {
            return null;
        }
        C2363b pollFirst = this.f9982a.pollFirst();
        this.f9985d = pollFirst;
        return pollFirst;
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: h */
    public AbstractC2349k mo19027b() {
        AbstractC2349k abstractC2349k;
        if (this.f9983b.isEmpty()) {
            return null;
        }
        while (!this.f9984c.isEmpty() && ((C2363b) C2500p0.m18394i(this.f9984c.peek())).f7759e <= this.f9986e) {
            C2363b c2363b = (C2363b) C2500p0.m18394i(this.f9984c.poll());
            if (c2363b.m20850k()) {
                abstractC2349k = (AbstractC2349k) C2500p0.m18394i(this.f9983b.pollFirst());
                abstractC2349k.m20855e(4);
            } else {
                mo19023f(c2363b);
                if (mo19018k()) {
                    AbstractC2343f mo19024e = mo19024e();
                    abstractC2349k = (AbstractC2349k) C2500p0.m18394i(this.f9983b.pollFirst());
                    abstractC2349k.m19119o(c2363b.f7759e, mo19024e, Long.MAX_VALUE);
                } else {
                    m19016m(c2363b);
                }
            }
            m19016m(c2363b);
            return abstractC2349k;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final AbstractC2349k m19020i() {
        return this.f9983b.pollFirst();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final long m19019j() {
        return this.f9986e;
    }

    /* renamed from: k */
    protected abstract boolean mo19018k();

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: l */
    public void mo19025d(C2348j c2348j) {
        C2469f.m18571a(c2348j == this.f9985d);
        C2363b c2363b = (C2363b) c2348j;
        if (c2363b.m20851j()) {
            m19016m(c2363b);
        } else {
            long j = this.f9987f;
            this.f9987f = 1 + j;
            c2363b.f9988j = j;
            this.f9984c.add(c2363b);
        }
        this.f9985d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m19015n(AbstractC2349k abstractC2349k) {
        abstractC2349k.mo19120f();
        this.f9983b.add(abstractC2349k);
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public void release() {
    }
}

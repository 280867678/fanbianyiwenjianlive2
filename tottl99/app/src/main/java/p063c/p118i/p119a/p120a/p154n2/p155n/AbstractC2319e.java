package p063c.p118i.p119a.p120a.p154n2.p155n;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1751h;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2302g;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2307k;
import p063c.p118i.p119a.p120a.p154n2.C2306j;
import p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.n.e */
/* loaded from: classes.dex */
public abstract class AbstractC2319e implements AbstractC2302g {

    /* renamed from: a */
    private final ArrayDeque<C2321b> f9948a = new ArrayDeque<>();

    /* renamed from: b */
    private final ArrayDeque<AbstractC2307k> f9949b;

    /* renamed from: c */
    private final PriorityQueue<C2321b> f9950c;

    /* renamed from: d */
    private C2321b f9951d;

    /* renamed from: e */
    private long f9952e;

    /* renamed from: f */
    private long f9953f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.n.e$b */
    /* loaded from: classes.dex */
    public static final class C2321b extends C2306j implements Comparable<C2321b> {

        /* renamed from: j */
        private long f9954j;

        private C2321b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: v */
        public int compareTo(C2321b c2321b) {
            if (mo7382k() != c2321b.mo7382k()) {
                return mo7382k() ? 1 : -1;
            }
            long j = this.f7725e - c2321b.f7725e;
            if (j == 0) {
                j = this.f9954j - c2321b.f9954j;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.n.e$c */
    /* loaded from: classes.dex */
    public static final class C2322c extends AbstractC2307k {

        /* renamed from: f */
        private AbstractC1751h.AbstractC1752a<C2322c> f9955f;

        public C2322c(AbstractC1751h.AbstractC1752a<C2322c> abstractC1752a) {
            this.f9955f = abstractC1752a;
        }

        @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1751h
        /* renamed from: n */
        public final void mo7402n() {
            this.f9955f.mo7403a(this);
        }
    }

    public AbstractC2319e() {
        for (int i = 0; i < 10; i++) {
            this.f9948a.add(new C2321b());
        }
        this.f9949b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f9949b.add(new C2322c(new AbstractC1751h.AbstractC1752a() { // from class: c.i.a.a.n2.n.b
                @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1751h.AbstractC1752a
                /* renamed from: a */
                public final void mo7403a(AbstractC1751h abstractC1751h) {
                    AbstractC2319e.this.mo8635n((AbstractC2319e.C2322c) abstractC1751h);
                }
            }));
        }
        this.f9950c = new PriorityQueue<>();
    }

    /* renamed from: m */
    private void m11221m(C2321b c2321b) {
        c2321b.mo7377f();
        this.f9948a.add(c2321b);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2302g
    /* renamed from: a */
    public void mo8587a(long j) {
        this.f9952e = j;
    }

    /* renamed from: e */
    protected abstract AbstractC2301f mo8603e();

    /* renamed from: f */
    protected abstract void mo8604f(C2306j c2306j);

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public void flush() {
        this.f9953f = 0L;
        this.f9952e = 0L;
        while (!this.f9950c.isEmpty()) {
            m11221m((C2321b) C2458p0.m11962i(this.f9950c.poll()));
        }
        C2321b c2321b = this.f9951d;
        if (c2321b != null) {
            m11221m(c2321b);
            this.f9951d = null;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: g */
    public C2306j mo7389c() {
        C2427f.m11767f(this.f9951d == null);
        if (this.f9948a.isEmpty()) {
            return null;
        }
        C2321b pollFirst = this.f9948a.pollFirst();
        this.f9951d = pollFirst;
        return pollFirst;
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: h */
    public AbstractC2307k mo7388b() {
        AbstractC2307k abstractC2307k;
        if (this.f9949b.isEmpty()) {
            return null;
        }
        while (!this.f9950c.isEmpty() && ((C2321b) C2458p0.m11962i(this.f9950c.peek())).f7725e <= this.f9952e) {
            C2321b c2321b = (C2321b) C2458p0.m11962i(this.f9950c.poll());
            if (c2321b.mo7382k()) {
                abstractC2307k = (AbstractC2307k) C2458p0.m11962i(this.f9949b.pollFirst());
                abstractC2307k.mo7376e(4);
            } else {
                mo8604f(c2321b);
                if (mo8607k()) {
                    AbstractC2301f mo8603e = mo8603e();
                    abstractC2307k = (AbstractC2307k) C2458p0.m11962i(this.f9949b.pollFirst());
                    abstractC2307k.mo8599o(c2321b.f7725e, mo8603e, Long.MAX_VALUE);
                } else {
                    m11221m(c2321b);
                }
            }
            m11221m(c2321b);
            return abstractC2307k;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final AbstractC2307k mo8633i() {
        return this.f9949b.pollFirst();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final long mo8634j() {
        return this.f9952e;
    }

    /* renamed from: k */
    protected abstract boolean mo8607k();

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: l */
    public void mo7390d(C2306j c2306j) {
        C2427f.m11762a(c2306j == this.f9951d);
        C2321b c2321b = (C2321b) c2306j;
        if (c2321b.mo7381j()) {
            m11221m(c2321b);
        } else {
            long j = this.f9953f;
            this.f9953f = 1 + j;
            c2321b.f9954j = j;
            this.f9950c.add(c2321b);
        }
        this.f9951d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void mo8635n(AbstractC2307k abstractC2307k) {
        abstractC2307k.mo7377f();
        this.f9949b.add(abstractC2307k);
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public void release() {
    }
}

package p063c.p118i.p119a.p120a.p154n2.p155n;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1769h;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2320g;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2325k;
import p063c.p118i.p119a.p120a.p154n2.C2324j;
import p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.n.e */
/* loaded from: classes.dex */
public abstract class AbstractC2337e implements AbstractC2320g {

    /* renamed from: a */
    private final ArrayDeque<C2339b> f9954a = new ArrayDeque<>();

    /* renamed from: b */
    private final ArrayDeque<AbstractC2325k> f9955b;

    /* renamed from: c */
    private final PriorityQueue<C2339b> f9956c;

    /* renamed from: d */
    private C2339b f9957d;

    /* renamed from: e */
    private long f9958e;

    /* renamed from: f */
    private long f9959f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.n2.n.e$b */
    /* loaded from: classes.dex */
    public static final class C2339b extends C2324j implements Comparable<C2339b> {

        /* renamed from: j */
        private long f9960j;

        private C2339b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: v */
        public int compareTo(C2339b c2339b) {
            if (m19843k() != c2339b.m19843k()) {
                return m19843k() ? 1 : -1;
            }
            long j = this.f7731e - c2339b.f7731e;
            if (j == 0) {
                j = this.f9960j - c2339b.f9960j;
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
    public static final class C2340c extends AbstractC2325k {

        /* renamed from: f */
        private AbstractC1769h.AbstractC1770a<C2340c> f9961f;

        public C2340c(AbstractC1769h.AbstractC1770a<C2340c> abstractC1770a) {
            this.f9961f = abstractC1770a;
        }

        @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1769h
        /* renamed from: n */
        public final void mo10823n() {
            this.f9961f.mo18102a(this);
        }
    }

    public AbstractC2337e() {
        for (int i = 0; i < 10; i++) {
            this.f9954a.add(new C2339b());
        }
        this.f9955b = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f9955b.add(new C2340c(new AbstractC1769h.AbstractC1770a() { // from class: c.i.a.a.n2.n.b
                @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1769h.AbstractC1770a
                /* renamed from: a */
                public final void mo18102a(AbstractC1769h abstractC1769h) {
                    AbstractC2337e.this.m18008n((AbstractC2337e.C2340c) abstractC1769h);
                }
            }));
        }
        this.f9956c = new PriorityQueue<>();
    }

    /* renamed from: m */
    private void m18009m(C2339b c2339b) {
        c2339b.mo18113f();
        this.f9954a.add(c2339b);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2320g
    /* renamed from: a */
    public void mo18021a(long j) {
        this.f9958e = j;
    }

    /* renamed from: e */
    protected abstract AbstractC2319f mo18017e();

    /* renamed from: f */
    protected abstract void mo18016f(C2324j c2324j);

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public void flush() {
        this.f9959f = 0L;
        this.f9958e = 0L;
        while (!this.f9956c.isEmpty()) {
            m18009m((C2339b) C2476p0.m17387i(this.f9956c.poll()));
        }
        C2339b c2339b = this.f9957d;
        if (c2339b != null) {
            m18009m(c2339b);
            this.f9957d = null;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: g */
    public C2324j mo18019c() {
        C2445f.m17559f(this.f9957d == null);
        if (this.f9954a.isEmpty()) {
            return null;
        }
        C2339b pollFirst = this.f9954a.pollFirst();
        this.f9957d = pollFirst;
        return pollFirst;
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: h */
    public AbstractC2325k mo18020b() {
        AbstractC2325k abstractC2325k;
        if (this.f9955b.isEmpty()) {
            return null;
        }
        while (!this.f9956c.isEmpty() && ((C2339b) C2476p0.m17387i(this.f9956c.peek())).f7731e <= this.f9958e) {
            C2339b c2339b = (C2339b) C2476p0.m17387i(this.f9956c.poll());
            if (c2339b.m19843k()) {
                abstractC2325k = (AbstractC2325k) C2476p0.m17387i(this.f9955b.pollFirst());
                abstractC2325k.m19848e(4);
            } else {
                mo18016f(c2339b);
                if (mo18011k()) {
                    AbstractC2319f mo18017e = mo18017e();
                    abstractC2325k = (AbstractC2325k) C2476p0.m17387i(this.f9955b.pollFirst());
                    abstractC2325k.m18112o(c2339b.f7731e, mo18017e, Long.MAX_VALUE);
                } else {
                    m18009m(c2339b);
                }
            }
            m18009m(c2339b);
            return abstractC2325k;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final AbstractC2325k m18013i() {
        return this.f9955b.pollFirst();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final long m18012j() {
        return this.f9958e;
    }

    /* renamed from: k */
    protected abstract boolean mo18011k();

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: l */
    public void mo18018d(C2324j c2324j) {
        C2445f.m17564a(c2324j == this.f9957d);
        C2339b c2339b = (C2339b) c2324j;
        if (c2339b.m19844j()) {
            m18009m(c2339b);
        } else {
            long j = this.f9959f;
            this.f9959f = 1 + j;
            c2339b.f9960j = j;
            this.f9956c.add(c2339b);
        }
        this.f9957d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m18008n(AbstractC2325k abstractC2325k) {
        abstractC2325k.mo18113f();
        this.f9955b.add(abstractC2325k);
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public void release() {
    }
}

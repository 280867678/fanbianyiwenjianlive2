package p063c.p120j.p121a.p122a.p153m2;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.util.HashMap;
import java.util.Map;
import p063c.p120j.p121a.p122a.AbstractC1773d0;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.x */
/* loaded from: classes.dex */
public final class C2322x extends AbstractC2274o<Void> {

    /* renamed from: j */
    private final C2327z f9783j;

    /* renamed from: k */
    private final int f9784k;

    /* renamed from: l */
    private final Map<AbstractC2240e0.C2241a, AbstractC2240e0.C2241a> f9785l;

    /* renamed from: m */
    private final Map<AbstractC2233b0, AbstractC2240e0.C2241a> f9786m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.m2.x$a */
    /* loaded from: classes.dex */
    public static final class C2323a extends AbstractC2293u {
        public C2323a(AbstractC2563y1 abstractC2563y1) {
            super(abstractC2563y1);
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: e */
        public int mo17836e(int i, int i2, boolean z) {
            int mo17836e = this.f9672b.mo17836e(i, i2, z);
            return mo17836e == -1 ? mo17839a(z) : mo17836e;
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2293u, p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: l */
        public int mo17831l(int i, int i2, boolean z) {
            int mo17831l = this.f9672b.mo17831l(i, i2, z);
            return mo17831l == -1 ? mo17838c(z) : mo17831l;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.m2.x$b */
    /* loaded from: classes.dex */
    public static final class C2324b extends AbstractC1773d0 {

        /* renamed from: e */
        private final AbstractC2563y1 f9787e;

        /* renamed from: f */
        private final int f9788f;

        /* renamed from: g */
        private final int f9789g;

        /* renamed from: h */
        private final int f9790h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2324b(AbstractC2563y1 abstractC2563y1, int i) {
            super(false, new AbstractC2280p0.C2282b(i));
            boolean z = false;
            this.f9787e = abstractC2563y1;
            int mo13134i = abstractC2563y1.mo13134i();
            this.f9788f = mo13134i;
            this.f9789g = abstractC2563y1.mo13131p();
            this.f9790h = i;
            if (mo13134i > 0) {
                C2469f.m18565g(i <= SubsamplingScaleImageView.TILE_SIZE_AUTO / mo13134i ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: A */
        protected int mo18783A(int i) {
            return i * this.f9789g;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: D */
        protected AbstractC2563y1 mo18782D(int i) {
            return this.f9787e;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: i */
        public int mo13134i() {
            return this.f9788f * this.f9790h;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
        /* renamed from: p */
        public int mo13131p() {
            return this.f9789g * this.f9790h;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: s */
        protected int mo18780s(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: t */
        protected int mo18779t(int i) {
            return i / this.f9788f;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: u */
        protected int mo18778u(int i) {
            return i / this.f9789g;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: x */
        protected Object mo18777x(int i) {
            return Integer.valueOf(i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1773d0
        /* renamed from: z */
        protected int mo18776z(int i) {
            return i * this.f9788f;
        }
    }

    public C2322x(AbstractC2240e0 abstractC2240e0) {
        this(abstractC2240e0, SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    public C2322x(AbstractC2240e0 abstractC2240e0, int i) {
        C2469f.m18571a(i > 0);
        this.f9783j = new C2327z(abstractC2240e0, false);
        this.f9784k = i;
        this.f9785l = new HashMap();
        this.f9786m = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o, p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    public void mo12661A(AbstractC4612l0 abstractC4612l0) {
        super.mo12661A(abstractC4612l0);
        m19293J(null, this.f9783j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o
    /* renamed from: K */
    public AbstractC2240e0.C2241a mo19187D(Void r2, AbstractC2240e0.C2241a c2241a) {
        return this.f9784k != Integer.MAX_VALUE ? this.f9785l.get(c2241a) : c2241a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2274o
    /* renamed from: L */
    public void mo19186I(Void r1, AbstractC2240e0 abstractC2240e0, AbstractC2563y1 abstractC2563y1) {
        m19393B(this.f9784k != Integer.MAX_VALUE ? new C2324b(abstractC2563y1, this.f9784k) : new C2323a(abstractC2563y1));
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: a */
    public AbstractC2233b0 mo12652a(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        if (this.f9784k == Integer.MAX_VALUE) {
            return this.f9783j.mo12652a(c2241a, abstractC4584f, j);
        }
        AbstractC2240e0.C2241a m19481c = c2241a.m19481c(AbstractC1773d0.m20901v(c2241a.f9447a));
        this.f9785l.put(m19481c, c2241a);
        C2325y mo12652a = this.f9783j.mo12652a(m19481c, abstractC4584f, j);
        this.f9786m.put(mo12652a, m19481c);
        return mo12652a;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: h */
    public C1627a1 mo12651h() {
        return this.f9783j.mo12651h();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k, p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: m */
    public boolean mo19199m() {
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: n */
    public void mo12649n(AbstractC2233b0 abstractC2233b0) {
        this.f9783j.mo12649n(abstractC2233b0);
        AbstractC2240e0.C2241a remove = this.f9786m.remove(abstractC2233b0);
        if (remove != null) {
            this.f9785l.remove(remove);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k, p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: o */
    public AbstractC2563y1 mo19198o() {
        return this.f9784k != Integer.MAX_VALUE ? new C2324b(this.f9783j.m19181O(), this.f9784k) : new C2323a(this.f9783j.m19181O());
    }
}

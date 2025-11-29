package p063c.p118i.p119a.p120a.p151m2;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.AbstractC1731d0;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2238p0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.x */
/* loaded from: classes.dex */
public final class C2280x extends AbstractC2232o<Void> {

    /* renamed from: j */
    private final C2285z f9749j;

    /* renamed from: k */
    private final int f9750k;

    /* renamed from: l */
    private final Map<AbstractC2198e0.C2199a, AbstractC2198e0.C2199a> f9751l;

    /* renamed from: m */
    private final Map<AbstractC2191b0, AbstractC2198e0.C2199a> f9752m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.x$a */
    /* loaded from: classes.dex */
    public static final class C2281a extends AbstractC2251u {
        public C2281a(AbstractC2521y1 abstractC2521y1) {
            super(abstractC2521y1);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: e */
        public int mo7337e(int i, int i2, boolean z) {
            int mo7337e = this.f9638b.mo7337e(i, i2, z);
            return mo7337e == -1 ? mo7334a(z) : mo7337e;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2251u, p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: l */
        public int mo7340l(int i, int i2, boolean z) {
            int mo7340l = this.f9638b.mo7340l(i, i2, z);
            return mo7340l == -1 ? mo7336c(z) : mo7340l;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.x$b */
    /* loaded from: classes.dex */
    public static final class C2282b extends AbstractC1731d0 {

        /* renamed from: e */
        private final AbstractC2521y1 f9753e;

        /* renamed from: f */
        private final int f9754f;

        /* renamed from: g */
        private final int f9755g;

        /* renamed from: h */
        private final int f9756h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2282b(AbstractC2521y1 abstractC2521y1, int i) {
            super(false, new AbstractC2238p0.C2240b(i));
            boolean z = false;
            this.f9753e = abstractC2521y1;
            int mo8451i = abstractC2521y1.mo8451i();
            this.f9754f = mo8451i;
            this.f9755g = abstractC2521y1.mo8452p();
            this.f9756h = i;
            if (mo8451i > 0) {
                C2427f.m11768g(i <= SubsamplingScaleImageView.TILE_SIZE_AUTO / mo8451i ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: A */
        protected int mo7332A(int i) {
            return i * this.f9755g;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: D */
        protected AbstractC2521y1 mo7333D(int i) {
            return this.f9753e;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: i */
        public int mo8451i() {
            return this.f9754f * this.f9756h;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
        /* renamed from: p */
        public int mo8452p() {
            return this.f9755g * this.f9756h;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: s */
        protected int mo7343s(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: t */
        protected int mo7344t(int i) {
            return i / this.f9754f;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: u */
        protected int mo7345u(int i) {
            return i / this.f9755g;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: x */
        protected Object mo7346x(int i) {
            return Integer.valueOf(i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1731d0
        /* renamed from: z */
        protected int mo7347z(int i) {
            return i * this.f9754f;
        }
    }

    public C2280x(AbstractC2198e0 abstractC2198e0) {
        this(abstractC2198e0, SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    public C2280x(AbstractC2198e0 abstractC2198e0, int i) {
        C2427f.m11762a(i > 0);
        this.f9749j = new C2285z(abstractC2198e0, false);
        this.f9750k = i;
        this.f9751l = new HashMap();
        this.f9752m = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o, p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    public void mo8377A(AbstractC4517l0 abstractC4517l0) {
        super.mo8377A(abstractC4517l0);
        mo8441J(null, this.f9749j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o
    /* renamed from: K */
    public AbstractC2198e0.C2199a mo8436D(Void r2, AbstractC2198e0.C2199a c2199a) {
        return this.f9750k != Integer.MAX_VALUE ? this.f9751l.get(c2199a) : c2199a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2232o
    /* renamed from: L */
    public void mo8440I(Void r1, AbstractC2198e0 abstractC2198e0, AbstractC2521y1 abstractC2521y1) {
        mo8378B(this.f9750k != Integer.MAX_VALUE ? new C2282b(abstractC2521y1, this.f9750k) : new C2281a(abstractC2521y1));
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: a */
    public AbstractC2191b0 mo8300a(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        if (this.f9750k == Integer.MAX_VALUE) {
            return this.f9749j.mo8300a(c2199a, abstractC4489f, j);
        }
        AbstractC2198e0.C2199a mo8313c = c2199a.mo8313c(AbstractC1731d0.m8381v(c2199a.f9413a));
        this.f9751l.put(mo8313c, c2199a);
        C2283y mo8300a = this.f9749j.mo8300a(mo8313c, abstractC4489f, j);
        this.f9752m.put(mo8300a, mo8313c);
        return mo8300a;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: h */
    public C1585a1 mo8305h() {
        return this.f9749j.mo8305h();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k, p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: m */
    public boolean mo8308m() {
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: n */
    public void mo8309n(AbstractC2191b0 abstractC2191b0) {
        this.f9749j.mo8309n(abstractC2191b0);
        AbstractC2198e0.C2199a remove = this.f9752m.remove(abstractC2191b0);
        if (remove != null) {
            this.f9751l.remove(remove);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k, p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: o */
    public AbstractC2521y1 mo8310o() {
        return this.f9750k != Integer.MAX_VALUE ? new C2282b(this.f9749j.mo8544O(), this.f9750k) : new C2281a(this.f9749j.mo8544O());
    }
}

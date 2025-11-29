package p063c.p118i.p119a.p120a.p151m2;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.AbstractC1749d0;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.x */
/* loaded from: classes.dex */
public final class C2298x extends AbstractC2250o<Void> {

    /* renamed from: j */
    private final C2303z f9755j;

    /* renamed from: k */
    private final int f9756k;

    /* renamed from: l */
    private final Map<AbstractC2216e0.C2217a, AbstractC2216e0.C2217a> f9757l;

    /* renamed from: m */
    private final Map<AbstractC2209b0, AbstractC2216e0.C2217a> f9758m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.x$a */
    /* loaded from: classes.dex */
    public static final class C2299a extends AbstractC2269u {
        public C2299a(AbstractC2539y1 abstractC2539y1) {
            super(abstractC2539y1);
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: e */
        public int mo16829e(int i, int i2, boolean z) {
            int mo16829e = this.f9644b.mo16829e(i, i2, z);
            return mo16829e == -1 ? mo16832a(z) : mo16829e;
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2269u, p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: l */
        public int mo16824l(int i, int i2, boolean z) {
            int mo16824l = this.f9644b.mo16824l(i, i2, z);
            return mo16824l == -1 ? mo16831c(z) : mo16824l;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.x$b */
    /* loaded from: classes.dex */
    public static final class C2300b extends AbstractC1749d0 {

        /* renamed from: e */
        private final AbstractC2539y1 f9759e;

        /* renamed from: f */
        private final int f9760f;

        /* renamed from: g */
        private final int f9761g;

        /* renamed from: h */
        private final int f9762h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2300b(AbstractC2539y1 abstractC2539y1, int i) {
            super(false, new AbstractC2256p0.C2258b(i));
            boolean z = false;
            this.f9759e = abstractC2539y1;
            int mo12224i = abstractC2539y1.mo12224i();
            this.f9760f = mo12224i;
            this.f9761g = abstractC2539y1.mo12221p();
            this.f9762h = i;
            if (mo12224i > 0) {
                C2445f.m17558g(i <= SubsamplingScaleImageView.TILE_SIZE_AUTO / mo12224i ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: A */
        protected int mo17776A(int i) {
            return i * this.f9761g;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: D */
        protected AbstractC2539y1 mo17775D(int i) {
            return this.f9759e;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: i */
        public int mo12224i() {
            return this.f9760f * this.f9762h;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
        /* renamed from: p */
        public int mo12221p() {
            return this.f9761g * this.f9762h;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: s */
        protected int mo17773s(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: t */
        protected int mo17772t(int i) {
            return i / this.f9760f;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: u */
        protected int mo17771u(int i) {
            return i / this.f9761g;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: x */
        protected Object mo17770x(int i) {
            return Integer.valueOf(i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1749d0
        /* renamed from: z */
        protected int mo17769z(int i) {
            return i * this.f9760f;
        }
    }

    public C2298x(AbstractC2216e0 abstractC2216e0) {
        this(abstractC2216e0, SubsamplingScaleImageView.TILE_SIZE_AUTO);
    }

    public C2298x(AbstractC2216e0 abstractC2216e0, int i) {
        C2445f.m17564a(i > 0);
        this.f9755j = new C2303z(abstractC2216e0, false);
        this.f9756k = i;
        this.f9757l = new HashMap();
        this.f9758m = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o, p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    public void mo11751A(AbstractC4539l0 abstractC4539l0) {
        super.mo11751A(abstractC4539l0);
        m18286J(null, this.f9755j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o
    /* renamed from: K */
    public AbstractC2216e0.C2217a mo18180D(Void r2, AbstractC2216e0.C2217a c2217a) {
        return this.f9756k != Integer.MAX_VALUE ? this.f9757l.get(c2217a) : c2217a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2250o
    /* renamed from: L */
    public void mo18179I(Void r1, AbstractC2216e0 abstractC2216e0, AbstractC2539y1 abstractC2539y1) {
        m18386B(this.f9756k != Integer.MAX_VALUE ? new C2300b(abstractC2539y1, this.f9756k) : new C2299a(abstractC2539y1));
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: a */
    public AbstractC2209b0 mo11742a(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        if (this.f9756k == Integer.MAX_VALUE) {
            return this.f9755j.mo11742a(c2217a, abstractC4511f, j);
        }
        AbstractC2216e0.C2217a m18474c = c2217a.m18474c(AbstractC1749d0.m19894v(c2217a.f9419a));
        this.f9757l.put(m18474c, c2217a);
        C2301y mo11742a = this.f9755j.mo11742a(m18474c, abstractC4511f, j);
        this.f9758m.put(mo11742a, m18474c);
        return mo11742a;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: h */
    public C1603a1 mo11741h() {
        return this.f9755j.mo11741h();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k, p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: m */
    public boolean mo18192m() {
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: n */
    public void mo11739n(AbstractC2209b0 abstractC2209b0) {
        this.f9755j.mo11739n(abstractC2209b0);
        AbstractC2216e0.C2217a remove = this.f9758m.remove(abstractC2209b0);
        if (remove != null) {
            this.f9757l.remove(remove);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k, p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: o */
    public AbstractC2539y1 mo18191o() {
        return this.f9756k != Integer.MAX_VALUE ? new C2300b(this.f9755j.m18174O(), this.f9756k) : new C2299a(this.f9755j.m18174O());
    }
}

package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4513j0;
import com.google.android.exoplayer2.upstream.C4558r;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.C1869g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.v0.l */
/* loaded from: classes.dex */
public final class C2274l extends AbstractC2264e {

    /* renamed from: j */
    private final AbstractC2265f f9731j;

    /* renamed from: k */
    private AbstractC2265f.AbstractC2266a f9732k;

    /* renamed from: l */
    private long f9733l;

    /* renamed from: m */
    private volatile boolean f9734m;

    public C2274l(AbstractC4554o abstractC4554o, C4558r c4558r, C2503v0 c2503v0, int i, Object obj, AbstractC2265f abstractC2265f) {
        super(abstractC4554o, c4558r, 2, c2503v0, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.f9731j = abstractC2265f;
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: a */
    public void mo8367a() {
        if (this.f9733l == 0) {
            this.f9731j.mo8495c(this.f9732k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            C4558r mo15863e = this.f9685b.mo15863e(this.f9733l);
            C4513j0 c4513j0 = this.f9692i;
            C1869g c1869g = new C1869g(c4513j0, mo15863e.f17534g, c4513j0.mo7588a(mo15863e));
            while (!this.f9734m && this.f9731j.mo8493a(c1869g)) {
            }
            this.f9733l = c1869g.getPosition() - this.f9685b.f17534g;
        } finally {
            C2458p0.m11970m(this.f9692i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: c */
    public void mo8369c() {
        this.f9734m = true;
    }

    /* renamed from: g */
    public void mo8530g(AbstractC2265f.AbstractC2266a abstractC2266a) {
        this.f9732k = abstractC2266a;
    }
}

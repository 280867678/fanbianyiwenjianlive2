package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4535j0;
import com.google.android.exoplayer2.upstream.C4580r;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.C1887g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.v0.l */
/* loaded from: classes.dex */
public final class C2292l extends AbstractC2282e {

    /* renamed from: j */
    private final AbstractC2283f f9737j;

    /* renamed from: k */
    private AbstractC2283f.AbstractC2284a f9738k;

    /* renamed from: l */
    private long f9739l;

    /* renamed from: m */
    private volatile boolean f9740m;

    public C2292l(AbstractC4576o abstractC4576o, C4580r c4580r, C2521v0 c2521v0, int i, Object obj, AbstractC2283f abstractC2283f) {
        super(abstractC4576o, c4580r, 2, c2521v0, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.f9737j = abstractC2283f;
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: a */
    public void mo11199a() {
        if (this.f9739l == 0) {
            this.f9737j.mo18233c(this.f9738k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            C4580r m11020e = this.f9691b.m11020e(this.f9739l);
            C4535j0 c4535j0 = this.f9698i;
            C1887g c1887g = new C1887g(c4535j0, m11020e.f17547g, c4535j0.mo7225a(m11020e));
            while (!this.f9740m && this.f9737j.mo18235a(c1887g)) {
            }
            this.f9739l = c1887g.getPosition() - this.f9691b.f17547g;
        } finally {
            C2476p0.m17379m(this.f9698i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: c */
    public void mo11197c() {
        this.f9740m = true;
    }

    /* renamed from: g */
    public void m18197g(AbstractC2283f.AbstractC2284a abstractC2284a) {
        this.f9738k = abstractC2284a;
    }
}

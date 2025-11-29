package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4580r;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.C1887g;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.v0.o */
/* loaded from: classes.dex */
public final class C2296o extends AbstractC2277a {

    /* renamed from: o */
    private final int f9743o;

    /* renamed from: p */
    private final C2521v0 f9744p;

    /* renamed from: q */
    private long f9745q;

    /* renamed from: r */
    private boolean f9746r;

    public C2296o(AbstractC4576o abstractC4576o, C4580r c4580r, C2521v0 c2521v0, int i, Object obj, long j, long j2, long j3, int i2, C2521v0 c2521v02) {
        super(abstractC4576o, c4580r, c2521v0, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f9743o = i2;
        this.f9744p = c2521v02;
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: a */
    public void mo11199a() {
        C2279c m18245j = m18245j();
        m18245j.m18241b(0L);
        AbstractC1867b0 mo18231f = m18245j.mo18231f(0, this.f9743o);
        mo18231f.mo11880e(this.f9744p);
        try {
            long mo7225a = this.f9698i.mo7225a(this.f9691b.m11020e(this.f9745q));
            if (mo7225a != -1) {
                mo7225a += this.f9745q;
            }
            C1887g c1887g = new C1887g(this.f9698i, this.f9745q, mo7225a);
            for (int i = 0; i != -1; i = mo18231f.mo11882b(c1887g, SubsamplingScaleImageView.TILE_SIZE_AUTO, true)) {
                this.f9745q += i;
            }
            mo18231f.mo11875d(this.f9696g, 1, (int) this.f9745q, 0, null);
            C2476p0.m17379m(this.f9698i);
            this.f9746r = true;
        } catch (Throwable th) {
            C2476p0.m17379m(this.f9698i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: c */
    public void mo11197c() {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m
    /* renamed from: h */
    public boolean mo11974h() {
        return this.f9746r;
    }
}

package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4558r;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.C1869g;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.v0.o */
/* loaded from: classes.dex */
public final class C2278o extends AbstractC2259a {

    /* renamed from: o */
    private final int f9737o;

    /* renamed from: p */
    private final C2503v0 f9738p;

    /* renamed from: q */
    private long f9739q;

    /* renamed from: r */
    private boolean f9740r;

    public C2278o(AbstractC4554o abstractC4554o, C4558r c4558r, C2503v0 c2503v0, int i, Object obj, long j, long j2, long j3, int i2, C2503v0 c2503v02) {
        super(abstractC4554o, c4558r, c2503v0, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f9737o = i2;
        this.f9738p = c2503v02;
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: a */
    public void mo8367a() {
        C2261c mo8487j = mo8487j();
        mo8487j.mo8491b(0L);
        AbstractC1849b0 mo8492f = mo8487j.mo8492f(0, this.f9737o);
        mo8492f.mo7626e(this.f9738p);
        try {
            long mo7588a = this.f9692i.mo7588a(this.f9685b.mo15863e(this.f9739q));
            if (mo7588a != -1) {
                mo7588a += this.f9739q;
            }
            C1869g c1869g = new C1869g(this.f9692i, this.f9739q, mo7588a);
            for (int i = 0; i != -1; i = mo8492f.mo7623b(c1869g, SubsamplingScaleImageView.TILE_SIZE_AUTO, true)) {
                this.f9739q += i;
            }
            mo8492f.mo7625d(this.f9690g, 1, (int) this.f9739q, 0, null);
            C2458p0.m11970m(this.f9692i);
            this.f9740r = true;
        } catch (Throwable th) {
            C2458p0.m11970m(this.f9692i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: c */
    public void mo8369c() {
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m
    /* renamed from: h */
    public boolean mo8526h() {
        return this.f9740r;
    }
}

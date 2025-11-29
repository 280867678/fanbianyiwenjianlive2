package p063c.p120j.p121a.p122a.p153m2.p155v0;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4653r;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.C1911g;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.v0.o */
/* loaded from: classes.dex */
public final class C2320o extends AbstractC2301a {

    /* renamed from: o */
    private final int f9771o;

    /* renamed from: p */
    private final C2545v0 f9772p;

    /* renamed from: q */
    private long f9773q;

    /* renamed from: r */
    private boolean f9774r;

    public C2320o(AbstractC4649o abstractC4649o, C4653r c4653r, C2545v0 c2545v0, int i, Object obj, long j, long j2, long j3, int i2, C2545v0 c2545v02) {
        super(abstractC4649o, c4653r, c2545v0, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.f9771o = i2;
        this.f9772p = c2545v02;
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: a */
    public void mo12109a() {
        C2303c m19252j = m19252j();
        m19252j.m19248b(0L);
        AbstractC1891b0 mo19238f = m19252j.mo19238f(0, this.f9771o);
        mo19238f.mo12790e(this.f9772p);
        try {
            long mo7986a = this.f9726i.mo7986a(this.f9719b.m11930e(this.f9773q));
            if (mo7986a != -1) {
                mo7986a += this.f9773q;
            }
            C1911g c1911g = new C1911g(this.f9726i, this.f9773q, mo7986a);
            for (int i = 0; i != -1; i = mo19238f.mo12792b(c1911g, SubsamplingScaleImageView.TILE_SIZE_AUTO, true)) {
                this.f9773q += i;
            }
            mo19238f.mo12785d(this.f9724g, 1, (int) this.f9773q, 0, null);
            C2500p0.m18386m(this.f9726i);
            this.f9774r = true;
        } catch (Throwable th) {
            C2500p0.m18386m(this.f9726i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: c */
    public void mo12107c() {
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m
    /* renamed from: h */
    public boolean mo12884h() {
        return this.f9774r;
    }
}

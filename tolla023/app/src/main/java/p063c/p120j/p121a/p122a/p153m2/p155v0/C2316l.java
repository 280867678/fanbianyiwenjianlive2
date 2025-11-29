package p063c.p120j.p121a.p122a.p153m2.p155v0;

import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4608j0;
import com.google.android.exoplayer2.upstream.C4653r;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.C1911g;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.v0.l */
/* loaded from: classes.dex */
public final class C2316l extends AbstractC2306e {

    /* renamed from: j */
    private final AbstractC2307f f9765j;

    /* renamed from: k */
    private AbstractC2307f.AbstractC2308a f9766k;

    /* renamed from: l */
    private long f9767l;

    /* renamed from: m */
    private volatile boolean f9768m;

    public C2316l(AbstractC4649o abstractC4649o, C4653r c4653r, C2545v0 c2545v0, int i, Object obj, AbstractC2307f abstractC2307f) {
        super(abstractC4649o, c4653r, 2, c2545v0, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.f9765j = abstractC2307f;
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: a */
    public void mo12109a() {
        if (this.f9767l == 0) {
            this.f9765j.mo19240c(this.f9766k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            C4653r m11930e = this.f9719b.m11930e(this.f9767l);
            C4608j0 c4608j0 = this.f9726i;
            C1911g c1911g = new C1911g(c4608j0, m11930e.f17720g, c4608j0.mo7986a(m11930e));
            while (!this.f9768m && this.f9765j.mo19242a(c1911g)) {
            }
            this.f9767l = c1911g.getPosition() - this.f9719b.f17720g;
        } finally {
            C2500p0.m18386m(this.f9726i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: c */
    public void mo12107c() {
        this.f9768m = true;
    }

    /* renamed from: g */
    public void m19204g(AbstractC2307f.AbstractC2308a abstractC2308a) {
        this.f9766k = abstractC2308a;
    }
}

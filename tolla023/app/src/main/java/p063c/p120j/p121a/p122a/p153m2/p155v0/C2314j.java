package p063c.p120j.p121a.p122a.p153m2.p155v0;

import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4608j0;
import com.google.android.exoplayer2.upstream.C4653r;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.C1911g;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.v0.j */
/* loaded from: classes.dex */
public class C2314j extends AbstractC2301a {

    /* renamed from: o */
    private final int f9757o;

    /* renamed from: p */
    private final long f9758p;

    /* renamed from: q */
    private final AbstractC2307f f9759q;

    /* renamed from: r */
    private long f9760r;

    /* renamed from: s */
    private volatile boolean f9761s;

    /* renamed from: t */
    private boolean f9762t;

    public C2314j(AbstractC4649o abstractC4649o, C4653r c4653r, C2545v0 c2545v0, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, AbstractC2307f abstractC2307f) {
        super(abstractC4649o, c4653r, c2545v0, i, obj, j, j2, j3, j4, j5);
        this.f9757o = i2;
        this.f9758p = j6;
        this.f9759q = abstractC2307f;
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: a */
    public final void mo12109a() {
        if (this.f9760r == 0) {
            C2303c m19252j = m19252j();
            m19252j.m19248b(this.f9758p);
            AbstractC2307f abstractC2307f = this.f9759q;
            AbstractC2307f.AbstractC2308a m19207l = m19207l(m19252j);
            long j = this.f9692k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.f9758p;
            long j3 = this.f9693l;
            abstractC2307f.mo19240c(m19207l, j2, j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.f9758p);
        }
        try {
            C4653r m11930e = this.f9719b.m11930e(this.f9760r);
            C4608j0 c4608j0 = this.f9726i;
            C1911g c1911g = new C1911g(c4608j0, m11930e.f17720g, c4608j0.mo7986a(m11930e));
            while (!this.f9761s && this.f9759q.mo19242a(c1911g)) {
            }
            this.f9760r = c1911g.getPosition() - this.f9719b.f17720g;
            C2500p0.m18386m(this.f9726i);
            this.f9762t = !this.f9761s;
        } catch (Throwable th) {
            C2500p0.m18386m(this.f9726i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4590e
    /* renamed from: c */
    public final void mo12107c() {
        this.f9761s = true;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m
    /* renamed from: g */
    public long mo19203g() {
        return this.f9769j + this.f9757o;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m
    /* renamed from: h */
    public boolean mo12884h() {
        return this.f9762t;
    }

    /* renamed from: l */
    protected AbstractC2307f.AbstractC2308a m19207l(C2303c c2303c) {
        return c2303c;
    }
}

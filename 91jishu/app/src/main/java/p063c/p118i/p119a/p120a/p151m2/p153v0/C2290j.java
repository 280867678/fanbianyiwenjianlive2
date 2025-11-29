package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4535j0;
import com.google.android.exoplayer2.upstream.C4580r;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.C1887g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.v0.j */
/* loaded from: classes.dex */
public class C2290j extends AbstractC2277a {

    /* renamed from: o */
    private final int f9729o;

    /* renamed from: p */
    private final long f9730p;

    /* renamed from: q */
    private final AbstractC2283f f9731q;

    /* renamed from: r */
    private long f9732r;

    /* renamed from: s */
    private volatile boolean f9733s;

    /* renamed from: t */
    private boolean f9734t;

    public C2290j(AbstractC4576o abstractC4576o, C4580r c4580r, C2521v0 c2521v0, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, AbstractC2283f abstractC2283f) {
        super(abstractC4576o, c4580r, c2521v0, i, obj, j, j2, j3, j4, j5);
        this.f9729o = i2;
        this.f9730p = j6;
        this.f9731q = abstractC2283f;
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: a */
    public final void mo11199a() {
        if (this.f9732r == 0) {
            C2279c m18245j = m18245j();
            m18245j.m18241b(this.f9730p);
            AbstractC2283f abstractC2283f = this.f9731q;
            AbstractC2283f.AbstractC2284a m18200l = m18200l(m18245j);
            long j = this.f9664k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.f9730p;
            long j3 = this.f9665l;
            abstractC2283f.mo18233c(m18200l, j2, j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.f9730p);
        }
        try {
            C4580r m11020e = this.f9691b.m11020e(this.f9732r);
            C4535j0 c4535j0 = this.f9698i;
            C1887g c1887g = new C1887g(c4535j0, m11020e.f17547g, c4535j0.mo7225a(m11020e));
            while (!this.f9733s && this.f9731q.mo18235a(c1887g)) {
            }
            this.f9732r = c1887g.getPosition() - this.f9691b.f17547g;
            C2476p0.m17379m(this.f9698i);
            this.f9734t = !this.f9733s;
        } catch (Throwable th) {
            C2476p0.m17379m(this.f9698i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4517e
    /* renamed from: c */
    public final void mo11197c() {
        this.f9733s = true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m
    /* renamed from: g */
    public long mo18196g() {
        return this.f9741j + this.f9729o;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m
    /* renamed from: h */
    public boolean mo11974h() {
        return this.f9734t;
    }

    /* renamed from: l */
    protected AbstractC2283f.AbstractC2284a m18200l(C2279c c2279c) {
        return c2279c;
    }
}

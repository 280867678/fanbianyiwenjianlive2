package p063c.p118i.p119a.p120a.p151m2.p153v0;

import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4513j0;
import com.google.android.exoplayer2.upstream.C4558r;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.C1869g;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.v0.j */
/* loaded from: classes.dex */
public class C2272j extends AbstractC2259a {

    /* renamed from: o */
    private final int f9723o;

    /* renamed from: p */
    private final long f9724p;

    /* renamed from: q */
    private final AbstractC2265f f9725q;

    /* renamed from: r */
    private long f9726r;

    /* renamed from: s */
    private volatile boolean f9727s;

    /* renamed from: t */
    private boolean f9728t;

    public C2272j(AbstractC4554o abstractC4554o, C4558r c4558r, C2503v0 c2503v0, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, AbstractC2265f abstractC2265f) {
        super(abstractC4554o, c4558r, c2503v0, i, obj, j, j2, j3, j4, j5);
        this.f9723o = i2;
        this.f9724p = j6;
        this.f9725q = abstractC2265f;
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: a */
    public final void mo8367a() {
        if (this.f9726r == 0) {
            C2261c mo8487j = mo8487j();
            mo8487j.mo8491b(this.f9724p);
            AbstractC2265f abstractC2265f = this.f9725q;
            AbstractC2265f.AbstractC2266a mo8527l = mo8527l(mo8487j);
            long j = this.f9658k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.f9724p;
            long j3 = this.f9659l;
            abstractC2265f.mo8495c(mo8527l, j2, j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.f9724p);
        }
        try {
            C4558r mo15863e = this.f9685b.mo15863e(this.f9726r);
            C4513j0 c4513j0 = this.f9692i;
            C1869g c1869g = new C1869g(c4513j0, mo15863e.f17534g, c4513j0.mo7588a(mo15863e));
            while (!this.f9727s && this.f9725q.mo8493a(c1869g)) {
            }
            this.f9726r = c1869g.getPosition() - this.f9685b.f17534g;
            C2458p0.m11970m(this.f9692i);
            this.f9728t = !this.f9727s;
        } catch (Throwable th) {
            C2458p0.m11970m(this.f9692i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4495e
    /* renamed from: c */
    public final void mo8369c() {
        this.f9727s = true;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m
    /* renamed from: g */
    public long mo8525g() {
        return this.f9735j + this.f9723o;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m
    /* renamed from: h */
    public boolean mo8526h() {
        return this.f9728t;
    }

    /* renamed from: l */
    protected AbstractC2265f.AbstractC2266a mo8527l(C2261c c2261c) {
        return c2261c;
    }
}

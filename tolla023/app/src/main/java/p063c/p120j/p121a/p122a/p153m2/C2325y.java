package p063c.p120j.p121a.p122a.p153m2;

import com.google.android.exoplayer2.upstream.AbstractC4584f;
import java.io.IOException;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.y */
/* loaded from: classes.dex */
public final class C2325y implements AbstractC2233b0, AbstractC2233b0.AbstractC2234a {

    /* renamed from: a */
    public final AbstractC2240e0.C2241a f9791a;

    /* renamed from: b */
    private final long f9792b;

    /* renamed from: c */
    private final AbstractC4584f f9793c;

    /* renamed from: d */
    private AbstractC2240e0 f9794d;

    /* renamed from: e */
    private AbstractC2233b0 f9795e;

    /* renamed from: f */
    private AbstractC2233b0.AbstractC2234a f9796f;

    /* renamed from: g */
    private AbstractC2326a f9797g;

    /* renamed from: h */
    private boolean f9798h;

    /* renamed from: i */
    private long f9799i = -9223372036854775807L;

    /* renamed from: c.j.a.a.m2.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC2326a {
        /* renamed from: a */
        void m19189a(AbstractC2240e0.C2241a c2241a);

        /* renamed from: b */
        void m19188b(AbstractC2240e0.C2241a c2241a, IOException iOException);
    }

    public C2325y(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        this.f9791a = c2241a;
        this.f9793c = abstractC4584f;
        this.f9792b = j;
    }

    /* renamed from: o */
    private long m19194o(long j) {
        long j2 = this.f9799i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    /* renamed from: a */
    public void m19197a(AbstractC2240e0.C2241a c2241a) {
        long m19194o = m19194o(this.f9792b);
        AbstractC2233b0 mo12652a = ((AbstractC2240e0) C2469f.m18567e(this.f9794d)).mo12652a(c2241a, this.f9793c, m19194o);
        this.f9795e = mo12652a;
        if (this.f9796f != null) {
            mo12652a.mo12621q(this, m19194o);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public long mo12634b() {
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12634b();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        AbstractC2233b0 abstractC2233b0 = this.f9795e;
        return abstractC2233b0 != null && abstractC2233b0.mo12633c(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        AbstractC2233b0 abstractC2233b0 = this.f9795e;
        return abstractC2233b0 != null && abstractC2233b0.mo12632d();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: e */
    public long mo12631e(long j, C2548v1 c2548v1) {
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12631e(j, c2548v1);
    }

    /* renamed from: f */
    public long m19196f() {
        return this.f9799i;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public long mo12629g() {
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12629g();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0, p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public void mo12628h(long j) {
        ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12628h(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0.AbstractC2234a
    /* renamed from: k */
    public void mo18110k(AbstractC2233b0 abstractC2233b0) {
        ((AbstractC2233b0.AbstractC2234a) C2500p0.m18394i(this.f9796f)).mo18110k(this);
        AbstractC2326a abstractC2326a = this.f9797g;
        if (abstractC2326a != null) {
            abstractC2326a.m19189a(this.f9791a);
        }
    }

    /* renamed from: l */
    public long m19195l() {
        return this.f9792b;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: m */
    public void mo12625m() {
        try {
            AbstractC2233b0 abstractC2233b0 = this.f9795e;
            if (abstractC2233b0 != null) {
                abstractC2233b0.mo12625m();
            } else {
                AbstractC2240e0 abstractC2240e0 = this.f9794d;
                if (abstractC2240e0 != null) {
                    abstractC2240e0.mo12650j();
                }
            }
        } catch (IOException e) {
            AbstractC2326a abstractC2326a = this.f9797g;
            if (abstractC2326a == null) {
                throw e;
            }
            if (this.f9798h) {
                return;
            }
            this.f9798h = true;
            abstractC2326a.m19188b(this.f9791a, e);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: n */
    public long mo12624n(long j) {
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12624n(j);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: p */
    public long mo12622p() {
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12622p();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: q */
    public void mo12621q(AbstractC2233b0.AbstractC2234a abstractC2234a, long j) {
        this.f9796f = abstractC2234a;
        AbstractC2233b0 abstractC2233b0 = this.f9795e;
        if (abstractC2233b0 != null) {
            abstractC2233b0.mo12621q(this, m19194o(this.f9792b));
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: r */
    public long mo12620r(AbstractC2441h[] abstractC2441hArr, boolean[] zArr, AbstractC2273n0[] abstractC2273n0Arr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f9799i;
        if (j3 == -9223372036854775807L || j != this.f9792b) {
            j2 = j;
        } else {
            this.f9799i = -9223372036854775807L;
            j2 = j3;
        }
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12620r(abstractC2441hArr, zArr, abstractC2273n0Arr, zArr2, j2);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: s */
    public C2289s0 mo12619s() {
        return ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12619s();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0.AbstractC2278a
    /* renamed from: t */
    public void mo12627i(AbstractC2233b0 abstractC2233b0) {
        ((AbstractC2233b0.AbstractC2234a) C2500p0.m18394i(this.f9796f)).mo12627i(this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: u */
    public void mo12617u(long j, boolean z) {
        ((AbstractC2233b0) C2500p0.m18394i(this.f9795e)).mo12617u(j, z);
    }

    /* renamed from: v */
    public void m19192v(long j) {
        this.f9799i = j;
    }

    /* renamed from: w */
    public void m19191w() {
        if (this.f9795e != null) {
            ((AbstractC2240e0) C2469f.m18567e(this.f9794d)).mo12649n(this.f9795e);
        }
    }

    /* renamed from: x */
    public void m19190x(AbstractC2240e0 abstractC2240e0) {
        C2469f.m18566f(this.f9794d == null);
        this.f9794d = abstractC2240e0;
    }
}

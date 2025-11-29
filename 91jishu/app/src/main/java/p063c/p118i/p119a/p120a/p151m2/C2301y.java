package p063c.p118i.p119a.p120a.p151m2;

import com.google.android.exoplayer2.upstream.AbstractC4511f;
import java.io.IOException;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.y */
/* loaded from: classes.dex */
public final class C2301y implements AbstractC2209b0, AbstractC2209b0.AbstractC2210a {

    /* renamed from: a */
    public final AbstractC2216e0.C2217a f9763a;

    /* renamed from: b */
    private final long f9764b;

    /* renamed from: c */
    private final AbstractC4511f f9765c;

    /* renamed from: d */
    private AbstractC2216e0 f9766d;

    /* renamed from: e */
    private AbstractC2209b0 f9767e;

    /* renamed from: f */
    private AbstractC2209b0.AbstractC2210a f9768f;

    /* renamed from: g */
    private AbstractC2302a f9769g;

    /* renamed from: h */
    private boolean f9770h;

    /* renamed from: i */
    private long f9771i = -9223372036854775807L;

    /* renamed from: c.i.a.a.m2.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC2302a {
        /* renamed from: a */
        void m18182a(AbstractC2216e0.C2217a c2217a);

        /* renamed from: b */
        void m18181b(AbstractC2216e0.C2217a c2217a, IOException iOException);
    }

    public C2301y(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        this.f9763a = c2217a;
        this.f9765c = abstractC4511f;
        this.f9764b = j;
    }

    /* renamed from: o */
    private long m18187o(long j) {
        long j2 = this.f9771i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    /* renamed from: a */
    public void m18190a(AbstractC2216e0.C2217a c2217a) {
        long m18187o = m18187o(this.f9764b);
        AbstractC2209b0 mo11742a = ((AbstractC2216e0) C2445f.m17560e(this.f9766d)).mo11742a(c2217a, this.f9765c, m18187o);
        this.f9767e = mo11742a;
        if (this.f9768f != null) {
            mo11742a.mo11711q(this, m18187o);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public long mo11724b() {
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11724b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        AbstractC2209b0 abstractC2209b0 = this.f9767e;
        return abstractC2209b0 != null && abstractC2209b0.mo11723c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        AbstractC2209b0 abstractC2209b0 = this.f9767e;
        return abstractC2209b0 != null && abstractC2209b0.mo11722d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: e */
    public long mo11721e(long j, C2524v1 c2524v1) {
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11721e(j, c2524v1);
    }

    /* renamed from: f */
    public long m18189f() {
        return this.f9771i;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public long mo11719g() {
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11719g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public void mo11718h(long j) {
        ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11718h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0.AbstractC2210a
    /* renamed from: k */
    public void mo17103k(AbstractC2209b0 abstractC2209b0) {
        ((AbstractC2209b0.AbstractC2210a) C2476p0.m17387i(this.f9768f)).mo17103k(this);
        AbstractC2302a abstractC2302a = this.f9769g;
        if (abstractC2302a != null) {
            abstractC2302a.m18182a(this.f9763a);
        }
    }

    /* renamed from: l */
    public long m18188l() {
        return this.f9764b;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: m */
    public void mo11715m() {
        try {
            AbstractC2209b0 abstractC2209b0 = this.f9767e;
            if (abstractC2209b0 != null) {
                abstractC2209b0.mo11715m();
            } else {
                AbstractC2216e0 abstractC2216e0 = this.f9766d;
                if (abstractC2216e0 != null) {
                    abstractC2216e0.mo11740j();
                }
            }
        } catch (IOException e) {
            AbstractC2302a abstractC2302a = this.f9769g;
            if (abstractC2302a == null) {
                throw e;
            }
            if (this.f9770h) {
                return;
            }
            this.f9770h = true;
            abstractC2302a.m18181b(this.f9763a, e);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: n */
    public long mo11714n(long j) {
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11714n(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: p */
    public long mo11712p() {
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11712p();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: q */
    public void mo11711q(AbstractC2209b0.AbstractC2210a abstractC2210a, long j) {
        this.f9768f = abstractC2210a;
        AbstractC2209b0 abstractC2209b0 = this.f9767e;
        if (abstractC2209b0 != null) {
            abstractC2209b0.mo11711q(this, m18187o(this.f9764b));
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: r */
    public long mo11710r(AbstractC2417h[] abstractC2417hArr, boolean[] zArr, AbstractC2249n0[] abstractC2249n0Arr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f9771i;
        if (j3 == -9223372036854775807L || j != this.f9764b) {
            j2 = j;
        } else {
            this.f9771i = -9223372036854775807L;
            j2 = j3;
        }
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11710r(abstractC2417hArr, zArr, abstractC2249n0Arr, zArr2, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: s */
    public C2265s0 mo11709s() {
        return ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11709s();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0.AbstractC2254a
    /* renamed from: t */
    public void mo11717i(AbstractC2209b0 abstractC2209b0) {
        ((AbstractC2209b0.AbstractC2210a) C2476p0.m17387i(this.f9768f)).mo11717i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0
    /* renamed from: u */
    public void mo11707u(long j, boolean z) {
        ((AbstractC2209b0) C2476p0.m17387i(this.f9767e)).mo11707u(j, z);
    }

    /* renamed from: v */
    public void m18185v(long j) {
        this.f9771i = j;
    }

    /* renamed from: w */
    public void m18184w() {
        if (this.f9767e != null) {
            ((AbstractC2216e0) C2445f.m17560e(this.f9766d)).mo11739n(this.f9767e);
        }
    }

    /* renamed from: x */
    public void m18183x(AbstractC2216e0 abstractC2216e0) {
        C2445f.m17559f(this.f9766d == null);
        this.f9766d = abstractC2216e0;
    }
}

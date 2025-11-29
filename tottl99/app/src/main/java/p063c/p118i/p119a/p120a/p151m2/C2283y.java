package p063c.p118i.p119a.p120a.p151m2;

import com.google.android.exoplayer2.upstream.AbstractC4489f;
import java.io.IOException;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.y */
/* loaded from: classes.dex */
public final class C2283y implements AbstractC2191b0, AbstractC2191b0.AbstractC2192a {

    /* renamed from: a */
    public final AbstractC2198e0.C2199a f9757a;

    /* renamed from: b */
    private final long f9758b;

    /* renamed from: c */
    private final AbstractC4489f f9759c;

    /* renamed from: d */
    private AbstractC2198e0 f9760d;

    /* renamed from: e */
    private AbstractC2191b0 f9761e;

    /* renamed from: f */
    private AbstractC2191b0.AbstractC2192a f9762f;

    /* renamed from: g */
    private AbstractC2284a f9763g;

    /* renamed from: h */
    private boolean f9764h;

    /* renamed from: i */
    private long f9765i = -9223372036854775807L;

    /* renamed from: c.i.a.a.m2.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC2284a {
        /* renamed from: a */
        void mo8540a(AbstractC2198e0.C2199a c2199a);

        /* renamed from: b */
        void mo8541b(AbstractC2198e0.C2199a c2199a, IOException iOException);
    }

    public C2283y(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        this.f9757a = c2199a;
        this.f9759c = abstractC4489f;
        this.f9758b = j;
    }

    /* renamed from: o */
    private long m10979o(long j) {
        long j2 = this.f9765i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    /* renamed from: a */
    public void mo8533a(AbstractC2198e0.C2199a c2199a) {
        long m10979o = m10979o(this.f9758b);
        AbstractC2191b0 mo8300a = ((AbstractC2198e0) C2427f.m11766e(this.f9760d)).mo8300a(c2199a, this.f9759c, m10979o);
        this.f9761e = mo8300a;
        if (this.f9762f != null) {
            mo8300a.mo8288q(this, m10979o);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public long mo8279b() {
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8279b();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        AbstractC2191b0 abstractC2191b0 = this.f9761e;
        return abstractC2191b0 != null && abstractC2191b0.mo8280c(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        AbstractC2191b0 abstractC2191b0 = this.f9761e;
        return abstractC2191b0 != null && abstractC2191b0.mo8281d();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: e */
    public long mo8282e(long j, C2506v1 c2506v1) {
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8282e(j, c2506v1);
    }

    /* renamed from: f */
    public long mo8534f() {
        return this.f9765i;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public long mo8283g() {
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8283g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0, p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public void mo8284h(long j) {
        ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8284h(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0.AbstractC2192a
    /* renamed from: k */
    public void mo8292k(AbstractC2191b0 abstractC2191b0) {
        ((AbstractC2191b0.AbstractC2192a) C2458p0.m11962i(this.f9762f)).mo8292k(this);
        AbstractC2284a abstractC2284a = this.f9763g;
        if (abstractC2284a != null) {
            abstractC2284a.mo8540a(this.f9757a);
        }
    }

    /* renamed from: l */
    public long mo8535l() {
        return this.f9758b;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: m */
    public void mo8285m() {
        try {
            AbstractC2191b0 abstractC2191b0 = this.f9761e;
            if (abstractC2191b0 != null) {
                abstractC2191b0.mo8285m();
            } else {
                AbstractC2198e0 abstractC2198e0 = this.f9760d;
                if (abstractC2198e0 != null) {
                    abstractC2198e0.mo8307j();
                }
            }
        } catch (IOException e) {
            AbstractC2284a abstractC2284a = this.f9763g;
            if (abstractC2284a == null) {
                throw e;
            }
            if (this.f9764h) {
                return;
            }
            this.f9764h = true;
            abstractC2284a.mo8541b(this.f9757a, e);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: n */
    public long mo8286n(long j) {
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8286n(j);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: p */
    public long mo8287p() {
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8287p();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: q */
    public void mo8288q(AbstractC2191b0.AbstractC2192a abstractC2192a, long j) {
        this.f9762f = abstractC2192a;
        AbstractC2191b0 abstractC2191b0 = this.f9761e;
        if (abstractC2191b0 != null) {
            abstractC2191b0.mo8288q(this, m10979o(this.f9758b));
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: r */
    public long mo8289r(AbstractC2399h[] abstractC2399hArr, boolean[] zArr, AbstractC2231n0[] abstractC2231n0Arr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.f9765i;
        if (j3 == -9223372036854775807L || j != this.f9758b) {
            j2 = j;
        } else {
            this.f9765i = -9223372036854775807L;
            j2 = j3;
        }
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8289r(abstractC2399hArr, zArr, abstractC2231n0Arr, zArr2, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: s */
    public C2247s0 mo8290s() {
        return ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8290s();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0.AbstractC2236a
    /* renamed from: t */
    public void mo8433i(AbstractC2191b0 abstractC2191b0) {
        ((AbstractC2191b0.AbstractC2192a) C2458p0.m11962i(this.f9762f)).mo8433i(this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0
    /* renamed from: u */
    public void mo8291u(long j, boolean z) {
        ((AbstractC2191b0) C2458p0.m11962i(this.f9761e)).mo8291u(j, z);
    }

    /* renamed from: v */
    public void mo8537v(long j) {
        this.f9765i = j;
    }

    /* renamed from: w */
    public void mo8538w() {
        if (this.f9761e != null) {
            ((AbstractC2198e0) C2427f.m11766e(this.f9760d)).mo8309n(this.f9761e);
        }
    }

    /* renamed from: x */
    public void mo8539x(AbstractC2198e0 abstractC2198e0) {
        C2427f.m11767f(this.f9760d == null);
        this.f9760d = abstractC2198e0;
    }
}

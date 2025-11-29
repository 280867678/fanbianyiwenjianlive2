package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.g0 */
/* loaded from: classes.dex */
final class C1981g0 {

    /* renamed from: a */
    private final int f8644a;

    /* renamed from: d */
    private boolean f8647d;

    /* renamed from: e */
    private boolean f8648e;

    /* renamed from: f */
    private boolean f8649f;

    /* renamed from: b */
    private final C2449m0 f8645b = new C2449m0(0);

    /* renamed from: g */
    private long f8650g = -9223372036854775807L;

    /* renamed from: h */
    private long f8651h = -9223372036854775807L;

    /* renamed from: i */
    private long f8652i = -9223372036854775807L;

    /* renamed from: c */
    private final C2419b0 f8646c = new C2419b0();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1981g0(int i) {
        this.f8644a = i;
    }

    /* renamed from: a */
    private int m9537a(AbstractC1910k abstractC1910k) {
        this.f8646c.mo8862M(C2458p0.f10471f);
        this.f8647d = true;
        abstractC1910k.mo7650k();
        return 0;
    }

    /* renamed from: f */
    private int m9538f(AbstractC1910k abstractC1910k, C2041x c2041x, int i) {
        int min = (int) Math.min(this.f8644a, abstractC1910k.mo7642b());
        long j = 0;
        if (abstractC1910k.getPosition() != j) {
            c2041x.f9021a = j;
            return 1;
        }
        this.f8646c.mo8861L(min);
        abstractC1910k.mo7650k();
        abstractC1910k.mo7653o(this.f8646c.mo8870d(), 0, min);
        this.f8650g = m9539g(this.f8646c, i);
        this.f8648e = true;
        return 0;
    }

    /* renamed from: g */
    private long m9539g(C2419b0 c2419b0, int i) {
        int mo8872f = c2419b0.mo8872f();
        for (int mo8871e = c2419b0.mo8871e(); mo8871e < mo8872f; mo8871e++) {
            if (c2419b0.mo8870d()[mo8871e] == 71) {
                long m9609b = C1993j0.m9609b(c2419b0, mo8871e, i);
                if (m9609b != -9223372036854775807L) {
                    return m9609b;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: h */
    private int m9540h(AbstractC1910k abstractC1910k, C2041x c2041x, int i) {
        long mo7642b = abstractC1910k.mo7642b();
        int min = (int) Math.min(this.f8644a, mo7642b);
        long j = mo7642b - min;
        if (abstractC1910k.getPosition() != j) {
            c2041x.f9021a = j;
            return 1;
        }
        this.f8646c.mo8861L(min);
        abstractC1910k.mo7650k();
        abstractC1910k.mo7653o(this.f8646c.mo8870d(), 0, min);
        this.f8651h = m9541i(this.f8646c, i);
        this.f8649f = true;
        return 0;
    }

    /* renamed from: i */
    private long m9541i(C2419b0 c2419b0, int i) {
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        while (true) {
            mo8872f--;
            if (mo8872f >= mo8871e) {
                if (c2419b0.mo8870d()[mo8872f] == 71) {
                    long m9609b = C1993j0.m9609b(c2419b0, mo8872f, i);
                    if (m9609b != -9223372036854775807L) {
                        return m9609b;
                    }
                }
            } else {
                return -9223372036854775807L;
            }
        }
    }

    /* renamed from: b */
    public long mo7783b() {
        return this.f8652i;
    }

    /* renamed from: c */
    public C2449m0 mo7784c() {
        return this.f8645b;
    }

    /* renamed from: d */
    public boolean mo7785d() {
        return this.f8647d;
    }

    /* renamed from: e */
    public int mo7786e(AbstractC1910k abstractC1910k, C2041x c2041x, int i) {
        if (i <= 0) {
            return m9537a(abstractC1910k);
        }
        if (!this.f8649f) {
            return m9540h(abstractC1910k, c2041x, i);
        }
        if (this.f8651h == -9223372036854775807L) {
            return m9537a(abstractC1910k);
        }
        if (!this.f8648e) {
            return m9538f(abstractC1910k, c2041x, i);
        }
        long j = this.f8650g;
        if (j == -9223372036854775807L) {
            return m9537a(abstractC1910k);
        }
        this.f8652i = this.f8645b.mo8956b(this.f8651h) - this.f8645b.mo8956b(j);
        return m9537a(abstractC1910k);
    }
}

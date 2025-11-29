package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1690d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.n0.v */
/* loaded from: classes.dex */
public final class C2031v implements AbstractC2017o {

    /* renamed from: a */
    private final C2437b0 f8922a;

    /* renamed from: b */
    private final C1690d0.C1691a f8923b;

    /* renamed from: c */
    private final String f8924c;

    /* renamed from: d */
    private AbstractC1867b0 f8925d;

    /* renamed from: e */
    private String f8926e;

    /* renamed from: f */
    private int f8927f;

    /* renamed from: g */
    private int f8928g;

    /* renamed from: h */
    private boolean f8929h;

    /* renamed from: i */
    private boolean f8930i;

    /* renamed from: j */
    private long f8931j;

    /* renamed from: k */
    private int f8932k;

    /* renamed from: l */
    private long f8933l;

    public C2031v() {
        this(null);
    }

    public C2031v(String str) {
        this.f8927f = 0;
        C2437b0 c2437b0 = new C2437b0(4);
        this.f8922a = c2437b0;
        c2437b0.m17604d()[0] = -1;
        this.f8923b = new C1690d0.C1691a();
        this.f8924c = str;
    }

    /* renamed from: a */
    private void m18978a(C2437b0 c2437b0) {
        byte[] m17604d = c2437b0.m17604d();
        int m17602f = c2437b0.m17602f();
        for (int m17603e = c2437b0.m17603e(); m17603e < m17602f; m17603e++) {
            boolean z = (m17604d[m17603e] & 255) == 255;
            boolean z2 = this.f8930i && (m17604d[m17603e] & 224) == 224;
            this.f8930i = z;
            if (z2) {
                c2437b0.m17609P(m17603e + 1);
                this.f8930i = false;
                this.f8922a.m17604d()[1] = m17604d[m17603e];
                this.f8928g = 2;
                this.f8927f = 1;
                return;
            }
        }
        c2437b0.m17609P(m17602f);
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m18972g(C2437b0 c2437b0) {
        int min = Math.min(c2437b0.m17607a(), this.f8932k - this.f8928g);
        this.f8925d.mo11881c(c2437b0, min);
        int i = this.f8928g + min;
        this.f8928g = i;
        int i2 = this.f8932k;
        if (i < i2) {
            return;
        }
        this.f8925d.mo11875d(this.f8933l, 1, i2, 0, null);
        this.f8933l += this.f8931j;
        this.f8928g = 0;
        this.f8927f = 0;
    }

    @RequiresNonNull({"output"})
    /* renamed from: h */
    private void m18971h(C2437b0 c2437b0) {
        int min = Math.min(c2437b0.m17607a(), 4 - this.f8928g);
        c2437b0.m17598j(this.f8922a.m17604d(), this.f8928g, min);
        int i = this.f8928g + min;
        this.f8928g = i;
        if (i < 4) {
            return;
        }
        this.f8922a.m17609P(0);
        if (!this.f8923b.m20158a(this.f8922a.m17594n())) {
            this.f8928g = 0;
            this.f8927f = 1;
            return;
        }
        C1690d0.C1691a c1691a = this.f8923b;
        this.f8932k = c1691a.f7410c;
        if (!this.f8929h) {
            this.f8931j = (c1691a.f7414g * 1000000) / c1691a.f7411d;
            this.f8925d.mo11880e(new C2521v0.C2523b().m17024S(this.f8926e).m17007e0(this.f8923b.f7409b).m17020W(4096).m17035H(this.f8923b.f7412e).m17005f0(this.f8923b.f7411d).m17021V(this.f8924c).m17038E());
            this.f8929h = true;
        }
        this.f8922a.m17609P(0);
        this.f8925d.mo11881c(this.f8922a, 4);
        this.f8927f = 2;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8925d);
        while (c2437b0.m17607a() > 0) {
            int i = this.f8927f;
            if (i == 0) {
                m18978a(c2437b0);
            } else if (i == 1) {
                m18971h(c2437b0);
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                m18972g(c2437b0);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8927f = 0;
        this.f8928g = 0;
        this.f8930i = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8926e = c2009d.m19072b();
        this.f8925d = abstractC1962l.mo11906f(c2009d.m19071c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8933l = j;
    }
}

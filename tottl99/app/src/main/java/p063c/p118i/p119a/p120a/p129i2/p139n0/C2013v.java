package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1672d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.n0.v */
/* loaded from: classes.dex */
public final class C2013v implements AbstractC1999o {

    /* renamed from: a */
    private final C2419b0 f8916a;

    /* renamed from: b */
    private final C1672d0.C1673a f8917b;

    /* renamed from: c */
    private final String f8918c;

    /* renamed from: d */
    private AbstractC1849b0 f8919d;

    /* renamed from: e */
    private String f8920e;

    /* renamed from: f */
    private int f8921f;

    /* renamed from: g */
    private int f8922g;

    /* renamed from: h */
    private boolean f8923h;

    /* renamed from: i */
    private boolean f8924i;

    /* renamed from: j */
    private long f8925j;

    /* renamed from: k */
    private int f8926k;

    /* renamed from: l */
    private long f8927l;

    public C2013v() {
        this(null);
    }

    public C2013v(String str) {
        this.f8921f = 0;
        C2419b0 c2419b0 = new C2419b0(4);
        this.f8916a = c2419b0;
        c2419b0.mo8870d()[0] = -1;
        this.f8917b = new C1672d0.C1673a();
        this.f8918c = str;
    }

    /* renamed from: a */
    private void m9743a(C2419b0 c2419b0) {
        byte[] mo8870d = c2419b0.mo8870d();
        int mo8872f = c2419b0.mo8872f();
        for (int mo8871e = c2419b0.mo8871e(); mo8871e < mo8872f; mo8871e++) {
            boolean z = (mo8870d[mo8871e] & 255) == 255;
            boolean z2 = this.f8924i && (mo8870d[mo8871e] & 224) == 224;
            this.f8924i = z;
            if (z2) {
                c2419b0.mo8865P(mo8871e + 1);
                this.f8924i = false;
                this.f8916a.mo8870d()[1] = mo8870d[mo8871e];
                this.f8922g = 2;
                this.f8921f = 1;
                return;
            }
        }
        c2419b0.mo8865P(mo8872f);
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m9744g(C2419b0 c2419b0) {
        int min = Math.min(c2419b0.mo8867a(), this.f8926k - this.f8922g);
        this.f8919d.mo7624c(c2419b0, min);
        int i = this.f8922g + min;
        this.f8922g = i;
        int i2 = this.f8926k;
        if (i < i2) {
            return;
        }
        this.f8919d.mo7625d(this.f8927l, 1, i2, 0, null);
        this.f8927l += this.f8925j;
        this.f8922g = 0;
        this.f8921f = 0;
    }

    @RequiresNonNull({"output"})
    /* renamed from: h */
    private void m9745h(C2419b0 c2419b0) {
        int min = Math.min(c2419b0.mo8867a(), 4 - this.f8922g);
        c2419b0.mo8876j(this.f8916a.mo8870d(), this.f8922g, min);
        int i = this.f8922g + min;
        this.f8922g = i;
        if (i < 4) {
            return;
        }
        this.f8916a.mo8865P(0);
        if (!this.f8917b.mo7195a(this.f8916a.mo8880n())) {
            this.f8922g = 0;
            this.f8921f = 1;
            return;
        }
        C1672d0.C1673a c1673a = this.f8917b;
        this.f8926k = c1673a.f7404c;
        if (!this.f8923h) {
            this.f8925j = (c1673a.f7408g * 1000000) / c1673a.f7405d;
            this.f8919d.mo7626e(new C2503v0.C2505b().mo9064S(this.f8920e).mo9076e0(this.f8917b.f7403b).mo9068W(4096).mo9053H(this.f8917b.f7406e).mo9077f0(this.f8917b.f7405d).mo9067V(this.f8918c).mo9050E());
            this.f8923h = true;
        }
        this.f8916a.mo8865P(0);
        this.f8919d.mo7624c(this.f8916a, 4);
        this.f8921f = 2;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8919d);
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8921f;
            if (i == 0) {
                m9743a(c2419b0);
            } else if (i == 1) {
                m9745h(c2419b0);
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                m9744g(c2419b0);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8921f = 0;
        this.f8922g = 0;
        this.f8924i = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8920e = c1991d.mo7790b();
        this.f8919d = abstractC1944l.mo7663f(c1991d.mo7791c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8927l = j;
    }
}

package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.n0.t */
/* loaded from: classes.dex */
public final class C2011t implements AbstractC1999o {

    /* renamed from: a */
    private final C2419b0 f8889a = new C2419b0(10);

    /* renamed from: b */
    private AbstractC1849b0 f8890b;

    /* renamed from: c */
    private boolean f8891c;

    /* renamed from: d */
    private long f8892d;

    /* renamed from: e */
    private int f8893e;

    /* renamed from: f */
    private int f8894f;

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8890b);
        if (!this.f8891c) {
            return;
        }
        int mo8867a = c2419b0.mo8867a();
        int i = this.f8894f;
        if (i < 10) {
            int min = Math.min(mo8867a, 10 - i);
            System.arraycopy(c2419b0.mo8870d(), c2419b0.mo8871e(), this.f8889a.mo8870d(), this.f8894f, min);
            if (this.f8894f + min == 10) {
                this.f8889a.mo8865P(0);
                if (73 != this.f8889a.mo8853D() || 68 != this.f8889a.mo8853D() || 51 != this.f8889a.mo8853D()) {
                    C2467u.m12054h("Id3Reader", "Discarding invalid ID3 tag");
                    this.f8891c = false;
                    return;
                }
                this.f8889a.mo8866Q(3);
                this.f8893e = this.f8889a.mo8852C() + 10;
            }
        }
        int min2 = Math.min(mo8867a, this.f8893e - this.f8894f);
        this.f8890b.mo7624c(c2419b0, min2);
        this.f8894f += min2;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8891c = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
        int i;
        C2427f.m11769h(this.f8890b);
        if (!this.f8891c || (i = this.f8893e) == 0 || this.f8894f != i) {
            return;
        }
        this.f8890b.mo7625d(this.f8892d, 1, i, 0, null);
        this.f8891c = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 5);
        this.f8890b = mo7663f;
        mo7663f.mo7626e(new C2503v0.C2505b().mo9064S(c1991d.mo7790b()).mo9076e0("application/id3").mo9050E());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f8891c = true;
        this.f8892d = j;
        this.f8893e = 0;
        this.f8894f = 0;
    }
}

package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.i2.n0.t */
/* loaded from: classes.dex */
public final class C2029t implements AbstractC2017o {

    /* renamed from: a */
    private final C2437b0 f8895a = new C2437b0(10);

    /* renamed from: b */
    private AbstractC1867b0 f8896b;

    /* renamed from: c */
    private boolean f8897c;

    /* renamed from: d */
    private long f8898d;

    /* renamed from: e */
    private int f8899e;

    /* renamed from: f */
    private int f8900f;

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8896b);
        if (!this.f8897c) {
            return;
        }
        int m17607a = c2437b0.m17607a();
        int i = this.f8900f;
        if (i < 10) {
            int min = Math.min(m17607a, 10 - i);
            System.arraycopy(c2437b0.m17604d(), c2437b0.m17603e(), this.f8895a.m17604d(), this.f8900f, min);
            if (this.f8900f + min == 10) {
                this.f8895a.m17609P(0);
                if (73 != this.f8895a.m17621D() || 68 != this.f8895a.m17621D() || 51 != this.f8895a.m17621D()) {
                    C2485u.m17296h("Id3Reader", "Discarding invalid ID3 tag");
                    this.f8897c = false;
                    return;
                }
                this.f8895a.m17608Q(3);
                this.f8899e = this.f8895a.m17622C() + 10;
            }
        }
        int min2 = Math.min(m17607a, this.f8899e - this.f8900f);
        this.f8896b.mo11881c(c2437b0, min2);
        this.f8900f += min2;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8897c = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
        int i;
        C2445f.m17557h(this.f8896b);
        if (!this.f8897c || (i = this.f8899e) == 0 || this.f8900f != i) {
            return;
        }
        this.f8896b.mo11875d(this.f8898d, 1, i, 0, null);
        this.f8897c = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 5);
        this.f8896b = mo11906f;
        mo11906f.mo11880e(new C2521v0.C2523b().m17024S(c2009d.m19072b()).m17007e0("application/id3").m17038E());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f8897c = true;
        this.f8898d = j;
        this.f8899e = 0;
        this.f8900f = 0;
    }
}

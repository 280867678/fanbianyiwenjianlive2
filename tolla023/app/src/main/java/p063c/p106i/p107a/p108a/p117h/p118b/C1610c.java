package p063c.p106i.p107a.p108a.p117h.p118b;

import p063c.p106i.p107a.p108a.p117h.p119c.C1623a;

/* renamed from: c.i.a.a.h.b.c */
/* loaded from: classes.dex */
public class C1610c extends C1612e {

    /* renamed from: d */
    static final int f7126d = C1612e.m21380a("ANMF");

    /* renamed from: e */
    int f7127e;

    /* renamed from: f */
    int f7128f;

    /* renamed from: g */
    int f7129g;

    /* renamed from: h */
    int f7130h;

    /* renamed from: i */
    int f7131i;

    /* renamed from: j */
    byte f7132j;

    /* renamed from: k */
    C1608a f7133k;

    /* renamed from: l */
    C1616i f7134l;

    /* renamed from: m */
    C1617j f7135m;

    @Override // p063c.p106i.p107a.p108a.p117h.p118b.C1612e
    /* renamed from: b */
    void mo21378b(C1623a c1623a) {
        int available = c1623a.available();
        this.f7127e = c1623a.m21365e();
        this.f7128f = c1623a.m21365e();
        this.f7129g = c1623a.m21368b();
        this.f7130h = c1623a.m21368b();
        this.f7131i = c1623a.m21365e();
        this.f7132j = c1623a.peek();
        long j = available - this.f7143b;
        while (c1623a.available() > j) {
            C1612e m21370c = C1620m.m21370c(c1623a);
            if (m21370c instanceof C1608a) {
                this.f7133k = (C1608a) m21370c;
            } else if (m21370c instanceof C1616i) {
                this.f7134l = (C1616i) m21370c;
            } else if (m21370c instanceof C1617j) {
                this.f7135m = (C1617j) m21370c;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m21384d() {
        return (this.f7132j & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m21383e() {
        return (this.f7132j & 1) == 1;
    }
}

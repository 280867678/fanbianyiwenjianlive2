package p063c.p104h.p105a.p106a.p115h.p116b;

import p063c.p104h.p105a.p106a.p115h.p117c.C1581a;

/* renamed from: c.h.a.a.h.b.c */
/* loaded from: classes.dex */
public class C1568c extends C1570e {

    /* renamed from: d */
    static final int f7092d = C1570e.m7734a("ANMF");

    /* renamed from: e */
    int f7093e;

    /* renamed from: f */
    int f7094f;

    /* renamed from: g */
    int f7095g;

    /* renamed from: h */
    int f7096h;

    /* renamed from: i */
    int f7097i;

    /* renamed from: j */
    byte f7098j;

    /* renamed from: k */
    C1566a f7099k;

    /* renamed from: l */
    C1574i f7100l;

    /* renamed from: m */
    C1575j f7101m;

    @Override // p063c.p104h.p105a.p106a.p115h.p116b.C1570e
    /* renamed from: b */
    void mo6940b(C1581a c1581a) {
        int available = c1581a.available();
        this.f7093e = c1581a.mo6953e();
        this.f7094f = c1581a.mo6953e();
        this.f7095g = c1581a.mo6950b();
        this.f7096h = c1581a.mo6950b();
        this.f7097i = c1581a.mo6953e();
        this.f7098j = c1581a.peek();
        long j = available - this.f7109b;
        while (c1581a.available() > j) {
            C1570e m7752c = C1578m.m7752c(c1581a);
            if (m7752c instanceof C1566a) {
                this.f7099k = (C1566a) m7752c;
            } else if (m7752c instanceof C1574i) {
                this.f7100l = (C1574i) m7752c;
            } else if (m7752c instanceof C1575j) {
                this.f7101m = (C1575j) m7752c;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo6941d() {
        return (this.f7098j & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean mo6942e() {
        return (this.f7098j & 1) == 1;
    }
}

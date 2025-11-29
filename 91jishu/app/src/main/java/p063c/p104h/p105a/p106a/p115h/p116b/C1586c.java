package p063c.p104h.p105a.p106a.p115h.p116b;

import p063c.p104h.p105a.p106a.p115h.p117c.C1599a;

/* renamed from: c.h.a.a.h.b.c */
/* loaded from: classes.dex */
public class C1586c extends C1588e {

    /* renamed from: d */
    static final int f7098d = C1588e.m20373a("ANMF");

    /* renamed from: e */
    int f7099e;

    /* renamed from: f */
    int f7100f;

    /* renamed from: g */
    int f7101g;

    /* renamed from: h */
    int f7102h;

    /* renamed from: i */
    int f7103i;

    /* renamed from: j */
    byte f7104j;

    /* renamed from: k */
    C1584a f7105k;

    /* renamed from: l */
    C1592i f7106l;

    /* renamed from: m */
    C1593j f7107m;

    @Override // p063c.p104h.p105a.p106a.p115h.p116b.C1588e
    /* renamed from: b */
    void mo20371b(C1599a c1599a) {
        int available = c1599a.available();
        this.f7099e = c1599a.m20358e();
        this.f7100f = c1599a.m20358e();
        this.f7101g = c1599a.m20361b();
        this.f7102h = c1599a.m20361b();
        this.f7103i = c1599a.m20358e();
        this.f7104j = c1599a.peek();
        long j = available - this.f7115b;
        while (c1599a.available() > j) {
            C1588e m20363c = C1596m.m20363c(c1599a);
            if (m20363c instanceof C1584a) {
                this.f7105k = (C1584a) m20363c;
            } else if (m20363c instanceof C1592i) {
                this.f7106l = (C1592i) m20363c;
            } else if (m20363c instanceof C1593j) {
                this.f7107m = (C1593j) m20363c;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m20377d() {
        return (this.f7104j & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m20376e() {
        return (this.f7104j & 1) == 1;
    }
}

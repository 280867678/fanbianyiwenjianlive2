package com.google.p188a.p189a.p190a.p191a;

/* renamed from: com.google.a.a.a.a.e */
/* loaded from: classes4.dex */
public class C5914e {

    /* renamed from: a */
    private static final double f17055a = 0.7071067811865476d;

    /* renamed from: b */
    private static final double f17056b = 0.1666666716337204d;

    /* renamed from: c */
    private static final double f17057c = 0.1666666716337204d;

    /* renamed from: d */
    private C5916g f17058d = new C5916g();

    /* renamed from: e */
    private C5916g f17059e = new C5916g();

    /* renamed from: f */
    private C5916g f17060f = new C5916g();

    /* renamed from: g */
    private C5916g f17061g = new C5916g();

    /* renamed from: h */
    private C5916g f17062h = new C5916g();

    /* renamed from: i */
    private C5912c f17063i = new C5912c();

    /* renamed from: j */
    private C5912c f17064j = new C5912c();

    /* renamed from: k */
    private C5916g f17065k = new C5916g();

    /* renamed from: l */
    private C5916g f17066l = new C5916g();

    /* renamed from: a */
    public void m51256a(C5916g gVar, C5916g gVar2, C5912c cVar) {
        C5916g.m51236c(gVar, gVar2, this.f17059e);
        if (this.f17059e.m51238c() != 0.0d) {
            this.f17060f.m51245a(gVar);
            this.f17061g.m51245a(gVar2);
            this.f17059e.m51242b();
            this.f17060f.m51242b();
            this.f17061g.m51242b();
            C5912c cVar2 = this.f17063i;
            cVar2.m51286b(0, this.f17060f);
            cVar2.m51286b(1, this.f17059e);
            C5916g.m51236c(this.f17059e, this.f17060f, this.f17058d);
            cVar2.m51286b(2, this.f17058d);
            C5912c cVar3 = this.f17064j;
            cVar3.m51286b(0, this.f17061g);
            cVar3.m51286b(1, this.f17059e);
            C5916g.m51236c(this.f17059e, this.f17061g, this.f17058d);
            cVar3.m51286b(2, this.f17058d);
            cVar2.m51283c();
            C5912c.m51284b(cVar3, cVar2, cVar);
        } else if (C5916g.m51244a(gVar, gVar2) >= 0.0d) {
            cVar.m51288b();
        } else {
            C5916g.m51240b(gVar, this.f17062h);
            m51257a(this.f17062h, cVar);
        }
    }

    /* renamed from: a */
    private void m51257a(C5916g gVar, C5912c cVar) {
        this.f17066l.m51245a(gVar);
        C5916g gVar2 = this.f17066l;
        gVar2.m51248a(3.141592653589793d / gVar2.m51238c());
        m51258a(this.f17066l, 0.0d, 0.20264236728467558d, cVar);
    }

    /* renamed from: a */
    public void m51259a(C5912c cVar, C5916g gVar) {
        double a = (((cVar.m51294a(0, 0) + cVar.m51294a(1, 1)) + cVar.m51294a(2, 2)) - 1.0d) * 0.5d;
        gVar.m51247a((cVar.m51294a(2, 1) - cVar.m51294a(1, 2)) / 2.0d, (cVar.m51294a(0, 2) - cVar.m51294a(2, 0)) / 2.0d, (cVar.m51294a(1, 0) - cVar.m51294a(0, 1)) / 2.0d);
        double c = gVar.m51238c();
        if (a > f17055a) {
            if (c > 0.0d) {
                gVar.m51248a(Math.asin(c) / c);
            }
        } else if (a > -0.7071067811865476d) {
            gVar.m51248a(Math.acos(a) / c);
        } else {
            double asin = 3.141592653589793d - Math.asin(c);
            double a2 = cVar.m51294a(0, 0) - a;
            double a3 = cVar.m51294a(1, 1) - a;
            double a4 = cVar.m51294a(2, 2) - a;
            C5916g gVar2 = this.f17065k;
            double d = a2 * a2;
            double d2 = a3 * a3;
            if (d > d2 && d > a4 * a4) {
                gVar2.m51247a(a2, (cVar.m51294a(1, 0) + cVar.m51294a(0, 1)) / 2.0d, (cVar.m51294a(0, 2) + cVar.m51294a(2, 0)) / 2.0d);
            } else if (d2 > a4 * a4) {
                gVar2.m51247a((cVar.m51294a(1, 0) + cVar.m51294a(0, 1)) / 2.0d, a3, (cVar.m51294a(2, 1) + cVar.m51294a(1, 2)) / 2.0d);
            } else {
                gVar2.m51247a((cVar.m51294a(0, 2) + cVar.m51294a(2, 0)) / 2.0d, (cVar.m51294a(2, 1) + cVar.m51294a(1, 2)) / 2.0d, a4);
            }
            if (C5916g.m51244a(gVar2, gVar) < 0.0d) {
                gVar2.m51248a(-1.0d);
            }
            gVar2.m51242b();
            gVar2.m51248a(asin);
            gVar.m51245a(gVar2);
        }
    }

    /* renamed from: a */
    private static void m51258a(C5916g gVar, double d, double d2, C5912c cVar) {
        double d3 = gVar.f17079a * gVar.f17079a;
        double d4 = gVar.f17080b * gVar.f17080b;
        double d5 = gVar.f17081c * gVar.f17081c;
        cVar.m51293a(0, 0, 1.0d - ((d4 + d5) * d2));
        cVar.m51293a(1, 1, 1.0d - ((d5 + d3) * d2));
        cVar.m51293a(2, 2, 1.0d - ((d3 + d4) * d2));
        double d6 = gVar.f17081c * d;
        double d7 = gVar.f17079a * gVar.f17080b * d2;
        cVar.m51293a(0, 1, d7 - d6);
        cVar.m51293a(1, 0, d7 + d6);
        double d8 = gVar.f17080b * d;
        double d9 = gVar.f17079a * gVar.f17081c * d2;
        cVar.m51293a(0, 2, d9 + d8);
        cVar.m51293a(2, 0, d9 - d8);
        double d10 = gVar.f17079a * d;
        double d11 = gVar.f17080b * gVar.f17081c * d2;
        cVar.m51293a(1, 2, d11 - d10);
        cVar.m51293a(2, 1, d11 + d10);
    }
}

package com.google.p188a.p189a.p190a.p191a;

/* renamed from: com.google.a.a.a.a.f */
/* loaded from: classes4.dex */
public class C5915f {

    /* renamed from: a */
    private static final double f17067a = 0.7071067811865476d;

    /* renamed from: b */
    private static final double f17068b = 0.1666666716337204d;

    /* renamed from: c */
    private static final double f17069c = 0.1666666716337204d;

    /* renamed from: d */
    private static C5916g f17070d = new C5916g();

    /* renamed from: e */
    private static C5916g f17071e = new C5916g();

    /* renamed from: f */
    private static C5916g f17072f = new C5916g();

    /* renamed from: g */
    private static C5916g f17073g = new C5916g();

    /* renamed from: h */
    private static C5916g f17074h = new C5916g();

    /* renamed from: i */
    private static C5912c f17075i = new C5912c();

    /* renamed from: j */
    private static C5912c f17076j = new C5912c();

    /* renamed from: k */
    private static C5916g f17077k = new C5916g();

    /* renamed from: l */
    private static C5916g f17078l = new C5916g();

    /* renamed from: a */
    public static void m51251a(C5916g gVar, C5916g gVar2, C5912c cVar) {
        C5916g.m51236c(gVar, gVar2, f17071e);
        if (f17071e.m51238c() != 0.0d) {
            f17072f.m51245a(gVar);
            f17073g.m51245a(gVar2);
            f17071e.m51242b();
            f17072f.m51242b();
            f17073g.m51242b();
            C5912c cVar2 = f17075i;
            cVar2.m51286b(0, f17072f);
            cVar2.m51286b(1, f17071e);
            C5916g.m51236c(f17071e, f17072f, f17070d);
            cVar2.m51286b(2, f17070d);
            C5912c cVar3 = f17076j;
            cVar3.m51286b(0, f17073g);
            cVar3.m51286b(1, f17071e);
            C5916g.m51236c(f17071e, f17073g, f17070d);
            cVar3.m51286b(2, f17070d);
            cVar2.m51283c();
            C5912c.m51284b(cVar3, cVar2, cVar);
        } else if (C5916g.m51244a(gVar, gVar2) >= 0.0d) {
            cVar.m51288b();
        } else {
            C5916g.m51240b(gVar, f17074h);
            m51250b(f17074h, cVar);
        }
    }

    /* renamed from: b */
    private static void m51250b(C5916g gVar, C5912c cVar) {
        f17078l.m51245a(gVar);
        C5916g gVar2 = f17078l;
        gVar2.m51248a(3.141592653589793d / gVar2.m51238c());
        m51253a(f17078l, 0.0d, 0.20264236728467558d, cVar);
    }

    /* renamed from: a */
    public static void m51252a(C5916g gVar, C5912c cVar) {
        double d;
        double d2;
        double d3;
        double a = C5916g.m51244a(gVar, gVar);
        double sqrt = Math.sqrt(a);
        double d4 = 0.5d;
        if (a < 1.0E-8d) {
            d3 = a * 0.1666666716337204d;
        } else if (a < 1.0E-6d) {
            d4 = 0.5d - (0.0416666679084301d * a);
            double d5 = a * 0.1666666716337204d;
            d3 = d5 * (1.0d - d5);
        } else {
            double d6 = 1.0d / sqrt;
            d2 = Math.sin(sqrt) * d6;
            d = d6 * d6 * (1.0d - Math.cos(sqrt));
            m51253a(gVar, d2, d, cVar);
        }
        d2 = 1.0d - d3;
        d = d4;
        m51253a(gVar, d2, d, cVar);
    }

    /* renamed from: a */
    public static void m51254a(C5912c cVar, C5916g gVar) {
        double a = (((cVar.m51294a(0, 0) + cVar.m51294a(1, 1)) + cVar.m51294a(2, 2)) - 1.0d) * 0.5d;
        gVar.m51247a((cVar.m51294a(2, 1) - cVar.m51294a(1, 2)) / 2.0d, (cVar.m51294a(0, 2) - cVar.m51294a(2, 0)) / 2.0d, (cVar.m51294a(1, 0) - cVar.m51294a(0, 1)) / 2.0d);
        double c = gVar.m51238c();
        if (a > f17067a) {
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
            C5916g gVar2 = f17077k;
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
    private static void m51253a(C5916g gVar, double d, double d2, C5912c cVar) {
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

    /* renamed from: a */
    public static void m51255a(int i, C5912c cVar, C5912c cVar2) {
        cVar2.m51293a(i, 0, 0.0d);
        int i2 = (i + 1) % 3;
        int i3 = (i + 2) % 3;
        cVar2.m51293a(i2, 0, -cVar.m51294a(i3, 0));
        cVar2.m51293a(i3, 0, cVar.m51294a(i2, 0));
    }
}

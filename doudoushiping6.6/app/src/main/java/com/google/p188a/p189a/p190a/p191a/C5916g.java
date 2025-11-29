package com.google.p188a.p189a.p190a.p191a;

/* renamed from: com.google.a.a.a.a.g */
/* loaded from: classes4.dex */
public class C5916g {

    /* renamed from: a */
    public double f17079a;

    /* renamed from: b */
    public double f17080b;

    /* renamed from: c */
    public double f17081c;

    public C5916g() {
    }

    public C5916g(double d, double d2, double d3) {
        m51247a(d, d2, d3);
    }

    /* renamed from: a */
    public void m51247a(double d, double d2, double d3) {
        this.f17079a = d;
        this.f17080b = d2;
        this.f17081c = d3;
    }

    /* renamed from: a */
    public void m51246a(int i, double d) {
        if (i == 0) {
            this.f17079a = d;
        } else if (i == 1) {
            this.f17080b = d;
        } else {
            this.f17081c = d;
        }
    }

    /* renamed from: a */
    public void m51249a() {
        this.f17081c = 0.0d;
        this.f17080b = 0.0d;
        this.f17079a = 0.0d;
    }

    /* renamed from: a */
    public void m51245a(C5916g gVar) {
        this.f17079a = gVar.f17079a;
        this.f17080b = gVar.f17080b;
        this.f17081c = gVar.f17081c;
    }

    /* renamed from: a */
    public void m51248a(double d) {
        this.f17079a *= d;
        this.f17080b *= d;
        this.f17081c *= d;
    }

    /* renamed from: b */
    public void m51242b() {
        double c = m51238c();
        if (c != 0.0d) {
            m51248a(1.0d / c);
        }
    }

    /* renamed from: a */
    public static double m51244a(C5916g gVar, C5916g gVar2) {
        return (gVar.f17079a * gVar2.f17079a) + (gVar.f17080b * gVar2.f17080b) + (gVar.f17081c * gVar2.f17081c);
    }

    /* renamed from: c */
    public double m51238c() {
        double d = this.f17079a;
        double d2 = this.f17080b;
        double d3 = (d * d) + (d2 * d2);
        double d4 = this.f17081c;
        return Math.sqrt(d3 + (d4 * d4));
    }

    /* renamed from: b */
    public boolean m51241b(C5916g gVar) {
        return this.f17079a == gVar.f17079a && this.f17080b == gVar.f17080b && this.f17081c == gVar.f17081c;
    }

    /* renamed from: a */
    public static void m51243a(C5916g gVar, C5916g gVar2, C5916g gVar3) {
        gVar3.m51247a(gVar.f17079a + gVar2.f17079a, gVar.f17080b + gVar2.f17080b, gVar.f17081c + gVar2.f17081c);
    }

    /* renamed from: b */
    public static void m51239b(C5916g gVar, C5916g gVar2, C5916g gVar3) {
        gVar3.m51247a(gVar.f17079a - gVar2.f17079a, gVar.f17080b - gVar2.f17080b, gVar.f17081c - gVar2.f17081c);
    }

    /* renamed from: c */
    public static void m51236c(C5916g gVar, C5916g gVar2, C5916g gVar3) {
        double d = gVar.f17080b;
        double d2 = gVar2.f17081c;
        double d3 = gVar.f17081c;
        double d4 = gVar2.f17080b;
        double d5 = gVar2.f17079a;
        double d6 = gVar.f17079a;
        gVar3.m51247a((d * d2) - (d3 * d4), (d3 * d5) - (d2 * d6), (d6 * d4) - (d * d5));
    }

    /* renamed from: b */
    public static void m51240b(C5916g gVar, C5916g gVar2) {
        int c = m51237c(gVar) - 1;
        if (c < 0) {
            c = 2;
        }
        gVar2.m51249a();
        gVar2.m51246a(c, 1.0d);
        m51236c(gVar, gVar2, gVar2);
        gVar2.m51242b();
    }

    /* renamed from: c */
    public static int m51237c(C5916g gVar) {
        double abs = Math.abs(gVar.f17079a);
        double abs2 = Math.abs(gVar.f17080b);
        double abs3 = Math.abs(gVar.f17081c);
        return abs > abs2 ? abs > abs3 ? 0 : 2 : abs2 > abs3 ? 1 : 2;
    }

    public String toString() {
        return "{ " + Double.toString(this.f17079a) + ", " + Double.toString(this.f17080b) + ", " + Double.toString(this.f17081c) + " }";
    }
}

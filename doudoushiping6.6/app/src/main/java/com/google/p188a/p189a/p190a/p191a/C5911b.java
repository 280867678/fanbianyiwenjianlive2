package com.google.p188a.p189a.p190a.p191a;

import java.util.concurrent.TimeUnit;

/* renamed from: com.google.a.a.a.a.b */
/* loaded from: classes4.dex */
public class C5911b {

    /* renamed from: a */
    private static final double f16988a;

    /* renamed from: b */
    private final double f16989b;

    /* renamed from: d */
    private long f16991d;

    /* renamed from: e */
    private int f16992e;

    /* renamed from: c */
    private final C5916g f16990c = new C5916g();

    /* renamed from: f */
    private final C5916g f16993f = new C5916g();

    public C5911b(double d) {
        this.f16989b = 1.0d / (d * 6.283185307179586d);
    }

    /* renamed from: a */
    public int m51301a() {
        return this.f16992e;
    }

    /* renamed from: a */
    public void m51300a(C5916g gVar, long j) {
        m51299a(gVar, j, 1.0d);
    }

    /* renamed from: a */
    public void m51299a(C5916g gVar, long j, double d) {
        this.f16992e++;
        if (this.f16992e == 1) {
            this.f16990c.m51245a(gVar);
            this.f16991d = j;
            return;
        }
        double d2 = j - this.f16991d;
        Double.isNaN(d2);
        double d3 = d * d2 * f16988a;
        double d4 = d3 / (this.f16989b + d3);
        this.f16990c.m51248a(1.0d - d4);
        this.f16993f.m51245a(gVar);
        this.f16993f.m51248a(d4);
        C5916g gVar2 = this.f16993f;
        C5916g gVar3 = this.f16990c;
        C5916g.m51243a(gVar2, gVar3, gVar3);
        this.f16991d = j;
    }

    /* renamed from: b */
    public C5916g m51298b() {
        return this.f16990c;
    }

    static {
        double convert = TimeUnit.NANOSECONDS.convert(1L, TimeUnit.SECONDS);
        Double.isNaN(convert);
        f16988a = 1.0d / convert;
    }
}

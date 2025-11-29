package p063c.p120j.p197d.p209x.p210r;

import p063c.p120j.p197d.C2971q;

/* renamed from: c.j.d.x.r.c */
/* loaded from: classes.dex */
public final class C3038c {

    /* renamed from: a */
    private final int f12693a;

    /* renamed from: b */
    private final int[] f12694b;

    /* renamed from: c */
    private final C2971q[] f12695c;

    public C3038c(int i, int[] iArr, int i2, int i3, int i4) {
        this.f12693a = i;
        this.f12694b = iArr;
        float f = i4;
        this.f12695c = new C2971q[]{new C2971q(i2, f), new C2971q(i3, f)};
    }

    /* renamed from: a */
    public C2971q[] m16464a() {
        return this.f12695c;
    }

    /* renamed from: b */
    public int[] m16463b() {
        return this.f12694b;
    }

    /* renamed from: c */
    public int m16462c() {
        return this.f12693a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3038c) && this.f12693a == ((C3038c) obj).f12693a;
    }

    public int hashCode() {
        return this.f12693a;
    }
}

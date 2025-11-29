package p063c.p120j.p197d;

import p063c.p120j.p197d.p201u.p202m.C2993a;

/* renamed from: c.j.d.q */
/* loaded from: classes.dex */
public class C2971q {

    /* renamed from: a */
    private final float f12514a;

    /* renamed from: b */
    private final float f12515b;

    public C2971q(float f, float f2) {
        this.f12514a = f;
        this.f12515b = f2;
    }

    /* renamed from: a */
    private static float m16744a(C2971q c2971q, C2971q c2971q2, C2971q c2971q3) {
        float f = c2971q2.f12514a;
        float f2 = c2971q2.f12515b;
        return ((c2971q3.f12514a - f) * (c2971q.f12515b - f2)) - ((c2971q3.f12515b - f2) * (c2971q.f12514a - f));
    }

    /* renamed from: b */
    public static float m16743b(C2971q c2971q, C2971q c2971q2) {
        return C2993a.m16631a(c2971q.f12514a, c2971q.f12515b, c2971q2.f12514a, c2971q2.f12515b);
    }

    /* renamed from: e */
    public static void m16740e(C2971q[] c2971qArr) {
        C2971q c2971q;
        C2971q c2971q2;
        C2971q c2971q3;
        float m16743b = m16743b(c2971qArr[0], c2971qArr[1]);
        float m16743b2 = m16743b(c2971qArr[1], c2971qArr[2]);
        float m16743b3 = m16743b(c2971qArr[0], c2971qArr[2]);
        if (m16743b2 >= m16743b && m16743b2 >= m16743b3) {
            c2971q = c2971qArr[0];
            c2971q2 = c2971qArr[1];
            c2971q3 = c2971qArr[2];
        } else if (m16743b3 < m16743b2 || m16743b3 < m16743b) {
            c2971q = c2971qArr[2];
            c2971q2 = c2971qArr[0];
            c2971q3 = c2971qArr[1];
        } else {
            c2971q = c2971qArr[1];
            c2971q2 = c2971qArr[0];
            c2971q3 = c2971qArr[2];
        }
        if (m16744a(c2971q2, c2971q, c2971q3) < 0.0f) {
            C2971q c2971q4 = c2971q3;
            c2971q3 = c2971q2;
            c2971q2 = c2971q4;
        }
        c2971qArr[0] = c2971q2;
        c2971qArr[1] = c2971q;
        c2971qArr[2] = c2971q3;
    }

    /* renamed from: c */
    public final float m16742c() {
        return this.f12514a;
    }

    /* renamed from: d */
    public final float m16741d() {
        return this.f12515b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2971q) {
            C2971q c2971q = (C2971q) obj;
            if (this.f12514a == c2971q.f12514a && this.f12515b == c2971q.f12515b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f12514a) * 31) + Float.floatToIntBits(this.f12515b);
    }

    public final String toString() {
        return "(" + this.f12514a + ',' + this.f12515b + ')';
    }
}

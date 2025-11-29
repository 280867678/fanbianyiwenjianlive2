package p063c.p118i.p195d;

import p063c.p118i.p195d.p199u.p200m.C2951a;

/* renamed from: c.i.d.q */
/* loaded from: classes.dex */
public class C2929q {

    /* renamed from: a */
    private final float f12480a;

    /* renamed from: b */
    private final float f12481b;

    public C2929q(float f, float f2) {
        this.f12480a = f;
        this.f12481b = f2;
    }

    /* renamed from: a */
    private static float m13978a(C2929q c2929q, C2929q c2929q2, C2929q c2929q3) {
        float f = c2929q2.f12480a;
        float f2 = c2929q2.f12481b;
        return ((c2929q3.f12480a - f) * (c2929q.f12481b - f2)) - ((c2929q3.f12481b - f2) * (c2929q.f12480a - f));
    }

    /* renamed from: b */
    public static float m13979b(C2929q c2929q, C2929q c2929q2) {
        return C2951a.m14096a(c2929q.f12480a, c2929q.f12481b, c2929q2.f12480a, c2929q2.f12481b);
    }

    /* renamed from: e */
    public static void m13980e(C2929q[] c2929qArr) {
        C2929q c2929q;
        C2929q c2929q2;
        C2929q c2929q3;
        float m13979b = m13979b(c2929qArr[0], c2929qArr[1]);
        float m13979b2 = m13979b(c2929qArr[1], c2929qArr[2]);
        float m13979b3 = m13979b(c2929qArr[0], c2929qArr[2]);
        if (m13979b2 >= m13979b && m13979b2 >= m13979b3) {
            c2929q = c2929qArr[0];
            c2929q2 = c2929qArr[1];
            c2929q3 = c2929qArr[2];
        } else if (m13979b3 < m13979b2 || m13979b3 < m13979b) {
            c2929q = c2929qArr[2];
            c2929q2 = c2929qArr[0];
            c2929q3 = c2929qArr[1];
        } else {
            c2929q = c2929qArr[1];
            c2929q2 = c2929qArr[0];
            c2929q3 = c2929qArr[2];
        }
        if (m13978a(c2929q2, c2929q, c2929q3) < 0.0f) {
            C2929q c2929q4 = c2929q3;
            c2929q3 = c2929q2;
            c2929q2 = c2929q4;
        }
        c2929qArr[0] = c2929q2;
        c2929qArr[1] = c2929q;
        c2929qArr[2] = c2929q3;
    }

    /* renamed from: c */
    public final float mo10150c() {
        return this.f12480a;
    }

    /* renamed from: d */
    public final float mo10151d() {
        return this.f12481b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2929q) {
            C2929q c2929q = (C2929q) obj;
            if (this.f12480a == c2929q.f12480a && this.f12481b == c2929q.f12481b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f12480a) * 31) + Float.floatToIntBits(this.f12481b);
    }

    public final String toString() {
        return "(" + this.f12480a + ',' + this.f12481b + ')';
    }
}

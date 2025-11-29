package p063c.p118i.p195d;

import p063c.p118i.p195d.p199u.p200m.C2969a;

/* renamed from: c.i.d.q */
/* loaded from: classes.dex */
public class C2947q {

    /* renamed from: a */
    private final float f12486a;

    /* renamed from: b */
    private final float f12487b;

    public C2947q(float f, float f2) {
        this.f12486a = f;
        this.f12487b = f2;
    }

    /* renamed from: a */
    private static float m15737a(C2947q c2947q, C2947q c2947q2, C2947q c2947q3) {
        float f = c2947q2.f12486a;
        float f2 = c2947q2.f12487b;
        return ((c2947q3.f12486a - f) * (c2947q.f12487b - f2)) - ((c2947q3.f12487b - f2) * (c2947q.f12486a - f));
    }

    /* renamed from: b */
    public static float m15736b(C2947q c2947q, C2947q c2947q2) {
        return C2969a.m15624a(c2947q.f12486a, c2947q.f12487b, c2947q2.f12486a, c2947q2.f12487b);
    }

    /* renamed from: e */
    public static void m15733e(C2947q[] c2947qArr) {
        C2947q c2947q;
        C2947q c2947q2;
        C2947q c2947q3;
        float m15736b = m15736b(c2947qArr[0], c2947qArr[1]);
        float m15736b2 = m15736b(c2947qArr[1], c2947qArr[2]);
        float m15736b3 = m15736b(c2947qArr[0], c2947qArr[2]);
        if (m15736b2 >= m15736b && m15736b2 >= m15736b3) {
            c2947q = c2947qArr[0];
            c2947q2 = c2947qArr[1];
            c2947q3 = c2947qArr[2];
        } else if (m15736b3 < m15736b2 || m15736b3 < m15736b) {
            c2947q = c2947qArr[2];
            c2947q2 = c2947qArr[0];
            c2947q3 = c2947qArr[1];
        } else {
            c2947q = c2947qArr[1];
            c2947q2 = c2947qArr[0];
            c2947q3 = c2947qArr[2];
        }
        if (m15737a(c2947q2, c2947q, c2947q3) < 0.0f) {
            C2947q c2947q4 = c2947q3;
            c2947q3 = c2947q2;
            c2947q2 = c2947q4;
        }
        c2947qArr[0] = c2947q2;
        c2947qArr[1] = c2947q;
        c2947qArr[2] = c2947q3;
    }

    /* renamed from: c */
    public final float m15735c() {
        return this.f12486a;
    }

    /* renamed from: d */
    public final float m15734d() {
        return this.f12487b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2947q) {
            C2947q c2947q = (C2947q) obj;
            if (this.f12486a == c2947q.f12486a && this.f12487b == c2947q.f12487b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f12486a) * 31) + Float.floatToIntBits(this.f12487b);
    }

    public final String toString() {
        return "(" + this.f12486a + ',' + this.f12487b + ')';
    }
}

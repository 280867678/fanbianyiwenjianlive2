package p067e.p170j.p222b;

import p067e.p170j.p222b.p226o.p227l.MathUtils;

/* renamed from: e.j.b.k */
/* loaded from: classes.dex */
public class ResultPoint {

    /* renamed from: a */
    public final float f16639a;

    /* renamed from: b */
    public final float f16640b;

    public ResultPoint(float f, float f2) {
        this.f16639a = f;
        this.f16640b = f2;
    }

    /* renamed from: a */
    public final float m5908a() {
        return this.f16639a;
    }

    /* renamed from: b */
    public final float m5904b() {
        return this.f16640b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint kVar = (ResultPoint) obj;
            if (this.f16639a == kVar.f16639a && this.f16640b == kVar.f16640b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f16639a) * 31) + Float.floatToIntBits(this.f16640b);
    }

    public final String toString() {
        return "(" + this.f16639a + ',' + this.f16640b + ')';
    }

    /* renamed from: a */
    public static void m5905a(ResultPoint[] kVarArr) {
        ResultPoint kVar;
        ResultPoint kVar2;
        ResultPoint kVar3;
        float a = m5907a(kVarArr[0], kVarArr[1]);
        float a2 = m5907a(kVarArr[1], kVarArr[2]);
        float a3 = m5907a(kVarArr[0], kVarArr[2]);
        if (a2 >= a && a2 >= a3) {
            kVar3 = kVarArr[0];
            kVar2 = kVarArr[1];
            kVar = kVarArr[2];
        } else if (a3 < a2 || a3 < a) {
            kVar3 = kVarArr[2];
            kVar2 = kVarArr[0];
            kVar = kVarArr[1];
        } else {
            kVar3 = kVarArr[1];
            kVar2 = kVarArr[0];
            kVar = kVarArr[2];
        }
        if (m5906a(kVar2, kVar3, kVar) < 0.0f) {
            kVar = kVar2;
            kVar2 = kVar;
        }
        kVarArr[0] = kVar2;
        kVarArr[1] = kVar3;
        kVarArr[2] = kVar;
    }

    /* renamed from: a */
    public static float m5907a(ResultPoint kVar, ResultPoint kVar2) {
        return MathUtils.m5769a(kVar.f16639a, kVar.f16640b, kVar2.f16639a, kVar2.f16640b);
    }

    /* renamed from: a */
    public static float m5906a(ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3) {
        float f = kVar2.f16639a;
        float f2 = kVar2.f16640b;
        return ((kVar3.f16639a - f) * (kVar.f16640b - f2)) - ((kVar3.f16640b - f2) * (kVar.f16639a - f));
    }
}

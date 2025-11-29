package com.google.zxing;

import com.google.zxing.common.p252a.C4629a;

/* renamed from: com.google.zxing.l */
/* loaded from: classes2.dex */
public class ResultPoint {

    /* renamed from: a */
    private final float f26277a;

    /* renamed from: b */
    private final float f26278b;

    public ResultPoint(float f, float f2) {
        this.f26277a = f;
        this.f26278b = f2;
    }

    /* renamed from: a */
    public final float m15253a() {
        return this.f26277a;
    }

    /* renamed from: b */
    public final float m15249b() {
        return this.f26278b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ResultPoint)) {
            return false;
        }
        ResultPoint lVar = (ResultPoint) obj;
        return this.f26277a == lVar.f26277a && this.f26278b == lVar.f26278b;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f26277a) * 31) + Float.floatToIntBits(this.f26278b);
    }

    public final String toString() {
        return "(" + this.f26277a + ',' + this.f26278b + ')';
    }

    /* renamed from: a */
    public static void m15250a(ResultPoint[] lVarArr) {
        ResultPoint lVar;
        ResultPoint lVar2;
        ResultPoint lVar3;
        float a = m15252a(lVarArr[0], lVarArr[1]);
        float a2 = m15252a(lVarArr[1], lVarArr[2]);
        float a3 = m15252a(lVarArr[0], lVarArr[2]);
        if (a2 >= a && a2 >= a3) {
            lVar3 = lVarArr[0];
            lVar2 = lVarArr[1];
            lVar = lVarArr[2];
        } else if (a3 < a2 || a3 < a) {
            lVar3 = lVarArr[2];
            lVar2 = lVarArr[0];
            lVar = lVarArr[1];
        } else {
            lVar3 = lVarArr[1];
            lVar2 = lVarArr[0];
            lVar = lVarArr[2];
        }
        if (m15251a(lVar2, lVar3, lVar) < 0.0f) {
            lVar = lVar2;
            lVar2 = lVar;
        }
        lVarArr[0] = lVar2;
        lVarArr[1] = lVar3;
        lVarArr[2] = lVar;
    }

    /* renamed from: a */
    public static float m15252a(ResultPoint lVar, ResultPoint lVar2) {
        return C4629a.m15700a(lVar.f26277a, lVar.f26278b, lVar2.f26277a, lVar2.f26278b);
    }

    /* renamed from: a */
    private static float m15251a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3) {
        float f = lVar2.f26277a;
        float f2 = lVar2.f26278b;
        return ((lVar3.f26277a - f) * (lVar.f26278b - f2)) - ((lVar3.f26278b - f2) * (lVar.f26277a - f));
    }
}

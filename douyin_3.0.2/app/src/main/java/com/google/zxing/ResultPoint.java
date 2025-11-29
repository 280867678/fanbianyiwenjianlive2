package com.google.zxing;

import com.google.zxing.common.p232a.C4266a;

/* renamed from: com.google.zxing.l */
/* loaded from: classes.dex */
public class ResultPoint {

    /* renamed from: a */
    private final float f24251a;

    /* renamed from: b */
    private final float f24252b;

    public ResultPoint(float f, float f2) {
        this.f24251a = f;
        this.f24252b = f2;
    }

    /* renamed from: a */
    public final float m12668a() {
        return this.f24251a;
    }

    /* renamed from: b */
    public final float m12664b() {
        return this.f24252b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ResultPoint)) {
            return false;
        }
        ResultPoint lVar = (ResultPoint) obj;
        return this.f24251a == lVar.f24251a && this.f24252b == lVar.f24252b;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f24251a) * 31) + Float.floatToIntBits(this.f24252b);
    }

    public final String toString() {
        return "(" + this.f24251a + ',' + this.f24252b + ')';
    }

    /* renamed from: a */
    public static void m12665a(ResultPoint[] lVarArr) {
        ResultPoint lVar;
        ResultPoint lVar2;
        ResultPoint lVar3;
        float a = m12667a(lVarArr[0], lVarArr[1]);
        float a2 = m12667a(lVarArr[1], lVarArr[2]);
        float a3 = m12667a(lVarArr[0], lVarArr[2]);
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
        if (m12666a(lVar2, lVar3, lVar) < 0.0f) {
            lVar = lVar2;
            lVar2 = lVar;
        }
        lVarArr[0] = lVar2;
        lVarArr[1] = lVar3;
        lVarArr[2] = lVar;
    }

    /* renamed from: a */
    public static float m12667a(ResultPoint lVar, ResultPoint lVar2) {
        return C4266a.m13115a(lVar.f24251a, lVar.f24252b, lVar2.f24251a, lVar2.f24252b);
    }

    /* renamed from: a */
    private static float m12666a(ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3) {
        float f = lVar2.f24251a;
        float f2 = lVar2.f24252b;
        return ((lVar3.f24251a - f) * (lVar.f24252b - f2)) - ((lVar3.f24252b - f2) * (lVar.f24251a - f));
    }
}

package com.google.zxing;

import com.google.zxing.common.p223a.C7058a;

/* renamed from: com.google.zxing.l */
/* loaded from: classes4.dex */
public class C7108l {

    /* renamed from: a */
    private final float f23392a;

    /* renamed from: b */
    private final float f23393b;

    public C7108l(float f, float f2) {
        this.f23392a = f;
        this.f23393b = f2;
    }

    /* renamed from: a */
    public final float m46545a() {
        return this.f23392a;
    }

    /* renamed from: b */
    public final float m46541b() {
        return this.f23393b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7108l) {
            C7108l lVar = (C7108l) obj;
            if (this.f23392a == lVar.f23392a && this.f23393b == lVar.f23393b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f23392a) * 31) + Float.floatToIntBits(this.f23393b);
    }

    public final String toString() {
        return "(" + this.f23392a + ',' + this.f23393b + ')';
    }

    /* renamed from: a */
    public static void m46542a(C7108l[] lVarArr) {
        C7108l lVar;
        C7108l lVar2;
        C7108l lVar3;
        float a = m46544a(lVarArr[0], lVarArr[1]);
        float a2 = m46544a(lVarArr[1], lVarArr[2]);
        float a3 = m46544a(lVarArr[0], lVarArr[2]);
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
        if (m46543a(lVar2, lVar3, lVar) < 0.0f) {
            lVar2 = lVar;
            lVar = lVar2;
        }
        lVarArr[0] = lVar2;
        lVarArr[1] = lVar3;
        lVarArr[2] = lVar;
    }

    /* renamed from: a */
    public static float m46544a(C7108l lVar, C7108l lVar2) {
        return C7058a.m46804a(lVar.f23392a, lVar.f23393b, lVar2.f23392a, lVar2.f23393b);
    }

    /* renamed from: a */
    private static float m46543a(C7108l lVar, C7108l lVar2, C7108l lVar3) {
        float f = lVar2.f23392a;
        float f2 = lVar2.f23393b;
        return ((lVar3.f23392a - f) * (lVar.f23393b - f2)) - ((lVar3.f23393b - f2) * (lVar.f23392a - f));
    }
}

package com.google.zxing;

import com.google.zxing.common.l.a;

/* compiled from: ResultPoint.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final float f7420a;

    /* renamed from: b  reason: collision with root package name */
    private final float f7421b;

    public l(float f, float f2) {
        this.f7420a = f;
        this.f7421b = f2;
    }

    public final float a() {
        return this.f7420a;
    }

    public final float b() {
        return this.f7421b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f7420a == lVar.f7420a && this.f7421b == lVar.f7421b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f7420a) * 31) + Float.floatToIntBits(this.f7421b);
    }

    public final String toString() {
        return "(" + this.f7420a + ',' + this.f7421b + ')';
    }

    public static void a(l[] lVarArr) {
        l lVar;
        l lVar2;
        l lVar3;
        float a2 = a(lVarArr[0], lVarArr[1]);
        float a3 = a(lVarArr[1], lVarArr[2]);
        float a4 = a(lVarArr[0], lVarArr[2]);
        if (a3 >= a2 && a3 >= a4) {
            lVar3 = lVarArr[0];
            lVar2 = lVarArr[1];
            lVar = lVarArr[2];
        } else if (a4 < a3 || a4 < a2) {
            lVar3 = lVarArr[2];
            lVar2 = lVarArr[0];
            lVar = lVarArr[1];
        } else {
            lVar3 = lVarArr[1];
            lVar2 = lVarArr[0];
            lVar = lVarArr[2];
        }
        if (a(lVar2, lVar3, lVar) < 0.0f) {
            lVar = lVar2;
            lVar2 = lVar;
        }
        lVarArr[0] = lVar2;
        lVarArr[1] = lVar3;
        lVarArr[2] = lVar;
    }

    public static float a(l lVar, l lVar2) {
        return a.a(lVar.f7420a, lVar.f7421b, lVar2.f7420a, lVar2.f7421b);
    }

    private static float a(l lVar, l lVar2, l lVar3) {
        float f = lVar2.f7420a;
        float f2 = lVar2.f7421b;
        return ((lVar3.f7420a - f) * (lVar.f7421b - f2)) - ((lVar3.f7421b - f2) * (lVar.f7420a - f));
    }
}

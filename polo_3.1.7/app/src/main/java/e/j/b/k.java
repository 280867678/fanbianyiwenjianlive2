package e.j.b;

import e.j.b.o.l.a;

/* compiled from: ResultPoint.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final float f11017a;

    /* renamed from: b  reason: collision with root package name */
    public final float f11018b;

    public k(float f2, float f3) {
        this.f11017a = f2;
        this.f11018b = f3;
    }

    public final float a() {
        return this.f11017a;
    }

    public final float b() {
        return this.f11018b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f11017a == kVar.f11017a && this.f11018b == kVar.f11018b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f11017a) * 31) + Float.floatToIntBits(this.f11018b);
    }

    public final String toString() {
        return "(" + this.f11017a + ',' + this.f11018b + ')';
    }

    public static void a(k[] kVarArr) {
        k kVar;
        k kVar2;
        k kVar3;
        float a2 = a(kVarArr[0], kVarArr[1]);
        float a3 = a(kVarArr[1], kVarArr[2]);
        float a4 = a(kVarArr[0], kVarArr[2]);
        if (a3 >= a2 && a3 >= a4) {
            kVar3 = kVarArr[0];
            kVar2 = kVarArr[1];
            kVar = kVarArr[2];
        } else if (a4 < a3 || a4 < a2) {
            kVar3 = kVarArr[2];
            kVar2 = kVarArr[0];
            kVar = kVarArr[1];
        } else {
            kVar3 = kVarArr[1];
            kVar2 = kVarArr[0];
            kVar = kVarArr[2];
        }
        if (a(kVar2, kVar3, kVar) < 0.0f) {
            kVar = kVar2;
            kVar2 = kVar;
        }
        kVarArr[0] = kVar2;
        kVarArr[1] = kVar3;
        kVarArr[2] = kVar;
    }

    public static float a(k kVar, k kVar2) {
        return a.a(kVar.f11017a, kVar.f11018b, kVar2.f11017a, kVar2.f11018b);
    }

    public static float a(k kVar, k kVar2, k kVar3) {
        float f2 = kVar2.f11017a;
        float f3 = kVar2.f11018b;
        return ((kVar3.f11017a - f2) * (kVar.f11018b - f3)) - ((kVar3.f11018b - f3) * (kVar.f11017a - f2));
    }
}

package p063c.p118i.p195d.p199u;

import p063c.p118i.p195d.C2922j;

/* renamed from: c.i.d.u.i */
/* loaded from: classes.dex */
public abstract class AbstractC2947i {

    /* renamed from: a */
    private static AbstractC2947i f12525a = new C2944f();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m14079a(C2940b c2940b, float[] fArr) {
        int mo10197j = c2940b.mo10197j();
        int mo10193g = c2940b.mo10193g();
        boolean z = true;
        for (int i = 0; i < fArr.length && z; i += 2) {
            int i2 = (int) fArr[i];
            int i3 = i + 1;
            int i4 = (int) fArr[i3];
            if (i2 < -1 || i2 > mo10197j || i4 < -1 || i4 > mo10193g) {
                throw C2922j.m13963a();
            }
            if (i2 == -1) {
                fArr[i] = 0.0f;
            } else if (i2 == mo10197j) {
                fArr[i] = mo10197j - 1;
            } else {
                z = false;
                if (i4 != -1) {
                    fArr[i3] = 0.0f;
                } else if (i4 == mo10193g) {
                    fArr[i3] = mo10193g - 1;
                }
                z = true;
            }
            z = true;
            if (i4 != -1) {
            }
            z = true;
        }
        boolean z2 = true;
        for (int length = fArr.length - 2; length >= 0 && z2; length -= 2) {
            int i5 = (int) fArr[length];
            int i6 = length + 1;
            int i7 = (int) fArr[i6];
            if (i5 < -1 || i5 > mo10197j || i7 < -1 || i7 > mo10193g) {
                throw C2922j.m13963a();
            }
            if (i5 == -1) {
                fArr[length] = 0.0f;
            } else if (i5 == mo10197j) {
                fArr[length] = mo10197j - 1;
            } else {
                z2 = false;
                if (i7 != -1) {
                    fArr[i6] = 0.0f;
                } else if (i7 == mo10193g) {
                    fArr[i6] = mo10193g - 1;
                }
                z2 = true;
            }
            z2 = true;
            if (i7 != -1) {
            }
            z2 = true;
        }
    }

    /* renamed from: b */
    public static AbstractC2947i m14080b() {
        return f12525a;
    }

    /* renamed from: c */
    public abstract C2940b mo10222c(C2940b c2940b, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16);

    /* renamed from: d */
    public abstract C2940b mo10223d(C2940b c2940b, int i, int i2, C2949k c2949k);
}

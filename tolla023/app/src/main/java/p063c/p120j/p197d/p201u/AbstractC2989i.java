package p063c.p120j.p197d.p201u;

import p063c.p120j.p197d.C2964j;

/* renamed from: c.j.d.u.i */
/* loaded from: classes.dex */
public abstract class AbstractC2989i {

    /* renamed from: a */
    private static AbstractC2989i f12559a = new C2986f();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m16648a(C2982b c2982b, float[] fArr) {
        int m16676j = c2982b.m16676j();
        int m16679g = c2982b.m16679g();
        boolean z = true;
        for (int i = 0; i < fArr.length && z; i += 2) {
            int i2 = (int) fArr[i];
            int i3 = i + 1;
            int i4 = (int) fArr[i3];
            if (i2 < -1 || i2 > m16676j || i4 < -1 || i4 > m16679g) {
                throw C2964j.m16756a();
            }
            if (i2 == -1) {
                fArr[i] = 0.0f;
            } else if (i2 == m16676j) {
                fArr[i] = m16676j - 1;
            } else {
                z = false;
                if (i4 != -1) {
                    fArr[i3] = 0.0f;
                } else if (i4 == m16679g) {
                    fArr[i3] = m16679g - 1;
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
            if (i5 < -1 || i5 > m16676j || i7 < -1 || i7 > m16679g) {
                throw C2964j.m16756a();
            }
            if (i5 == -1) {
                fArr[length] = 0.0f;
            } else if (i5 == m16676j) {
                fArr[length] = m16676j - 1;
            } else {
                z2 = false;
                if (i7 != -1) {
                    fArr[i6] = 0.0f;
                } else if (i7 == m16679g) {
                    fArr[i6] = m16679g - 1;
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
    public static AbstractC2989i m16647b() {
        return f12559a;
    }

    /* renamed from: c */
    public abstract C2982b mo16646c(C2982b c2982b, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16);

    /* renamed from: d */
    public abstract C2982b mo16645d(C2982b c2982b, int i, int i2, C2991k c2991k);
}

package p421f.p424c0;

import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.o */
/* loaded from: classes2.dex */
public class C7121o extends C7120n {
    /* renamed from: i */
    public static Integer m2149i(String str) {
        C7261l.m1863e(str, "$this$toIntOrNull");
        return m2148j(str, 10);
    }

    /* renamed from: j */
    public static final Integer m2148j(String str, int i) {
        boolean z;
        int i2;
        C7261l.m1863e(str, "$this$toIntOrNull");
        C7104b.m2202a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        int i4 = -2147483647;
        int i5 = 1;
        if (C7261l.m1861g(charAt, 48) >= 0) {
            z = false;
            i5 = 0;
        } else if (length == 1) {
            return null;
        } else {
            if (charAt == '-') {
                i4 = Integer.MIN_VALUE;
                z = true;
            } else if (charAt != '+') {
                return null;
            } else {
                z = false;
            }
        }
        int i6 = -59652323;
        while (i5 < length) {
            int m2201b = C7104b.m2201b(str.charAt(i5), i);
            if (m2201b < 0) {
                return null;
            }
            if ((i3 < i6 && (i6 != -59652323 || i3 < (i6 = i4 / i))) || (i2 = i3 * i) < i4 + m2201b) {
                return null;
            }
            i3 = i2 - m2201b;
            i5++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }
}

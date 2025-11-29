package p426f.p429c0;

import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.o */
/* loaded from: classes2.dex */
public class C7463o extends C7462n {
    /* renamed from: i */
    public static Integer m2276i(String str) {
        C7603l.m1980e(str, "$this$toIntOrNull");
        return m2275j(str, 10);
    }

    /* renamed from: j */
    public static final Integer m2275j(String str, int i) {
        boolean z;
        int i2;
        C7603l.m1980e(str, "$this$toIntOrNull");
        C7446b.m2331a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        int i4 = -2147483647;
        int i5 = 1;
        if (C7603l.m1978g(charAt, 48) >= 0) {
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
            int m2330b = C7446b.m2330b(str.charAt(i5), i);
            if (m2330b < 0) {
                return null;
            }
            if ((i3 < i6 && (i6 != -59652323 || i3 < (i6 = i4 / i))) || (i2 = i3 * i) < i4 + m2330b) {
                return null;
            }
            i3 = i2 - m2330b;
            i5++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }
}

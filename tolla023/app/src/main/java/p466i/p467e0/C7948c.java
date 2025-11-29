package p466i.p467e0;

import p426f.p440x.p442c.C7603l;
import p466i.C7976z;

/* renamed from: i.e0.c */
/* loaded from: classes2.dex */
public final class C7948c {
    /* renamed from: a */
    public static final int m691a(int[] iArr, int i, int i2, int i3) {
        C7603l.m1980e(iArr, "$this$binarySearch");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else if (i6 <= i) {
                return i5;
            } else {
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    /* renamed from: b */
    public static final int m690b(C7976z c7976z, int i) {
        C7603l.m1980e(c7976z, "$this$segment");
        int m691a = m691a(c7976z.m518x(), i + 1, 0, c7976z.m517y().length);
        return m691a >= 0 ? m691a : ~m691a;
    }
}

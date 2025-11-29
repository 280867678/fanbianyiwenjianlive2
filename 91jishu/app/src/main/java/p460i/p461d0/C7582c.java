package p460i.p461d0;

import p421f.p435x.p437c.C7261l;
import p460i.C7609y;

/* renamed from: i.d0.c */
/* loaded from: classes2.dex */
public final class C7582c {
    /* renamed from: a */
    public static final int m645a(int[] iArr, int i, int i2, int i3) {
        C7261l.m1863e(iArr, "$this$binarySearch");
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
    public static final int m644b(C7609y c7609y, int i) {
        C7261l.m1863e(c7609y, "$this$segment");
        int m645a = m645a(c7609y.m488x(), i + 1, 0, c7609y.m487y().length);
        return m645a >= 0 ? m645a : ~m645a;
    }
}

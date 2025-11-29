package p462i.p463d0;

import p423f.p437x.p439c.C7234l;
import p462i.C7582y;

/* renamed from: i.d0.c */
/* loaded from: classes2.dex */
public final class C7555c {
    /* renamed from: a */
    public static final int m32049a(int[] iArr, int i, int i2, int i3) {
        C7234l.m30617e(iArr, "$this$binarySearch");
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
    public static final int m32050b(C7582y c7582y, int i) {
        C7234l.m30617e(c7582y, "$this$segment");
        int m32049a = m32049a(c7582y.mo26122x(), i + 1, 0, c7582y.mo26123y().length);
        return m32049a >= 0 ? m32049a : ~m32049a;
    }
}

package com;

/* compiled from: ۖۢۢۢۖۖۢۢۖۢۖۢۢۖۖۖۢۢۖۢۖۖۢۢۢۢۖۢۖۖ */
/* renamed from: com.gY */
/* loaded from: classes6.dex */
public class C5194gY {

    /* renamed from: a */
    public static final int[] f15448a = new int[0];

    /* renamed from: b */
    public static final Object[] f15449b = new Object[0];

    /* renamed from: a */
    public static int m52369a(int i) {
        int i2 = i * 4;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        return i2 / 4;
    }

    /* renamed from: a */
    public static int m52367a(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else if (i6 <= i2) {
                return i5;
            } else {
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }

    /* renamed from: a */
    public static boolean m52368a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}

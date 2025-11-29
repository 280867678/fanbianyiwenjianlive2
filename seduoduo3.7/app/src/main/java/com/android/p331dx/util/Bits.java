package com.android.p331dx.util;

/* renamed from: com.android.dx.util.Bits */
/* loaded from: classes.dex */
public final class Bits {
    /* renamed from: a */
    public static int[] m33373a(int i) {
        return new int[(i + 31) >> 5];
    }

    /* renamed from: b */
    public static int m33366b(int[] iArr) {
        return iArr.length * 32;
    }

    /* renamed from: c */
    public static boolean m33363c(int[] iArr, int i) {
        return (iArr[i >> 5] & (1 << (i & 31))) != 0;
    }

    /* renamed from: d */
    public static void m33362d(int[] iArr, int i) {
        int i2 = i >> 5;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    /* renamed from: a */
    public static void m33368a(int[] iArr, int i, boolean z) {
        int i2 = i >> 5;
        int i3 = 1 << (i & 31);
        if (z) {
            iArr[i2] = i3 | iArr[i2];
            return;
        }
        iArr[i2] = (~i3) & iArr[i2];
    }

    /* renamed from: b */
    public static int m33365b(int[] iArr, int i) {
        int a;
        int length = iArr.length;
        int i2 = i & 31;
        for (int i3 = i >> 5; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i4 != 0 && (a = m33372a(i4, i2)) >= 0) {
                return (i3 << 5) + a;
            }
            i2 = 0;
        }
        return -1;
    }

    /* renamed from: c */
    public static boolean m33364c(int[] iArr) {
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static void m33370a(int[] iArr, int i) {
        int i2 = i >> 5;
        iArr[i2] = (~(1 << (i & 31))) & iArr[i2];
    }

    /* renamed from: a */
    public static int m33371a(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += Integer.bitCount(i2);
        }
        return i;
    }

    /* renamed from: a */
    public static boolean m33369a(int[] iArr, int i, int i2) {
        int b = m33365b(iArr, i);
        return b >= 0 && b < i2;
    }

    /* renamed from: a */
    public static int m33372a(int i, int i2) {
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i & (~((1 << i2) - 1)));
        if (numberOfTrailingZeros == 32) {
            return -1;
        }
        return numberOfTrailingZeros;
    }

    /* renamed from: a */
    public static void m33367a(int[] iArr, int[] iArr2) {
        for (int i = 0; i < iArr2.length; i++) {
            iArr[i] = iArr[i] | iArr2[i];
        }
    }
}

package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class UnsignedInts {

    /* loaded from: classes2.dex */
    enum LexicographicalComparator implements Comparator<int[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(int[] iArr, int[] iArr2) {
            int min = Math.min(iArr.length, iArr2.length);
            for (int i = 0; i < min; i++) {
                if (iArr[i] != iArr2[i]) {
                    return UnsignedInts.m17075a(iArr[i], iArr2[i]);
                }
            }
            return iArr.length - iArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }
    }

    /* renamed from: a */
    public static int m17076a(int i) {
        return i ^ Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public static int m17075a(int i, int i2) {
        return Ints.m17130a(m17076a(i), m17076a(i2));
    }

    /* renamed from: b */
    public static long m17074b(int i) {
        return i & 4294967295L;
    }

    /* renamed from: b */
    public static String m17073b(int i, int i2) {
        return Long.toString(i & 4294967295L, i2);
    }
}

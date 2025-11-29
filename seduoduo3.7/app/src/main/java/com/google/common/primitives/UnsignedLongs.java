package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.math.BigInteger;
import java.util.Comparator;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class UnsignedLongs {

    /* loaded from: classes2.dex */
    enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        /* renamed from: a */
        public int compare(long[] jArr, long[] jArr2) {
            int min = Math.min(jArr.length, jArr2.length);
            for (int i = 0; i < min; i++) {
                if (jArr[i] != jArr2[i]) {
                    return UnsignedLongs.m17068a(jArr[i], jArr2[i]);
                }
            }
            return jArr.length - jArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }
    }

    /* loaded from: classes2.dex */
    private static final class ParseOverflowDetection {

        /* renamed from: a */
        public static final long[] f26313a = new long[37];

        /* renamed from: b */
        public static final int[] f26314b = new int[37];

        /* renamed from: c */
        public static final int[] f26315c = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i = 2; i <= 36; i++) {
                long j = i;
                f26313a[i] = UnsignedLongs.m17066b(-1L, j);
                f26314b[i] = (int) UnsignedLongs.m17065c(-1L, j);
                f26315c[i] = bigInteger.toString(i).length() - 1;
            }
        }
    }

    /* renamed from: a */
    public static int m17068a(long j, long j2) {
        return Longs.m17113a(m17070a(j), m17070a(j2));
    }

    /* renamed from: a */
    public static long m17070a(long j) {
        return j ^ Long.MIN_VALUE;
    }

    /* renamed from: b */
    public static long m17066b(long j, long j2) {
        if (j2 < 0) {
            return m17068a(j, j2) < 0 ? 0L : 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (m17068a(j - (j3 * j2), j2) < 0) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: c */
    public static long m17065c(long j, long j2) {
        if (j2 < 0) {
            return m17068a(j, j2) < 0 ? j : j - j2;
        }
        if (j >= 0) {
            return j % j2;
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (m17068a(j3, j2) < 0) {
            j2 = 0;
        }
        return j3 - j2;
    }

    /* renamed from: a */
    public static String m17069a(long j, int i) {
        long j2;
        Preconditions.m19029a(i >= 2 && i <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i);
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i2 == 0) {
            return "0";
        }
        if (i2 > 0) {
            return Long.toString(j, i);
        }
        char[] cArr = new char[64];
        int length = cArr.length;
        int i3 = i - 1;
        if ((i & i3) == 0) {
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                length--;
                cArr[length] = Character.forDigit(((int) j) & i3, i);
                j >>>= numberOfTrailingZeros;
            } while (j != 0);
        } else {
            if ((i & 1) == 0) {
                j2 = (j >>> 1) / (i >>> 1);
            } else {
                j2 = m17066b(j, i);
            }
            long j3 = i;
            length--;
            cArr[length] = Character.forDigit((int) (j - (j2 * j3)), i);
            while (j2 > 0) {
                length--;
                cArr[length] = Character.forDigit((int) (j2 % j3), i);
                j2 /= j3;
            }
        }
        return new String(cArr, length, cArr.length - length);
    }

    /* renamed from: b */
    public static String m17067b(long j) {
        return m17069a(j, 10);
    }
}

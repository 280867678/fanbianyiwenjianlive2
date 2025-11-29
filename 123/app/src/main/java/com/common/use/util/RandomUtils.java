package com.common.use.util;

import java.util.Random;

/* loaded from: classes6.dex */
public class RandomUtils {
    public static byte[] nextBytes(int i) {
        byte[] bArr = new byte[i];
        new Random().nextBytes(bArr);
        return bArr;
    }

    public static int nextInt(int i, int i2) {
        return i == i2 ? i : i + new Random().nextInt(i2 - i);
    }

    public static long nextLong(long j, long j2) {
        return j == j2 ? j : (long) nextDouble(j, j2);
    }

    public static double nextDouble(double d, double d2) {
        return d == d2 ? d : d + ((d2 - d) * new Random().nextDouble());
    }

    public static float nextFloat(float f, float f2) {
        return f == f2 ? f : f + ((f2 - f) * new Random().nextFloat());
    }
}

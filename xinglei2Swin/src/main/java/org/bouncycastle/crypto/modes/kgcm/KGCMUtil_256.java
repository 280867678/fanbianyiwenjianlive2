package org.bouncycastle.crypto.modes.kgcm;

import org.bouncycastle.math.raw.Interleave;

public class KGCMUtil_256 {
    public static final int SIZE = 4;

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void copy(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static boolean equal(long[] jArr, long[] jArr2) {
        return ((jArr2[3] ^ jArr[3]) | ((((jArr[0] ^ jArr2[0]) | 0) | (jArr[1] ^ jArr2[1])) | (jArr[2] ^ jArr2[2]))) == 0;
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long j;
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr2[0];
        long j7 = jArr2[1];
        long j8 = jArr2[2];
        long j9 = jArr2[3];
        long j10 = 0;
        long j11 = j3;
        long j12 = 0;
        long j13 = j12;
        long j14 = j13;
        long j15 = j14;
        j3 = j2;
        int i = 0;
        while (i < 64) {
            j = -(j3 & 1);
            j3 >>>= 1;
            j10 ^= j6 & j;
            j12 ^= j7 & j;
            j13 ^= j8 & j;
            long j16 = -(j11 & 1);
            j11 >>>= 1;
            j12 ^= j6 & j16;
            j13 ^= j7 & j16;
            j14 = (j14 ^ (j9 & j)) ^ (j8 & j16);
            j15 ^= j9 & j16;
            j16 = j9 >> 63;
            j9 = (j9 << 1) | (j8 >>> 63);
            j8 = (j8 << 1) | (j7 >>> 63);
            j7 = (j6 >>> 63) | (j7 << 1);
            j6 = (j6 << 1) ^ (j16 & 1061);
            i++;
            j5 = j5;
            j4 = j4;
        }
        long j17 = j4;
        long j18 = j5;
        j = ((j9 ^ (j9 << 2)) ^ (j9 << 5)) ^ (j9 << 10);
        long j19 = j8;
        long j20 = j7;
        long j21 = (((j9 >>> 62) ^ j6) ^ (j9 >>> 59)) ^ (j9 >>> 54);
        for (int i2 = 0; i2 < 64; i2++) {
            long j22 = -(j17 & 1);
            j17 >>>= 1;
            j10 ^= j & j22;
            j12 ^= j21 & j22;
            long j23 = -(j18 & 1);
            j18 >>>= 1;
            j12 ^= j & j23;
            j13 = (j13 ^ (j20 & j22)) ^ (j21 & j23);
            j14 = (j14 ^ (j19 & j22)) ^ (j20 & j23);
            j15 ^= j19 & j23;
            j23 = j19 >> 63;
            j19 = (j19 << 1) | (j20 >>> 63);
            j20 = (j21 >>> 63) | (j20 << 1);
            j21 = (j >>> 63) | (j21 << 1);
            j = (j << 1) ^ (j23 & 1061);
        }
        j3 = j12 ^ (((j15 >>> 62) ^ (j15 >>> 59)) ^ (j15 >>> 54));
        jArr3[0] = j10 ^ (((j15 ^ (j15 << 2)) ^ (j15 << 5)) ^ (j15 << 10));
        jArr3[1] = j3;
        jArr3[2] = j13;
        jArr3[3] = j14;
    }

    public static void multiplyX(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = ((j4 >> 63) & 1061) ^ (j << 1);
        jArr2[1] = (j >>> 63) | (j2 << 1);
        jArr2[2] = (j3 << 1) | (j2 >>> 63);
        jArr2[3] = (j4 << 1) | (j3 >>> 63);
    }

    public static void multiplyX8(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = j4 >>> 56;
        jArr2[0] = ((((j << 8) ^ j5) ^ (j5 << 2)) ^ (j5 << 5)) ^ (j5 << 10);
        jArr2[1] = (j >>> 56) | (j2 << 8);
        jArr2[2] = (j3 << 8) | (j2 >>> 56);
        jArr2[3] = (j4 << 8) | (j3 >>> 56);
    }

    public static void one(long[] jArr) {
        jArr[0] = 1;
        jArr[1] = 0;
        jArr[2] = 0;
        jArr[3] = 0;
    }

    public static void square(long[] jArr, long[] jArr2) {
        int i = 8;
        long[] jArr3 = new long[8];
        for (int i2 = 0; i2 < 4; i2++) {
            Interleave.expand64To128(jArr[i2], jArr3, i2 << 1);
        }
        while (true) {
            i--;
            if (i >= 4) {
                long j = jArr3[i];
                int i3 = i - 4;
                jArr3[i3] = jArr3[i3] ^ ((((j << 2) ^ j) ^ (j << 5)) ^ (j << 10));
                i3++;
                jArr3[i3] = ((j >>> 54) ^ ((j >>> 62) ^ (j >>> 59))) ^ jArr3[i3];
            } else {
                copy(jArr3, jArr2);
                return;
            }
        }
    }

    public static void x(long[] jArr) {
        jArr[0] = 2;
        jArr[1] = 0;
        jArr[2] = 0;
        jArr[3] = 0;
    }

    public static void zero(long[] jArr) {
        jArr[0] = 0;
        jArr[1] = 0;
        jArr[2] = 0;
        jArr[3] = 0;
    }
}

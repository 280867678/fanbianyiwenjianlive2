package org.bouncycastle.crypto.modes.kgcm;

import org.bouncycastle.math.raw.Interleave;

public class KGCMUtil_512 {
    public static final int SIZE = 8;

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void copy(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
        jArr2[5] = jArr[5];
        jArr2[6] = jArr[6];
        jArr2[7] = jArr[7];
    }

    public static boolean equal(long[] jArr, long[] jArr2) {
        return ((jArr2[7] ^ jArr[7]) | ((((((((jArr[0] ^ jArr2[0]) | 0) | (jArr[1] ^ jArr2[1])) | (jArr[2] ^ jArr2[2])) | (jArr[3] ^ jArr2[3])) | (jArr[4] ^ jArr2[4])) | (jArr[5] ^ jArr2[5])) | (jArr[6] ^ jArr2[6]))) == 0;
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long j;
        long j2 = jArr2[0];
        long j3 = jArr2[1];
        long j4 = 2;
        long j5 = jArr2[2];
        long j6 = jArr2[3];
        long j7 = jArr2[4];
        long j8 = jArr2[5];
        long j9 = 0;
        long j10 = j2;
        long j11 = j3;
        long j12 = j5;
        long j13 = j6;
        long j14 = j7;
        long j15 = j8;
        long j16 = jArr2[6];
        long j17 = jArr2[7];
        j3 = 0;
        j5 = j3;
        j6 = j5;
        j7 = j6;
        j8 = j7;
        long j18 = j8;
        long j19 = j18;
        long j20 = j19;
        int i = 0;
        while (i < 8) {
            long j21 = jArr[i];
            long j22 = jArr[i + 1];
            long j23 = j21;
            j21 = j18;
            j18 = j8;
            j8 = j7;
            j7 = j6;
            j6 = j5;
            j5 = j3;
            int i2 = 0;
            while (i2 < 64) {
                j = -(j23 & 1);
                j23 >>>= 1;
                j9 ^= j10 & j;
                long j24 = -(j22 & 1);
                j22 >>>= 1;
                j6 = (j6 ^ (j11 & j)) ^ (j10 & j24);
                j7 = (j7 ^ (j12 & j)) ^ (j11 & j24);
                j8 = (j8 ^ (j13 & j)) ^ (j12 & j24);
                j18 = (j18 ^ (j14 & j)) ^ (j13 & j24);
                j21 = (j21 ^ (j15 & j)) ^ (j14 & j24);
                j19 = (j19 ^ (j16 & j)) ^ (j15 & j24);
                j20 = (j20 ^ (j17 & j)) ^ (j16 & j24);
                j5 ^= j17 & j24;
                j24 = j17 >> 63;
                j17 = (j17 << 1) | (j16 >>> 63);
                j16 = (j16 << 1) | (j15 >>> 63);
                j15 = (j15 << 1) | (j14 >>> 63);
                j14 = (j14 << 1) | (j13 >>> 63);
                j13 = (j13 << 1) | (j12 >>> 63);
                j12 = (j12 << 1) | (j11 >>> 63);
                j11 = (j11 << 1) | (j10 >>> 63);
                j10 = (j10 << 1) ^ (j24 & 293);
                i2++;
                i = i;
            }
            long j25 = j5;
            j = ((j10 ^ (j17 >>> 62)) ^ (j17 >>> 59)) ^ (j17 >>> 56);
            j4 = 2;
            j10 = ((j17 ^ (j17 << 2)) ^ (j17 << 5)) ^ (j17 << 8);
            j5 = j6;
            j6 = j7;
            j7 = j8;
            j8 = j18;
            j17 = j16;
            j18 = j21;
            j3 = j25;
            j16 = j15;
            j15 = j14;
            j14 = j13;
            j13 = j12;
            j12 = j11;
            j11 = j;
            i += 2;
        }
        j = j9 ^ ((((j3 << j4) ^ j3) ^ (j3 << 5)) ^ (j3 << 8));
        j3 = (((j3 >>> 62) ^ (j3 >>> 59)) ^ (j3 >>> 56)) ^ j5;
        jArr3[0] = j;
        jArr3[1] = j3;
        jArr3[2] = j6;
        jArr3[3] = j7;
        jArr3[4] = j8;
        jArr3[5] = j18;
        jArr3[6] = j19;
        jArr3[7] = j20;
    }

    public static void multiplyX(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        jArr2[0] = (j << 1) ^ ((j8 >> 63) & 293);
        jArr2[1] = (j2 << 1) | (j >>> 63);
        jArr2[2] = (j3 << 1) | (j2 >>> 63);
        jArr2[3] = (j4 << 1) | (j3 >>> 63);
        jArr2[4] = (j5 << 1) | (j4 >>> 63);
        jArr2[5] = (j6 << 1) | (j5 >>> 63);
        jArr2[6] = (j7 << 1) | (j6 >>> 63);
        jArr2[7] = (j8 << 1) | (j7 >>> 63);
    }

    public static void multiplyX8(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = j8 >>> 56;
        jArr2[0] = ((((j << 8) ^ j9) ^ (j9 << 2)) ^ (j9 << 5)) ^ (j9 << 8);
        jArr2[1] = (j2 << 8) | (j >>> 56);
        jArr2[2] = (j3 << 8) | (j2 >>> 56);
        jArr2[3] = (j4 << 8) | (j3 >>> 56);
        jArr2[4] = (j5 << 8) | (j4 >>> 56);
        jArr2[5] = (j6 << 8) | (j5 >>> 56);
        jArr2[6] = (j7 << 8) | (j6 >>> 56);
        jArr2[7] = (j8 << 8) | (j7 >>> 56);
    }

    public static void one(long[] jArr) {
        jArr[0] = 1;
        jArr[1] = 0;
        jArr[2] = 0;
        jArr[3] = 0;
        jArr[4] = 0;
        jArr[5] = 0;
        jArr[6] = 0;
        jArr[7] = 0;
    }

    public static void square(long[] jArr, long[] jArr2) {
        int i = 16;
        long[] jArr3 = new long[16];
        for (int i2 = 0; i2 < 8; i2++) {
            Interleave.expand64To128(jArr[i2], jArr3, i2 << 1);
        }
        while (true) {
            i--;
            if (i >= 8) {
                long j = jArr3[i];
                int i3 = i - 8;
                jArr3[i3] = jArr3[i3] ^ ((((j << 2) ^ j) ^ (j << 5)) ^ (j << 8));
                i3++;
                jArr3[i3] = ((j >>> 56) ^ ((j >>> 62) ^ (j >>> 59))) ^ jArr3[i3];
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
        jArr[4] = 0;
        jArr[5] = 0;
        jArr[6] = 0;
        jArr[7] = 0;
    }

    public static void zero(long[] jArr) {
        jArr[0] = 0;
        jArr[1] = 0;
        jArr[2] = 0;
        jArr[3] = 0;
        jArr[4] = 0;
        jArr[5] = 0;
        jArr[6] = 0;
        jArr[7] = 0;
    }
}

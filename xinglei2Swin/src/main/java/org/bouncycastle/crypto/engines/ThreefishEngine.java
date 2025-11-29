package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.TweakableBlockCipherParameters;

public class ThreefishEngine implements BlockCipher {
    public static final int BLOCKSIZE_1024 = 1024;
    public static final int BLOCKSIZE_256 = 256;
    public static final int BLOCKSIZE_512 = 512;
    private static final long C_240 = 2004413935125273122L;
    private static final int MAX_ROUNDS = 80;
    private static int[] MOD17 = null;
    private static int[] MOD3 = null;
    private static int[] MOD5 = null;
    private static int[] MOD9 = new int[80];
    private static final int ROUNDS_1024 = 80;
    private static final int ROUNDS_256 = 72;
    private static final int ROUNDS_512 = 72;
    private static final int TWEAK_SIZE_BYTES = 16;
    private static final int TWEAK_SIZE_WORDS = 2;
    private int blocksizeBytes;
    private int blocksizeWords;
    private ThreefishCipher cipher;
    private long[] currentBlock;
    private boolean forEncryption;
    private long[] kw;
    private long[] t = new long[5];

    private static abstract class ThreefishCipher {
        protected final long[] kw;
        protected final long[] t;

        protected ThreefishCipher(long[] jArr, long[] jArr2) {
            this.kw = jArr;
            this.t = jArr2;
        }

        abstract void decryptBlock(long[] jArr, long[] jArr2);

        abstract void encryptBlock(long[] jArr, long[] jArr2);
    }

    private static final class Threefish1024Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0 = 24;
        private static final int ROTATION_0_1 = 13;
        private static final int ROTATION_0_2 = 8;
        private static final int ROTATION_0_3 = 47;
        private static final int ROTATION_0_4 = 8;
        private static final int ROTATION_0_5 = 17;
        private static final int ROTATION_0_6 = 22;
        private static final int ROTATION_0_7 = 37;
        private static final int ROTATION_1_0 = 38;
        private static final int ROTATION_1_1 = 19;
        private static final int ROTATION_1_2 = 10;
        private static final int ROTATION_1_3 = 55;
        private static final int ROTATION_1_4 = 49;
        private static final int ROTATION_1_5 = 18;
        private static final int ROTATION_1_6 = 23;
        private static final int ROTATION_1_7 = 52;
        private static final int ROTATION_2_0 = 33;
        private static final int ROTATION_2_1 = 4;
        private static final int ROTATION_2_2 = 51;
        private static final int ROTATION_2_3 = 13;
        private static final int ROTATION_2_4 = 34;
        private static final int ROTATION_2_5 = 41;
        private static final int ROTATION_2_6 = 59;
        private static final int ROTATION_2_7 = 17;
        private static final int ROTATION_3_0 = 5;
        private static final int ROTATION_3_1 = 20;
        private static final int ROTATION_3_2 = 48;
        private static final int ROTATION_3_3 = 41;
        private static final int ROTATION_3_4 = 47;
        private static final int ROTATION_3_5 = 28;
        private static final int ROTATION_3_6 = 16;
        private static final int ROTATION_3_7 = 25;
        private static final int ROTATION_4_0 = 41;
        private static final int ROTATION_4_1 = 9;
        private static final int ROTATION_4_2 = 37;
        private static final int ROTATION_4_3 = 31;
        private static final int ROTATION_4_4 = 12;
        private static final int ROTATION_4_5 = 47;
        private static final int ROTATION_4_6 = 44;
        private static final int ROTATION_4_7 = 30;
        private static final int ROTATION_5_0 = 16;
        private static final int ROTATION_5_1 = 34;
        private static final int ROTATION_5_2 = 56;
        private static final int ROTATION_5_3 = 51;
        private static final int ROTATION_5_4 = 4;
        private static final int ROTATION_5_5 = 53;
        private static final int ROTATION_5_6 = 42;
        private static final int ROTATION_5_7 = 41;
        private static final int ROTATION_6_0 = 31;
        private static final int ROTATION_6_1 = 44;
        private static final int ROTATION_6_2 = 47;
        private static final int ROTATION_6_3 = 46;
        private static final int ROTATION_6_4 = 19;
        private static final int ROTATION_6_5 = 42;
        private static final int ROTATION_6_6 = 44;
        private static final int ROTATION_6_7 = 25;
        private static final int ROTATION_7_0 = 9;
        private static final int ROTATION_7_1 = 48;
        private static final int ROTATION_7_2 = 35;
        private static final int ROTATION_7_3 = 52;
        private static final int ROTATION_7_4 = 23;
        private static final int ROTATION_7_5 = 31;
        private static final int ROTATION_7_6 = 37;
        private static final int ROTATION_7_7 = 20;

        public Threefish1024Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.t;
            int[] access$300 = ThreefishEngine.MOD17;
            int[] access$100 = ThreefishEngine.MOD3;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long[] jArr5;
                long[] jArr6;
                long j = jArr[0];
                int i = 1;
                long j2 = jArr[1];
                long j3 = jArr[2];
                long j4 = jArr[3];
                long j5 = jArr[4];
                long j6 = jArr[5];
                long j7 = jArr[6];
                long j8 = jArr[7];
                long j9 = jArr[8];
                long j10 = jArr[9];
                long j11 = jArr[10];
                long j12 = jArr[11];
                long j13 = jArr[12];
                long j14 = jArr[13];
                long j15 = jArr[14];
                long j16 = jArr[15];
                long j17 = j15;
                j15 = j14;
                j14 = j13;
                j13 = j12;
                j12 = j11;
                j11 = j10;
                j10 = j9;
                j9 = j8;
                j8 = j7;
                j7 = j6;
                j6 = j5;
                j5 = j4;
                j4 = j3;
                j3 = j2;
                j2 = j;
                int i2 = 19;
                while (i2 >= i) {
                    int i3 = access$300[i2];
                    int i4 = access$100[i2];
                    int i5 = i3 + 1;
                    int i6 = i3 + 2;
                    int i7 = i3 + 3;
                    long j18 = j3 - jArr3[i6];
                    long j19 = j4 - jArr3[i7];
                    int i8 = i3 + 4;
                    long j20 = j5 - jArr3[i8];
                    int i9 = i3 + 5;
                    long j21 = j6 - jArr3[i9];
                    int i10 = i3 + 6;
                    int[] iArr = access$300;
                    int[] iArr2 = access$100;
                    long j22 = j7 - jArr3[i10];
                    int i11 = i3 + 7;
                    int i12 = i8;
                    long j23 = j8 - jArr3[i11];
                    int i13 = i3 + 8;
                    long j24 = j20;
                    int i14 = i3 + 9;
                    j7 = j9 - jArr3[i13];
                    int i15 = i3 + 10;
                    long j25 = j22;
                    j22 = j11 - jArr3[i15];
                    int i16 = i3 + 11;
                    j9 = j10 - jArr3[i14];
                    int i17 = i3 + 12;
                    j11 = j12 - jArr3[i16];
                    j20 = j13 - jArr3[i17];
                    int i18 = i3 + 13;
                    long j26 = j22;
                    int i19 = i3 + 14;
                    int i20 = i4 + 1;
                    j13 = j14 - jArr3[i18];
                    j22 = j15 - (jArr3[i19] + jArr4[i20]);
                    int i21 = i3 + 15;
                    long j27 = j21;
                    j21 = j17 - (jArr3[i21] + jArr4[i4 + 2]);
                    jArr5 = jArr3;
                    long j28 = (long) i2;
                    j15 = j28;
                    int i22 = i2;
                    int i23 = i3;
                    j = j2 - jArr3[i5];
                    jArr6 = jArr4;
                    j28 = ThreefishEngine.xorRotr(j16 - ((jArr3[i3 + 16] + j28) + 1), 9, j);
                    j -= j28;
                    j20 = ThreefishEngine.xorRotr(j20, 48, j19);
                    j19 -= j20;
                    long xorRotr = ThreefishEngine.xorRotr(j22, 35, j23);
                    j23 -= xorRotr;
                    j17 = xorRotr;
                    j14 = j20;
                    j20 = j27;
                    xorRotr = ThreefishEngine.xorRotr(j26, 52, j20);
                    j20 -= xorRotr;
                    j16 = xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(j18, 23, j21);
                    j18 = j21 - xorRotr;
                    long j29 = j28;
                    j28 = j9;
                    j9 = j29;
                    j21 = ThreefishEngine.xorRotr(j25, 31, j28);
                    j25 = j28 - j21;
                    j29 = xorRotr;
                    xorRotr = j11;
                    j11 = j29;
                    j28 = ThreefishEngine.xorRotr(j24, 37, xorRotr);
                    j24 = xorRotr - j28;
                    xorRotr = j7;
                    j7 = j23;
                    j23 = j13;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 20, j23);
                    j23 -= xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 31, j);
                    j -= xorRotr;
                    j21 = ThreefishEngine.xorRotr(j21, 44, j19);
                    j19 -= j21;
                    j28 = ThreefishEngine.xorRotr(j28, 47, j20);
                    j20 -= j28;
                    j13 = j21;
                    j21 = j7;
                    j7 = j28;
                    j28 = ThreefishEngine.xorRotr(j11, 46, j21);
                    j21 -= j28;
                    j11 = j28;
                    j28 = ThreefishEngine.xorRotr(j9, 19, j23);
                    j9 = j23 - j28;
                    j23 = j17;
                    j17 = xorRotr;
                    xorRotr = j18;
                    j23 = ThreefishEngine.xorRotr(j23, 42, xorRotr);
                    j18 = xorRotr - j23;
                    xorRotr = j14;
                    j14 = j28;
                    j28 = j25;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 44, j28);
                    j25 = j28 - xorRotr;
                    j28 = j16;
                    j16 = j20;
                    j20 = j24;
                    j28 = ThreefishEngine.xorRotr(j28, 25, j20);
                    j20 -= j28;
                    j28 = ThreefishEngine.xorRotr(j28, 16, j);
                    j -= j28;
                    j23 = ThreefishEngine.xorRotr(j23, 34, j19);
                    j19 -= j23;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 56, j21);
                    j21 -= xorRotr;
                    j24 = j23;
                    j23 = j16;
                    j29 = xorRotr;
                    xorRotr = j14;
                    j14 = j29;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 51, j23);
                    j23 -= xorRotr;
                    j16 = xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(j17, 4, j20);
                    j17 = j20 - xorRotr;
                    j20 = j7;
                    j7 = j28;
                    j28 = j9;
                    long xorRotr2 = ThreefishEngine.xorRotr(j20, 53, j28);
                    j9 = j28 - xorRotr2;
                    j28 = j13;
                    j13 = xorRotr;
                    xorRotr = j18;
                    j28 = ThreefishEngine.xorRotr(j28, 42, xorRotr);
                    j18 = xorRotr - j28;
                    xorRotr = j11;
                    j11 = j21;
                    j21 = j25;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 41, j21);
                    j21 -= xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 41, j);
                    j -= xorRotr;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 9, j19);
                    j19 -= xorRotr2;
                    j28 = ThreefishEngine.xorRotr(j28, 37, j23);
                    j23 -= j28;
                    j25 = j28;
                    j28 = j11;
                    j11 = j23;
                    j23 = ThreefishEngine.xorRotr(j13, 31, j28);
                    j28 -= j23;
                    j13 = j23;
                    j23 = ThreefishEngine.xorRotr(j7, 12, j21);
                    j21 -= j23;
                    j7 = j23;
                    j23 = j14;
                    j14 = j21;
                    j21 = j17;
                    j23 = ThreefishEngine.xorRotr(j23, 47, j21);
                    j17 = j23;
                    j29 = j21 - j23;
                    j21 = j9;
                    j9 = j29;
                    j23 = ThreefishEngine.xorRotr(j24, 44, j21);
                    j21 -= j23;
                    j24 = j23;
                    j23 = j16;
                    j16 = j21;
                    j21 = j18;
                    j23 = ThreefishEngine.xorRotr(j23, 30, j21);
                    j -= jArr5[i23];
                    j19 -= jArr5[i6];
                    j18 = xorRotr2 - jArr5[i7];
                    xorRotr2 = j11 - jArr5[i12];
                    long j30 = xorRotr - jArr5[i5];
                    j28 -= jArr5[i10];
                    j11 = j25 - jArr5[i9];
                    j13 -= jArr5[i11];
                    j5 = j14 - jArr5[i13];
                    j7 -= jArr5[i14];
                    j6 = j9 - jArr5[i15];
                    xorRotr = j17 - jArr5[i16];
                    j9 = xorRotr2;
                    j8 = j16 - jArr5[i17];
                    xorRotr2 = j24 - (jArr5[i18] + jArr6[i4]);
                    j21 = (j21 - j23) - (jArr5[i19] + jArr6[i20]);
                    j23 = ThreefishEngine.xorRotr(j23 - (jArr5[i21] + j15), 5, j);
                    j -= j23;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 20, j19);
                    j19 -= xorRotr;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 48, j28);
                    j28 -= xorRotr2;
                    j4 = xorRotr;
                    xorRotr = j9;
                    j29 = xorRotr2;
                    xorRotr2 = j7;
                    j7 = j29;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 41, xorRotr);
                    xorRotr -= xorRotr2;
                    j9 = xorRotr2;
                    xorRotr2 = ThreefishEngine.xorRotr(j30, 47, j21);
                    j10 = j21 - xorRotr2;
                    j29 = j23;
                    j23 = j5;
                    j5 = j29;
                    j21 = ThreefishEngine.xorRotr(j11, 28, j23);
                    j11 = j23 - j21;
                    j29 = j28;
                    j28 = j6;
                    j6 = j29;
                    j23 = ThreefishEngine.xorRotr(j18, 16, j28);
                    j12 = j28 - j23;
                    j29 = xorRotr2;
                    xorRotr2 = j8;
                    j8 = j29;
                    j28 = ThreefishEngine.xorRotr(j13, 25, xorRotr2);
                    xorRotr2 -= j28;
                    j28 = ThreefishEngine.xorRotr(j28, 33, j);
                    j -= j28;
                    j21 = ThreefishEngine.xorRotr(j21, 4, j19);
                    j19 -= j21;
                    j23 = ThreefishEngine.xorRotr(j23, 51, xorRotr);
                    xorRotr -= j23;
                    j13 = j21;
                    j21 = j6;
                    j6 = j23;
                    j23 = ThreefishEngine.xorRotr(j8, 13, j21);
                    j21 -= j23;
                    j8 = j23;
                    j23 = ThreefishEngine.xorRotr(j5, 34, xorRotr2);
                    j5 = xorRotr2 - j23;
                    xorRotr2 = j7;
                    j7 = j28;
                    j28 = j10;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 41, j28);
                    j10 = j28 - xorRotr2;
                    j28 = j4;
                    j4 = xorRotr;
                    xorRotr = j11;
                    j28 = ThreefishEngine.xorRotr(j28, 59, xorRotr);
                    j11 = xorRotr - j28;
                    xorRotr = j9;
                    j9 = j23;
                    j23 = j12;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 17, j23);
                    j23 -= xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 38, j);
                    j -= xorRotr;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 19, j19);
                    j19 -= xorRotr2;
                    j28 = ThreefishEngine.xorRotr(j28, 10, j21);
                    j21 -= j28;
                    j12 = xorRotr2;
                    xorRotr2 = j4;
                    j4 = j28;
                    j28 = ThreefishEngine.xorRotr(j9, 55, xorRotr2);
                    xorRotr2 -= j28;
                    j9 = j28;
                    j28 = ThreefishEngine.xorRotr(j7, 49, j23);
                    j7 = j23 - j28;
                    j29 = xorRotr;
                    xorRotr = j5;
                    j5 = j29;
                    j23 = ThreefishEngine.xorRotr(j6, 18, xorRotr);
                    j6 = xorRotr - j23;
                    j29 = j28;
                    j28 = j10;
                    j10 = j29;
                    xorRotr = ThreefishEngine.xorRotr(j13, 23, j28);
                    j13 = j28 - xorRotr;
                    j28 = j8;
                    j8 = j21;
                    j21 = j11;
                    j28 = ThreefishEngine.xorRotr(j28, 52, j21);
                    j21 -= j28;
                    j28 = ThreefishEngine.xorRotr(j28, 24, j);
                    j -= j28;
                    j23 = ThreefishEngine.xorRotr(j23, 13, j19);
                    j19 -= j23;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 8, xorRotr2);
                    xorRotr2 -= xorRotr;
                    j11 = j;
                    long j31 = j8;
                    j8 = j28;
                    j28 = ThreefishEngine.xorRotr(j10, 47, j31);
                    j31 -= j28;
                    j10 = j28;
                    j28 = ThreefishEngine.xorRotr(j5, 8, j21);
                    j21 -= j28;
                    j5 = j28;
                    j28 = j4;
                    j4 = xorRotr;
                    xorRotr = j7;
                    j28 = ThreefishEngine.xorRotr(j28, 17, xorRotr);
                    j7 = j28;
                    j29 = xorRotr - j28;
                    xorRotr = j6;
                    j6 = j29;
                    j15 = ThreefishEngine.xorRotr(j12, 22, xorRotr);
                    j14 = xorRotr - j15;
                    long j32 = j9;
                    j9 = xorRotr2;
                    j22 = j13;
                    j16 = ThreefishEngine.xorRotr(j32, 37, j22);
                    j17 = j22 - j16;
                    j12 = j6;
                    j13 = j7;
                    j6 = j9;
                    j9 = j10;
                    jArr4 = jArr6;
                    access$300 = iArr;
                    access$100 = iArr2;
                    jArr3 = jArr5;
                    j10 = j21;
                    j7 = j4;
                    j2 = j11;
                    i = 1;
                    j4 = j19;
                    j11 = j5;
                    j5 = j23;
                    j3 = j8;
                    j8 = j31;
                    i2 = i22 - 2;
                    Threefish1024Cipher threefish1024Cipher = this;
                }
                jArr5 = jArr3;
                jArr6 = jArr4;
                j3 -= jArr5[1];
                j4 -= jArr5[2];
                j5 -= jArr5[3];
                j6 -= jArr5[4];
                j7 -= jArr5[5];
                j8 -= jArr5[6];
                j9 -= jArr5[7];
                j10 -= jArr5[8];
                j11 -= jArr5[9];
                j12 -= jArr5[10];
                j13 -= jArr5[11];
                j14 -= jArr5[12];
                j15 -= jArr5[13] + jArr6[0];
                j17 -= jArr5[14] + jArr6[1];
                j16 -= jArr5[15];
                jArr2[0] = j2 - jArr5[0];
                jArr2[1] = j3;
                jArr2[2] = j4;
                jArr2[3] = j5;
                jArr2[4] = j6;
                jArr2[5] = j7;
                jArr2[6] = j8;
                jArr2[7] = j9;
                jArr2[8] = j10;
                jArr2[9] = j11;
                jArr2[10] = j12;
                jArr2[11] = j13;
                jArr2[12] = j14;
                jArr2[13] = j15;
                jArr2[14] = j17;
                jArr2[15] = j16;
            } else {
                throw new IllegalArgumentException();
            }
        }

        void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.t;
            int[] access$300 = ThreefishEngine.MOD17;
            int[] access$100 = ThreefishEngine.MOD3;
            if (jArr3.length != 33) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j;
                long j2;
                long j3;
                long j4;
                long j5 = jArr[0];
                long j6 = jArr[1];
                long j7 = jArr[2];
                long j8 = jArr[3];
                long j9 = jArr[4];
                long j10 = jArr[5];
                long j11 = jArr[6];
                long j12 = jArr[7];
                long j13 = jArr[8];
                long j14 = jArr[9];
                long j15 = jArr[10];
                long j16 = jArr[11];
                long j17 = jArr[12];
                long j18 = jArr[13];
                long j19 = jArr[14];
                j11 += jArr3[6];
                j13 += jArr3[8];
                j15 += jArr3[10];
                j17 += jArr3[12];
                j19 += jArr3[14] + jArr4[1];
                long j20 = j8 + jArr3[3];
                long j21 = j12 + jArr3[7];
                long j22 = j14 + jArr3[9];
                long j23 = j16 + jArr3[11];
                long j24 = j18 + (jArr3[13] + jArr4[0]);
                long j25 = jArr[15] + jArr3[15];
                j8 = j7 + jArr3[2];
                j7 = j6 + jArr3[1];
                j6 = j5 + jArr3[0];
                long j26 = j10 + jArr3[5];
                int i = 1;
                long j27 = j9 + jArr3[4];
                while (i < 20) {
                    int i2 = access$300[i];
                    int i3 = access$100[i];
                    j6 += j7;
                    j7 = ThreefishEngine.rotlXor(j7, 24, j6);
                    int[] iArr = access$300;
                    int[] iArr2 = access$100;
                    long j28 = j8 + j20;
                    j20 = ThreefishEngine.rotlXor(j20, 13, j28);
                    long[] jArr5 = jArr3;
                    j = j27 + j26;
                    int[] iArr3 = iArr;
                    j8 = ThreefishEngine.rotlXor(j26, 8, j);
                    int i4 = i2;
                    j2 = j7;
                    j3 = j21;
                    int i5 = i;
                    j5 = j11 + j3;
                    j3 = ThreefishEngine.rotlXor(j3, 47, j5);
                    long j29 = j20;
                    int i6 = i5;
                    j4 = j22;
                    j20 = j13 + j4;
                    int i7 = i6;
                    j4 = ThreefishEngine.rotlXor(j4, 8, j20);
                    j11 = j20;
                    long j30 = j3;
                    j20 = j23;
                    j3 = j15 + j20;
                    j20 = ThreefishEngine.rotlXor(j20, 17, j3);
                    j21 = j;
                    j13 = j3;
                    j3 = j24;
                    j = j17 + j3;
                    j3 = ThreefishEngine.rotlXor(j3, 22, j);
                    j15 = j;
                    j22 = j20;
                    j = j25;
                    j20 = j19 + j;
                    j = ThreefishEngine.rotlXor(j, 37, j20);
                    j6 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 38, j6);
                    j28 += j3;
                    j3 = ThreefishEngine.rotlXor(j3, 19, j28);
                    j5 += j22;
                    j17 = j4;
                    j19 = ThreefishEngine.rotlXor(j22, 10, j5);
                    j4 = j21 + j;
                    j21 = j3;
                    j3 = j13 + j30;
                    j13 = ThreefishEngine.rotlXor(j, 55, j4);
                    j = ThreefishEngine.rotlXor(j30, 49, j3);
                    j30 = j3;
                    j3 = j15 + j29;
                    j15 = j5;
                    j5 = ThreefishEngine.rotlXor(j29, 18, j3);
                    j20 += j8;
                    j29 = j3;
                    j3 = ThreefishEngine.rotlXor(j8, 23, j20);
                    j8 = j20;
                    j20 = j11 + j2;
                    j11 = j5;
                    j5 = ThreefishEngine.rotlXor(j2, 52, j20);
                    j6 += j;
                    j = ThreefishEngine.rotlXor(j, 33, j6);
                    j28 += j3;
                    j3 = ThreefishEngine.rotlXor(j3, 4, j28);
                    j4 += j11;
                    j2 = j;
                    j11 = ThreefishEngine.rotlXor(j11, 51, j4);
                    j = j15 + j5;
                    j15 = j3;
                    j3 = j29 + j13;
                    j29 = ThreefishEngine.rotlXor(j5, 13, j);
                    j5 = ThreefishEngine.rotlXor(j13, 34, j3);
                    j13 = j3;
                    j3 = j8 + j21;
                    j8 = j4;
                    j4 = ThreefishEngine.rotlXor(j21, 41, j3);
                    j20 += j19;
                    j21 = j3;
                    j3 = ThreefishEngine.rotlXor(j19, 59, j20);
                    j19 = j20;
                    j20 = j30 + j17;
                    j30 = j;
                    j = ThreefishEngine.rotlXor(j17, 17, j20);
                    j6 += j5;
                    j5 = ThreefishEngine.rotlXor(j5, 5, j6);
                    j28 += j3;
                    j3 = ThreefishEngine.rotlXor(j3, 20, j28);
                    j17 = j5;
                    j5 = j30 + j4;
                    j30 = ThreefishEngine.rotlXor(j4, 48, j5);
                    j4 = j8 + j;
                    j8 = j3;
                    j3 = j21 + j29;
                    j21 = ThreefishEngine.rotlXor(j, 41, j4);
                    j = ThreefishEngine.rotlXor(j29, 47, j3);
                    j29 = j3;
                    j3 = j19 + j15;
                    j19 = j5;
                    j5 = ThreefishEngine.rotlXor(j15, 28, j3);
                    j20 += j11;
                    j15 = j3;
                    j3 = ThreefishEngine.rotlXor(j11, 16, j20);
                    j11 = j20;
                    j20 = j13 + j2;
                    j13 = j5;
                    j5 = ThreefishEngine.rotlXor(j2, 25, j20);
                    i6 = i4 + 1;
                    j += jArr5[i6];
                    int i8 = i4 + 2;
                    j28 += jArr5[i8];
                    int i9 = i4 + 3;
                    j3 += jArr5[i9];
                    int i10 = i4 + 4;
                    int i11 = i4 + 5;
                    j23 = j4 + jArr5[i10];
                    j4 = j13 + jArr5[i11];
                    int i12 = i4 + 6;
                    j19 += jArr5[i12];
                    int i13 = i4 + 7;
                    int i14 = i4 + 8;
                    j15 += jArr5[i14];
                    int i15 = i4 + 9;
                    j25 = j5 + jArr5[i13];
                    j5 = j21 + jArr5[i15];
                    int i16 = i4 + 10;
                    j11 += jArr5[i16];
                    int i17 = i4 + 11;
                    long j31 = j5;
                    j5 = j8 + jArr5[i17];
                    int i18 = i4 + 12;
                    int i19 = i4 + 13;
                    long j32 = j20 + jArr5[i18];
                    j20 = j30 + (jArr5[i19] + jArr4[i3]);
                    int i20 = i4 + 14;
                    int i21 = i3 + 1;
                    j29 += jArr5[i20] + jArr4[i21];
                    int i22 = i4 + 15;
                    long[] jArr6 = jArr4;
                    long j33 = j20;
                    j20 = (long) i7;
                    long j34 = j20;
                    j20 = j17 + (jArr5[i22] + j20);
                    j6 = (j6 + jArr5[i4]) + j;
                    j = ThreefishEngine.rotlXor(j, 41, j6);
                    j28 += j3;
                    j3 = ThreefishEngine.rotlXor(j3, 9, j28);
                    j17 = j;
                    j = j23 + j4;
                    j23 = ThreefishEngine.rotlXor(j4, 37, j);
                    j4 = j19 + j25;
                    j19 = j3;
                    j25 = ThreefishEngine.rotlXor(j25, 31, j4);
                    j3 = j15 + j31;
                    j15 = j;
                    j = ThreefishEngine.rotlXor(j31, 12, j3);
                    j31 = j3;
                    j3 = j11 + j5;
                    j5 = ThreefishEngine.rotlXor(j5, 47, j3);
                    j11 = j3;
                    j3 = j32 + j33;
                    j32 = j5;
                    j5 = ThreefishEngine.rotlXor(j33, 44, j3);
                    long j35 = j3;
                    j3 = j29 + j20;
                    j20 = ThreefishEngine.rotlXor(j20, 30, j3);
                    j6 += j;
                    j = ThreefishEngine.rotlXor(j, 16, j6);
                    j28 += j5;
                    j5 = ThreefishEngine.rotlXor(j5, 34, j28);
                    j4 += j32;
                    j29 = j;
                    j32 = ThreefishEngine.rotlXor(j32, 56, j4);
                    j = j15 + j20;
                    j15 = j5;
                    j5 = j11 + j25;
                    j11 = ThreefishEngine.rotlXor(j20, 51, j);
                    j20 = ThreefishEngine.rotlXor(j25, 4, j5);
                    j25 = j5;
                    j5 = j35 + j19;
                    j35 = j4;
                    j4 = ThreefishEngine.rotlXor(j19, 53, j5);
                    j3 += j23;
                    j19 = j5;
                    j5 = ThreefishEngine.rotlXor(j23, 42, j3);
                    j23 = j3;
                    j3 = j31 + j17;
                    j31 = j;
                    j = ThreefishEngine.rotlXor(j17, 41, j3);
                    j6 += j20;
                    j20 = ThreefishEngine.rotlXor(j20, 31, j6);
                    j28 += j5;
                    j5 = ThreefishEngine.rotlXor(j5, 44, j28);
                    j17 = j20;
                    j20 = j31 + j4;
                    j31 = ThreefishEngine.rotlXor(j4, 47, j20);
                    j4 = j35 + j;
                    j35 = j5;
                    j5 = j19 + j11;
                    j19 = ThreefishEngine.rotlXor(j, 46, j4);
                    j = ThreefishEngine.rotlXor(j11, 19, j5);
                    j11 = j5;
                    j5 = j23 + j15;
                    j23 = j20;
                    j20 = ThreefishEngine.rotlXor(j15, 42, j5);
                    j3 += j32;
                    j15 = j5;
                    j5 = ThreefishEngine.rotlXor(j32, 44, j3);
                    j32 = j3;
                    j3 = j25 + j29;
                    j25 = j20;
                    j20 = ThreefishEngine.rotlXor(j29, 25, j3);
                    j6 += j;
                    j = ThreefishEngine.rotlXor(j, 9, j6);
                    j28 += j5;
                    j5 = ThreefishEngine.rotlXor(j5, 48, j28);
                    j4 += j25;
                    j29 = j;
                    j25 = ThreefishEngine.rotlXor(j25, 35, j4);
                    j = j23 + j20;
                    j23 = j5;
                    j5 = j15 + j19;
                    j15 = ThreefishEngine.rotlXor(j20, 52, j);
                    j20 = ThreefishEngine.rotlXor(j19, 23, j5);
                    j19 = j5;
                    j5 = j32 + j35;
                    j32 = j4;
                    j4 = ThreefishEngine.rotlXor(j35, 31, j5);
                    j3 += j31;
                    j35 = j5;
                    j5 = ThreefishEngine.rotlXor(j31, 37, j3);
                    j31 = j3;
                    j3 = j11 + j17;
                    j11 = j4;
                    j6 += jArr5[i6];
                    j11 += jArr5[i12];
                    j4 = ThreefishEngine.rotlXor(j17, 20, j3) + jArr5[i14];
                    j22 = j15 + jArr5[i16];
                    j15 = j31 + jArr5[i17];
                    j23 += jArr5[i18];
                    j8 = j25 + (jArr5[i20] + jArr6[i21]);
                    j19 += jArr5[i22] + jArr6[i3 + 2];
                    j25 = j29 + ((jArr5[i4 + 16] + j34) + 1);
                    int i23 = i7 + 2;
                    j27 = j + jArr5[i11];
                    j21 = j4;
                    jArr3 = jArr5;
                    Threefish1024Cipher threefish1024Cipher = this;
                    long j36 = j5 + jArr5[i10];
                    i = i23;
                    j26 = j11;
                    j11 = j32 + jArr5[i13];
                    j13 = j35 + jArr5[i15];
                    jArr4 = jArr6;
                    j17 = j3 + jArr5[i19];
                    j24 = j8;
                    j8 = j28 + jArr5[i9];
                    j7 = j20 + jArr5[i8];
                    j20 = j36;
                    access$100 = iArr2;
                    access$300 = iArr3;
                }
                j18 = j20;
                long j37 = j7;
                j2 = j21;
                j4 = j22;
                j20 = j23;
                j3 = j24;
                j = j25;
                jArr2[0] = j6;
                jArr2[1] = j37;
                jArr2[2] = j8;
                jArr2[3] = j18;
                jArr2[4] = j27;
                jArr2[5] = j26;
                jArr2[6] = j11;
                jArr2[7] = j2;
                jArr2[8] = j13;
                jArr2[9] = j4;
                jArr2[10] = j15;
                jArr2[11] = j20;
                jArr2[12] = j17;
                jArr2[13] = j3;
                jArr2[14] = j19;
                jArr2[15] = j;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    private static final class Threefish256Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0 = 14;
        private static final int ROTATION_0_1 = 16;
        private static final int ROTATION_1_0 = 52;
        private static final int ROTATION_1_1 = 57;
        private static final int ROTATION_2_0 = 23;
        private static final int ROTATION_2_1 = 40;
        private static final int ROTATION_3_0 = 5;
        private static final int ROTATION_3_1 = 37;
        private static final int ROTATION_4_0 = 25;
        private static final int ROTATION_4_1 = 33;
        private static final int ROTATION_5_0 = 46;
        private static final int ROTATION_5_1 = 12;
        private static final int ROTATION_6_0 = 58;
        private static final int ROTATION_6_1 = 22;
        private static final int ROTATION_7_0 = 32;
        private static final int ROTATION_7_1 = 32;

        public Threefish256Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.t;
            int[] access$000 = ThreefishEngine.MOD5;
            int[] access$100 = ThreefishEngine.MOD3;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j = jArr[0];
                int i = 1;
                long j2 = jArr[1];
                long j3 = jArr[2];
                long j4 = jArr[3];
                long j5 = j3;
                j3 = j2;
                j2 = j;
                int i2 = 17;
                while (i2 >= i) {
                    int i3 = access$000[i2];
                    int i4 = access$100[i2];
                    int i5 = i3 + 1;
                    j2 -= jArr3[i5];
                    int i6 = i3 + 2;
                    int i7 = i4 + 1;
                    int i8 = i3 + 3;
                    long j6 = j5 - (jArr3[i8] + jArr4[i4 + 2]);
                    long j7 = j3 - (jArr3[i6] + jArr4[i7]);
                    long j8 = (long) i2;
                    int[] iArr = access$000;
                    int[] iArr2 = access$100;
                    long xorRotr = ThreefishEngine.xorRotr(j4 - ((jArr3[i3 + 4] + j8) + 1), 32, j2);
                    j5 = j2 - xorRotr;
                    long xorRotr2 = ThreefishEngine.xorRotr(j7, 32, j6);
                    j6 -= xorRotr2;
                    long j9 = j5;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 58, j9);
                    j9 -= xorRotr2;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 22, j6);
                    j6 -= xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 46, j9);
                    j9 -= xorRotr;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 12, j6);
                    j6 -= xorRotr2;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 25, j9);
                    j9 -= xorRotr2;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 33, j6);
                    j9 -= jArr3[i3];
                    xorRotr2 -= jArr3[i5] + jArr4[i4];
                    j6 = (j6 - xorRotr) - (jArr3[i6] + jArr4[i7]);
                    xorRotr = ThreefishEngine.xorRotr(xorRotr - (jArr3[i8] + j8), 5, j9);
                    j9 -= xorRotr;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 37, j6);
                    j6 -= xorRotr2;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 23, j9);
                    j9 -= xorRotr2;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 40, j6);
                    j6 -= xorRotr;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 52, j9);
                    j9 -= xorRotr;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 57, j6);
                    j6 -= xorRotr2;
                    xorRotr2 = ThreefishEngine.xorRotr(xorRotr2, 14, j9);
                    long j10 = j9 - xorRotr2;
                    j4 = ThreefishEngine.xorRotr(xorRotr, 16, j6);
                    j5 = j6 - j4;
                    i2 -= 2;
                    j3 = xorRotr2;
                    j2 = j10;
                    access$000 = iArr;
                    access$100 = iArr2;
                    i = 1;
                }
                j3 -= jArr3[1] + jArr4[0];
                j5 -= jArr3[2] + jArr4[1];
                j4 -= jArr3[3];
                jArr2[0] = j2 - jArr3[0];
                jArr2[1] = j3;
                jArr2[2] = j5;
                jArr2[3] = j4;
            } else {
                throw new IllegalArgumentException();
            }
        }

        void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.t;
            int[] access$000 = ThreefishEngine.MOD5;
            int[] access$100 = ThreefishEngine.MOD3;
            if (jArr3.length != 9) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j = jArr[0];
                long j2 = jArr[1];
                long j3 = jArr[2];
                long j4 = jArr[3] + jArr3[3];
                long j5 = j3 + (jArr3[2] + jArr4[1]);
                j3 = j2 + (jArr3[1] + jArr4[0]);
                j2 = j + jArr3[0];
                int i = 1;
                while (i < 18) {
                    int i2 = access$000[i];
                    int i3 = access$100[i];
                    j2 += j3;
                    long rotlXor = ThreefishEngine.rotlXor(j3, 14, j2);
                    long j6 = j5 + j4;
                    j4 = ThreefishEngine.rotlXor(j4, 16, j6);
                    j2 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 52, j2);
                    j6 += rotlXor;
                    j5 = j2;
                    long rotlXor2 = ThreefishEngine.rotlXor(rotlXor, 57, j6);
                    int[] iArr = access$000;
                    int[] iArr2 = access$100;
                    long j7 = j5 + rotlXor2;
                    rotlXor2 = ThreefishEngine.rotlXor(rotlXor2, 23, j7);
                    j6 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 40, j6);
                    j7 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 5, j7);
                    j6 += rotlXor2;
                    int i4 = i2 + 1;
                    rotlXor2 = ThreefishEngine.rotlXor(rotlXor2, 37, j6) + (jArr3[i4] + jArr4[i3]);
                    int i5 = i2 + 2;
                    int i6 = i3 + 1;
                    int i7 = i2 + 3;
                    long j8 = j6 + (jArr3[i5] + jArr4[i6]);
                    long j9 = (long) i;
                    j4 += jArr3[i7] + j9;
                    j7 = (j7 + jArr3[i2]) + rotlXor2;
                    rotlXor2 = ThreefishEngine.rotlXor(rotlXor2, 25, j7);
                    long j10 = j9;
                    j9 = j8 + j4;
                    j4 = ThreefishEngine.rotlXor(j4, 33, j9);
                    j7 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 46, j7);
                    j9 += rotlXor2;
                    rotlXor2 = ThreefishEngine.rotlXor(rotlXor2, 12, j9);
                    j7 += rotlXor2;
                    rotlXor2 = ThreefishEngine.rotlXor(rotlXor2, 58, j7);
                    j9 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 22, j9);
                    j7 += j4;
                    j4 = ThreefishEngine.rotlXor(j4, 32, j7);
                    j9 += rotlXor2;
                    j3 = (jArr3[i5] + jArr4[i6]) + ThreefishEngine.rotlXor(rotlXor2, 32, j9);
                    j5 = j9 + (jArr3[i7] + jArr4[i3 + 2]);
                    j4 += (jArr3[i2 + 4] + j10) + 1;
                    i += 2;
                    j2 = j7 + jArr3[i4];
                    access$000 = iArr;
                    access$100 = iArr2;
                }
                jArr2[0] = j2;
                jArr2[1] = j3;
                jArr2[2] = j5;
                jArr2[3] = j4;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    private static final class Threefish512Cipher extends ThreefishCipher {
        private static final int ROTATION_0_0 = 46;
        private static final int ROTATION_0_1 = 36;
        private static final int ROTATION_0_2 = 19;
        private static final int ROTATION_0_3 = 37;
        private static final int ROTATION_1_0 = 33;
        private static final int ROTATION_1_1 = 27;
        private static final int ROTATION_1_2 = 14;
        private static final int ROTATION_1_3 = 42;
        private static final int ROTATION_2_0 = 17;
        private static final int ROTATION_2_1 = 49;
        private static final int ROTATION_2_2 = 36;
        private static final int ROTATION_2_3 = 39;
        private static final int ROTATION_3_0 = 44;
        private static final int ROTATION_3_1 = 9;
        private static final int ROTATION_3_2 = 54;
        private static final int ROTATION_3_3 = 56;
        private static final int ROTATION_4_0 = 39;
        private static final int ROTATION_4_1 = 30;
        private static final int ROTATION_4_2 = 34;
        private static final int ROTATION_4_3 = 24;
        private static final int ROTATION_5_0 = 13;
        private static final int ROTATION_5_1 = 50;
        private static final int ROTATION_5_2 = 10;
        private static final int ROTATION_5_3 = 17;
        private static final int ROTATION_6_0 = 25;
        private static final int ROTATION_6_1 = 29;
        private static final int ROTATION_6_2 = 39;
        private static final int ROTATION_6_3 = 43;
        private static final int ROTATION_7_0 = 8;
        private static final int ROTATION_7_1 = 35;
        private static final int ROTATION_7_2 = 56;
        private static final int ROTATION_7_3 = 22;

        protected Threefish512Cipher(long[] jArr, long[] jArr2) {
            super(jArr, jArr2);
        }

        public void decryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.t;
            int[] access$200 = ThreefishEngine.MOD9;
            int[] access$100 = ThreefishEngine.MOD3;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long[] jArr5;
                long[] jArr6;
                long j = jArr[0];
                int i = 1;
                long j2 = jArr[1];
                long j3 = jArr[2];
                long j4 = jArr[3];
                long j5 = jArr[4];
                long j6 = jArr[5];
                long j7 = jArr[6];
                long j8 = jArr[7];
                long j9 = j7;
                j7 = j6;
                j6 = j5;
                j5 = j4;
                j4 = j3;
                j3 = j2;
                j2 = j;
                int i2 = 17;
                while (i2 >= i) {
                    int i3 = access$200[i2];
                    int i4 = access$100[i2];
                    int i5 = i3 + 1;
                    int i6 = i3 + 2;
                    int i7 = i3 + 3;
                    long j10 = j4 - jArr3[i7];
                    int i8 = i3 + 4;
                    long j11 = j2 - jArr3[i5];
                    long j12 = j5 - jArr3[i8];
                    int i9 = i3 + 5;
                    long j13 = j3 - jArr3[i6];
                    long j14 = j6 - jArr3[i9];
                    int i10 = i3 + 6;
                    int i11 = i4 + 1;
                    int i12 = i2;
                    long j15 = j7 - (jArr3[i10] + jArr4[i11]);
                    int i13 = i3 + 7;
                    int[] iArr = access$200;
                    int[] iArr2 = access$100;
                    long j16 = j9 - (jArr3[i13] + jArr4[i4 + 2]);
                    long j17 = jArr3[i3 + 8];
                    jArr5 = jArr3;
                    jArr6 = jArr4;
                    long j18 = (long) i12;
                    j7 = j18;
                    long j19 = j8 - ((j17 + j18) + 1);
                    int i14 = i3;
                    long j20 = j12;
                    long xorRotr = ThreefishEngine.xorRotr(j13, 8, j16);
                    j16 -= xorRotr;
                    int i15 = i9;
                    j2 = j11;
                    j19 = ThreefishEngine.xorRotr(j19, 35, j2);
                    j2 -= j19;
                    j15 = ThreefishEngine.xorRotr(j15, 56, j10);
                    j10 -= j15;
                    j9 = j19;
                    j19 = ThreefishEngine.xorRotr(j20, 22, j14);
                    j14 -= j19;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 25, j14);
                    j14 -= xorRotr;
                    j19 = ThreefishEngine.xorRotr(j19, 29, j16);
                    j16 -= j19;
                    j15 = ThreefishEngine.xorRotr(j15, 39, j2);
                    j2 -= j15;
                    j8 = j19;
                    j19 = ThreefishEngine.xorRotr(j9, 43, j10);
                    j10 -= j19;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 13, j10);
                    j10 -= xorRotr;
                    j19 = ThreefishEngine.xorRotr(j19, 50, j14);
                    j14 -= j19;
                    j15 = ThreefishEngine.xorRotr(j15, 10, j16);
                    j16 -= j15;
                    j9 = j19;
                    j19 = ThreefishEngine.xorRotr(j8, 17, j2);
                    j2 -= j19;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 39, j2);
                    j2 -= xorRotr;
                    j19 = ThreefishEngine.xorRotr(j19, 30, j10);
                    j10 -= j19;
                    j15 = ThreefishEngine.xorRotr(j15, 34, j14);
                    j14 -= j15;
                    j8 = j15;
                    j15 = ThreefishEngine.xorRotr(j9, 24, j16);
                    j2 -= jArr5[i14];
                    j10 -= jArr5[i6];
                    j14 -= jArr5[i8];
                    j9 = jArr5[i15] + jArr6[i4];
                    long j21 = j19 - jArr5[i7];
                    j19 = j8 - j9;
                    j16 = (j16 - j15) - (jArr5[i10] + jArr6[i11]);
                    j15 -= jArr5[i13] + j7;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr - jArr5[i5], 44, j16);
                    j16 -= xorRotr;
                    j15 = ThreefishEngine.xorRotr(j15, 9, j2);
                    j2 -= j15;
                    j19 = ThreefishEngine.xorRotr(j19, 54, j10);
                    j4 = j10 - j19;
                    j10 = ThreefishEngine.xorRotr(j21, 56, j14);
                    j14 -= j10;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 17, j14);
                    j14 -= xorRotr;
                    j10 = ThreefishEngine.xorRotr(j10, 49, j16);
                    j16 -= j10;
                    j19 = ThreefishEngine.xorRotr(j19, 36, j2);
                    j2 -= j19;
                    j5 = j16;
                    long j22 = j4;
                    j15 = ThreefishEngine.xorRotr(j15, 39, j22);
                    j22 -= j15;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 33, j22);
                    j22 -= xorRotr;
                    j15 = ThreefishEngine.xorRotr(j15, 27, j14);
                    j14 -= j15;
                    j4 = j15;
                    j15 = j5;
                    j19 = ThreefishEngine.xorRotr(j19, 14, j15);
                    j15 -= j19;
                    long xorRotr2 = ThreefishEngine.xorRotr(j10, 42, j2);
                    j2 -= xorRotr2;
                    xorRotr = ThreefishEngine.xorRotr(xorRotr, 46, j2);
                    j2 -= xorRotr;
                    j5 = ThreefishEngine.xorRotr(xorRotr2, 36, j22);
                    j22 -= j5;
                    j7 = ThreefishEngine.xorRotr(j19, 19, j14);
                    j6 = j14 - j7;
                    j8 = ThreefishEngine.xorRotr(j4, 37, j15);
                    j9 = j15 - j8;
                    i2 = i12 - 2;
                    Threefish512Cipher threefish512Cipher = this;
                    j4 = j22;
                    j3 = xorRotr;
                    access$200 = iArr;
                    access$100 = iArr2;
                    jArr3 = jArr5;
                    jArr4 = jArr6;
                    i = 1;
                }
                jArr5 = jArr3;
                jArr6 = jArr4;
                j3 -= jArr5[1];
                j4 -= jArr5[2];
                j5 -= jArr5[3];
                j6 -= jArr5[4];
                j7 -= jArr5[5] + jArr6[0];
                j9 -= jArr5[6] + jArr6[1];
                j8 -= jArr5[7];
                jArr2[0] = j2 - jArr5[0];
                jArr2[1] = j3;
                jArr2[2] = j4;
                jArr2[3] = j5;
                jArr2[4] = j6;
                jArr2[5] = j7;
                jArr2[6] = j9;
                jArr2[7] = j8;
            } else {
                throw new IllegalArgumentException();
            }
        }

        public void encryptBlock(long[] jArr, long[] jArr2) {
            long[] jArr3 = this.kw;
            long[] jArr4 = this.t;
            int[] access$200 = ThreefishEngine.MOD9;
            int[] access$100 = ThreefishEngine.MOD3;
            if (jArr3.length != 17) {
                throw new IllegalArgumentException();
            } else if (jArr4.length == 5) {
                long j;
                long j2 = jArr[0];
                long j3 = jArr[1];
                long j4 = jArr[2];
                long j5 = jArr[3];
                long j6 = jArr[4];
                long j7 = jArr[5];
                long j8 = jArr[6];
                j8 += jArr3[6] + jArr4[1];
                long j9 = j5 + jArr3[3];
                long j10 = jArr[7] + jArr3[7];
                j5 = j4 + jArr3[2];
                j4 = j3 + jArr3[1];
                j3 = j2 + jArr3[0];
                long j11 = j7 + (jArr3[5] + jArr4[0]);
                int i = 1;
                long j12 = j6 + jArr3[4];
                while (i < 18) {
                    int i2 = access$200[i];
                    int i3 = access$100[i];
                    j3 += j4;
                    long rotlXor = ThreefishEngine.rotlXor(j4, 46, j3);
                    int[] iArr = access$200;
                    int[] iArr2 = access$100;
                    long j13 = j5 + j9;
                    j9 = ThreefishEngine.rotlXor(j9, 36, j13);
                    long[] jArr5 = jArr3;
                    long j14 = j12 + j11;
                    j11 = ThreefishEngine.rotlXor(j11, 19, j14);
                    int i4 = i2;
                    int i5 = i;
                    j = j10;
                    j10 = j9;
                    j9 = j8 + j;
                    j = ThreefishEngine.rotlXor(j, 37, j9);
                    j13 += rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 33, j13);
                    j14 += j;
                    j = ThreefishEngine.rotlXor(j, 27, j14);
                    j9 += j11;
                    j3 += j10;
                    j12 = ThreefishEngine.rotlXor(j11, 14, j9);
                    j11 = ThreefishEngine.rotlXor(j10, 42, j3);
                    j14 += rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 17, j14);
                    long j15 = j11;
                    j11 = j12;
                    j12 = j14;
                    j14 = j15;
                    j9 += j14;
                    j14 = ThreefishEngine.rotlXor(j14, 49, j9);
                    j3 += j11;
                    j11 = ThreefishEngine.rotlXor(j11, 36, j3);
                    j13 += j;
                    j = ThreefishEngine.rotlXor(j, 39, j13);
                    j9 += rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 44, j9);
                    j3 += j;
                    j = ThreefishEngine.rotlXor(j, 9, j3);
                    j13 += j11;
                    j11 = ThreefishEngine.rotlXor(j11, 54, j13);
                    j8 = j;
                    j = j12 + j14;
                    int i6 = i4 + 1;
                    rotlXor += jArr5[i6];
                    int i7 = i4 + 2;
                    j13 += jArr5[i7];
                    int i8 = i4 + 3;
                    j14 = ThreefishEngine.rotlXor(j14, 56, j) + jArr5[i8];
                    int i9 = i4 + 4;
                    j += jArr5[i9];
                    int i10 = i4 + 5;
                    j11 += jArr5[i10] + jArr4[i3];
                    int i11 = i4 + 6;
                    int i12 = i3 + 1;
                    int i13 = i4 + 7;
                    long j16 = j9 + (jArr5[i11] + jArr4[i12]);
                    j9 = (long) i5;
                    long j17 = j9;
                    j9 = j8 + (jArr5[i13] + j9);
                    j3 = (j3 + jArr5[i4]) + rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 39, j3);
                    j13 += j14;
                    j14 = ThreefishEngine.rotlXor(j14, 30, j13);
                    j += j11;
                    j11 = ThreefishEngine.rotlXor(j11, 34, j);
                    j8 = j14;
                    j14 = j16 + j9;
                    j9 = ThreefishEngine.rotlXor(j9, 24, j14);
                    j13 += rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 13, j13);
                    j += j9;
                    j9 = ThreefishEngine.rotlXor(j9, 50, j);
                    j14 += j11;
                    j11 = ThreefishEngine.rotlXor(j11, 10, j14);
                    j3 += j8;
                    long[] jArr6 = jArr4;
                    long j18 = j13;
                    long rotlXor2 = ThreefishEngine.rotlXor(j8, 17, j3);
                    j += rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 25, j);
                    j14 += rotlXor2;
                    rotlXor2 = ThreefishEngine.rotlXor(rotlXor2, 29, j14);
                    j3 += j11;
                    j11 = ThreefishEngine.rotlXor(j11, 39, j3);
                    j8 = rotlXor2;
                    rotlXor2 = j18 + j9;
                    j9 = ThreefishEngine.rotlXor(j9, 43, rotlXor2);
                    j14 += rotlXor;
                    rotlXor = ThreefishEngine.rotlXor(rotlXor, 8, j14);
                    j3 += j9;
                    long rotlXor3 = ThreefishEngine.rotlXor(j9, 35, j3);
                    rotlXor2 += j11;
                    j11 = ThreefishEngine.rotlXor(j11, 56, rotlXor2);
                    j += j8;
                    j18 = rotlXor3;
                    j3 += jArr5[i6];
                    rotlXor += jArr5[i7];
                    j5 = rotlXor2 + jArr5[i8];
                    rotlXor2 = jArr5[i9] + ThreefishEngine.rotlXor(j8, 22, j);
                    j12 = j + jArr5[i10];
                    j11 += jArr5[i11] + jArr6[i12];
                    j8 = j14 + (jArr5[i13] + jArr6[i3 + 2]);
                    j10 = j18 + ((jArr5[i4 + 8] + j17) + 1);
                    i = i5 + 2;
                    Threefish512Cipher threefish512Cipher = this;
                    j9 = rotlXor2;
                    j4 = rotlXor;
                    access$200 = iArr;
                    access$100 = iArr2;
                    jArr3 = jArr5;
                    jArr4 = jArr6;
                }
                j = j10;
                jArr2[0] = j3;
                jArr2[1] = j4;
                jArr2[2] = j5;
                jArr2[3] = j9;
                jArr2[4] = j12;
                jArr2[5] = j11;
                jArr2[6] = j8;
                jArr2[7] = j;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    static {
        int[] iArr = MOD9;
        MOD17 = new int[iArr.length];
        MOD5 = new int[iArr.length];
        MOD3 = new int[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = MOD9;
            if (i < iArr2.length) {
                MOD17[i] = i % 17;
                iArr2[i] = i % 9;
                MOD5[i] = i % 5;
                MOD3[i] = i % 3;
                i++;
            } else {
                return;
            }
        }
    }

    public ThreefishEngine(int i) {
        ThreefishCipher threefish256Cipher;
        this.blocksizeBytes = i / 8;
        this.blocksizeWords = this.blocksizeBytes / 8;
        int i2 = this.blocksizeWords;
        this.currentBlock = new long[i2];
        this.kw = new long[((i2 * 2) + 1)];
        if (i == 256) {
            threefish256Cipher = new Threefish256Cipher(this.kw, this.t);
        } else if (i == 512) {
            threefish256Cipher = new Threefish512Cipher(this.kw, this.t);
        } else if (i == 1024) {
            threefish256Cipher = new Threefish1024Cipher(this.kw, this.t);
        } else {
            throw new IllegalArgumentException("Invalid blocksize - Threefish is defined with block size of 256, 512, or 1024 bits");
        }
        this.cipher = threefish256Cipher;
    }

    public static long bytesToWord(byte[] bArr, int i) {
        if (i + 8 <= bArr.length) {
            int i2 = i + 1;
            i = i2 + 1;
            i2 = i + 1;
            i = i2 + 1;
            i2 = i + 1;
            i = i2 + 1;
            return ((((long) bArr[i + 1]) & 255) << 56) | (((((((((long) bArr[i]) & 255) | ((((long) bArr[i2]) & 255) << 8)) | ((((long) bArr[i]) & 255) << 16)) | ((((long) bArr[i2]) & 255) << 24)) | ((((long) bArr[i]) & 255) << 32)) | ((((long) bArr[i2]) & 255) << 40)) | ((((long) bArr[i]) & 255) << 48));
        }
        throw new IllegalArgumentException();
    }

    static long rotlXor(long j, int i, long j2) {
        return ((j >>> (-i)) | (j << i)) ^ j2;
    }

    private void setKey(long[] jArr) {
        if (jArr.length == this.blocksizeWords) {
            long j = C_240;
            int i = 0;
            while (true) {
                int i2 = this.blocksizeWords;
                if (i < i2) {
                    long[] jArr2 = this.kw;
                    jArr2[i] = jArr[i];
                    j ^= jArr2[i];
                    i++;
                } else {
                    Object obj = this.kw;
                    obj[i2] = j;
                    System.arraycopy(obj, 0, obj, i2 + 1, i2);
                    return;
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Threefish key must be same size as block (");
        stringBuilder.append(this.blocksizeWords);
        stringBuilder.append(" words)");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private void setTweak(long[] jArr) {
        if (jArr.length == 2) {
            long[] jArr2 = this.t;
            jArr2[0] = jArr[0];
            jArr2[1] = jArr[1];
            jArr2[2] = jArr2[0] ^ jArr2[1];
            jArr2[3] = jArr2[0];
            jArr2[4] = jArr2[1];
            return;
        }
        throw new IllegalArgumentException("Tweak must be 2 words.");
    }

    public static void wordToBytes(long j, byte[] bArr, int i) {
        if (i + 8 <= bArr.length) {
            int i2 = i + 1;
            bArr[i] = (byte) ((int) j);
            i = i2 + 1;
            bArr[i2] = (byte) ((int) (j >> 8));
            i2 = i + 1;
            bArr[i] = (byte) ((int) (j >> 16));
            i = i2 + 1;
            bArr[i2] = (byte) ((int) (j >> 24));
            i2 = i + 1;
            bArr[i] = (byte) ((int) (j >> 32));
            i = i2 + 1;
            bArr[i2] = (byte) ((int) (j >> 40));
            i2 = i + 1;
            bArr[i] = (byte) ((int) (j >> 48));
            bArr[i2] = (byte) ((int) (j >> 56));
            return;
        }
        throw new IllegalArgumentException();
    }

    static long xorRotr(long j, int i, long j2) {
        j ^= j2;
        return (j << (-i)) | (j >>> i);
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Threefish-");
        stringBuilder.append(this.blocksizeBytes * 8);
        return stringBuilder.toString();
    }

    public int getBlockSize() {
        return this.blocksizeBytes;
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        byte[] key;
        byte[] tweak;
        long[] jArr;
        long[] jArr2 = null;
        if (cipherParameters instanceof TweakableBlockCipherParameters) {
            TweakableBlockCipherParameters tweakableBlockCipherParameters = (TweakableBlockCipherParameters) cipherParameters;
            key = tweakableBlockCipherParameters.getKey().getKey();
            tweak = tweakableBlockCipherParameters.getTweak();
        } else if (cipherParameters instanceof KeyParameter) {
            key = ((KeyParameter) cipherParameters).getKey();
            tweak = null;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid parameter passed to Threefish init - ");
            stringBuilder.append(cipherParameters.getClass().getName());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        if (key == null) {
            jArr = null;
        } else if (key.length == this.blocksizeBytes) {
            jArr = new long[this.blocksizeWords];
            for (int i = 0; i < jArr.length; i++) {
                jArr[i] = bytesToWord(key, i * 8);
            }
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Threefish key must be same size as block (");
            stringBuilder2.append(this.blocksizeBytes);
            stringBuilder2.append(" bytes)");
            throw new IllegalArgumentException(stringBuilder2.toString());
        }
        if (tweak != null) {
            if (tweak.length == 16) {
                jArr2 = new long[]{bytesToWord(tweak, 0), bytesToWord(tweak, 8)};
            } else {
                throw new IllegalArgumentException("Threefish tweak must be 16 bytes");
            }
        }
        init(z, jArr, jArr2);
    }

    public void init(boolean z, long[] jArr, long[] jArr2) {
        this.forEncryption = z;
        if (jArr != null) {
            setKey(jArr);
        }
        if (jArr2 != null) {
            setTweak(jArr2);
        }
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blocksizeBytes;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        } else if (i3 + i2 <= bArr2.length) {
            i3 = 0;
            for (int i4 = 0; i4 < this.blocksizeBytes; i4 += 8) {
                this.currentBlock[i4 >> 3] = bytesToWord(bArr, i + i4);
            }
            long[] jArr = this.currentBlock;
            processBlock(jArr, jArr);
            while (true) {
                int i5 = this.blocksizeBytes;
                if (i3 >= i5) {
                    return i5;
                }
                wordToBytes(this.currentBlock[i3 >> 3], bArr2, i2 + i3);
                i3 += 8;
            }
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public int processBlock(long[] jArr, long[] jArr2) throws DataLengthException, IllegalStateException {
        long[] jArr3 = this.kw;
        int i = this.blocksizeWords;
        if (jArr3[i] == 0) {
            throw new IllegalStateException("Threefish engine not initialised");
        } else if (jArr.length != i) {
            throw new DataLengthException("Input buffer too short");
        } else if (jArr2.length == i) {
            if (this.forEncryption) {
                this.cipher.encryptBlock(jArr, jArr2);
            } else {
                this.cipher.decryptBlock(jArr, jArr2);
            }
            return this.blocksizeWords;
        } else {
            throw new OutputLengthException("Output buffer too short");
        }
    }

    public void reset() {
    }
}

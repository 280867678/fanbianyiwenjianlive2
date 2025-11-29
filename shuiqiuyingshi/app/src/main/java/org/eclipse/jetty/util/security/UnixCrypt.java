package org.eclipse.jetty.util.security;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.PrintStream;
import java.lang.reflect.Array;
import okio.Utf8;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes5.dex */
public class UnixCrypt {
    private static final byte[] IP = {HttpTokens.COLON, 50, 42, 34, Ascii.SUB, Ascii.DC2, 10, 2, 60, 52, 44, 36, Ascii.FS, Ascii.DC4, 12, 4, 62, 54, 46, 38, Ascii.RS, Ascii.SYN, 14, 6, SignedBytes.MAX_POWER_OF_TWO, 56, 48, 40, 32, Ascii.CAN, 16, 8, 57, 49, 41, 33, Ascii.EM, 17, 9, 1, HttpTokens.SEMI_COLON, 51, 43, 35, Ascii.ESC, 19, 11, 3, 61, 53, 45, 37, Ascii.GS, Ascii.NAK, 13, 5, Utf8.REPLACEMENT_BYTE, 55, 47, 39, Ascii.US, Ascii.ETB, 15, 7};
    private static final byte[] ExpandTr = {32, 1, 2, 3, 4, 5, 4, 5, 6, 7, 8, 9, 8, 9, 10, 11, 12, 13, 12, 13, 14, 15, 16, 17, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 1};
    private static final byte[] PC1 = {57, 49, 41, 33, Ascii.EM, 17, 9, 1, HttpTokens.COLON, 50, 42, 34, Ascii.SUB, Ascii.DC2, 10, 2, HttpTokens.SEMI_COLON, 51, 43, 35, Ascii.ESC, 19, 11, 3, 60, 52, 44, 36, Utf8.REPLACEMENT_BYTE, 55, 47, 39, Ascii.US, Ascii.ETB, 15, 7, 62, 54, 46, 38, Ascii.RS, Ascii.SYN, 14, 6, 61, 53, 45, 37, Ascii.GS, Ascii.NAK, 13, 5, Ascii.FS, Ascii.DC4, 12, 4};
    private static final byte[] Rotates = {1, 1, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 1};
    private static final byte[] PC2 = {9, Ascii.DC2, 14, 17, 11, Ascii.CAN, 1, 5, Ascii.SYN, Ascii.EM, 3, Ascii.FS, 15, 6, Ascii.NAK, 10, 35, 38, Ascii.ETB, 19, 12, 4, Ascii.SUB, 8, 43, 54, 16, 7, Ascii.ESC, Ascii.DC4, 13, 2, 0, 0, 41, 52, Ascii.US, 37, 47, 55, 0, 0, Ascii.RS, 40, 51, 45, 33, 48, 0, 0, 44, 49, 39, 56, 34, 53, 0, 0, 46, 42, 50, 36, Ascii.GS, 32};
    private static final byte[][] S = {new byte[]{14, 4, 13, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7, 0, 15, 7, 4, 14, 2, 13, 1, 10, 6, 12, 11, 9, 5, 3, 8, 4, 1, 14, 8, 13, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0, 15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, 13}, new byte[]{15, 1, 8, 14, 6, 11, 3, 4, 9, 7, 2, 13, 12, 0, 5, 10, 3, 13, 4, 7, 15, 2, 8, 14, 12, 0, 1, 10, 6, 9, 11, 5, 0, 14, 7, 11, 10, 4, 13, 1, 5, 8, 12, 6, 9, 3, 2, 15, 13, 8, 10, 1, 3, 15, 4, 2, 11, 6, 7, 12, 0, 5, 14, 9}, new byte[]{10, 0, 9, 14, 6, 3, 15, 5, 1, 13, 12, 7, 11, 4, 2, 8, 13, 7, 0, 9, 3, 4, 6, 10, 2, 8, 5, 14, 12, 11, 15, 1, 13, 6, 4, 9, 8, 15, 3, 0, 11, 1, 2, 12, 5, 10, 14, 7, 1, 10, 13, 0, 6, 9, 8, 7, 4, 15, 14, 3, 11, 5, 2, 12}, new byte[]{7, 13, 14, 3, 0, 6, 9, 10, 1, 2, 8, 5, 11, 12, 4, 15, 13, 8, 11, 5, 6, 15, 0, 3, 4, 7, 2, 12, 1, 10, 14, 9, 10, 6, 9, 0, 12, 11, 7, 13, 15, 1, 3, 14, 5, 2, 8, 4, 3, 15, 0, 6, 10, 1, 13, 8, 9, 4, 5, 11, 12, 7, 2, 14}, new byte[]{2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, 15, 13, 0, 14, 9, 14, 11, 2, 12, 4, 7, 13, 1, 5, 0, 15, 10, 3, 9, 8, 6, 4, 2, 1, 11, 10, 13, 7, 8, 15, 9, 12, 5, 6, 3, 0, 14, 11, 8, 12, 7, 1, 14, 2, 13, 6, 15, 0, 9, 10, 4, 5, 3}, new byte[]{12, 1, 10, 15, 9, 2, 6, 8, 0, 13, 3, 4, 14, 7, 5, 11, 10, 15, 4, 2, 7, 12, 9, 5, 6, 1, 13, 14, 0, 11, 3, 8, 9, 14, 15, 5, 2, 8, 12, 3, 7, 0, 4, 10, 1, 13, 11, 6, 4, 3, 2, 12, 9, 5, 15, 10, 11, 14, 1, 7, 6, 0, 8, 13}, new byte[]{4, 11, 2, 14, 15, 0, 8, 13, 3, 12, 9, 7, 5, 10, 6, 1, 13, 0, 11, 7, 4, 9, 1, 10, 14, 3, 5, 12, 2, 15, 8, 6, 1, 4, 11, 13, 12, 3, 7, 14, 10, 15, 6, 8, 0, 5, 9, 2, 6, 11, 13, 8, 1, 4, 10, 7, 9, 5, 0, 15, 14, 2, 3, 12}, new byte[]{13, 2, 8, 4, 6, 15, 11, 1, 10, 9, 3, 14, 5, 0, 12, 7, 1, 15, 13, 8, 10, 3, 7, 4, 12, 5, 6, 11, 0, 14, 9, 2, 7, 11, 4, 1, 9, 12, 14, 2, 0, 6, 10, 13, 15, 3, 5, 8, 2, 1, 14, 7, 4, 10, 8, 13, 15, 12, 9, 0, 3, 5, 6, 11}};
    private static final byte[] P32Tr = {16, 7, Ascii.DC4, Ascii.NAK, Ascii.GS, 12, Ascii.FS, 17, 1, 15, Ascii.ETB, Ascii.SUB, 5, Ascii.DC2, Ascii.US, 10, 2, 8, Ascii.CAN, 14, 32, Ascii.ESC, 3, 9, 19, 13, Ascii.RS, 6, Ascii.SYN, 11, 4, Ascii.EM};
    private static final byte[] CIFP = {1, 2, 3, 4, 17, Ascii.DC2, 19, Ascii.DC4, 5, 6, 7, 8, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, 9, 10, 11, 12, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, 13, 14, 15, 16, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 49, 50, 51, 52, 37, 38, 39, 40, 53, 54, 55, 56, 41, 42, 43, 44, 57, HttpTokens.COLON, HttpTokens.SEMI_COLON, 60, 45, 46, 47, 48, 61, 62, Utf8.REPLACEMENT_BYTE, SignedBytes.MAX_POWER_OF_TWO};
    private static final byte[] ITOA64 = {46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};
    private static final byte[] A64TOI = new byte[128];
    private static final long[][] PC1ROT = (long[][]) Array.newInstance(long.class, 16, 16);
    private static final long[][][] PC2ROT = (long[][][]) Array.newInstance(long.class, 2, 16, 16);
    private static final long[][] IE3264 = (long[][]) Array.newInstance(long.class, 8, 16);
    private static final long[][] SPE = (long[][]) Array.newInstance(long.class, 8, 64);
    private static final long[][] CF6464 = (long[][]) Array.newInstance(long.class, 16, 16);

    private static int to_six_bit(int i) {
        return ((i >> 16) & 252) | ((i << 26) & (-67108864)) | ((i << 12) & 16515072) | ((i >> 2) & 64512);
    }

    private static long to_six_bit(long j) {
        return ((j >> 16) & 1082331758844L) | ((j << 26) & (-288230371923853312L)) | ((j << 12) & 70931694147600384L) | ((j >> 2) & 277076930264064L);
    }

    static {
        int i = 64;
        int i2 = 2;
        int i3 = 3;
        byte[] bArr = new byte[64];
        byte[] bArr2 = new byte[64];
        for (int i4 = 0; i4 < 64; i4++) {
            A64TOI[ITOA64[i4]] = (byte) i4;
        }
        for (int i5 = 0; i5 < 64; i5++) {
            bArr[i5] = 0;
        }
        for (int i6 = 0; i6 < 64; i6++) {
            byte b2 = PC2[i6];
            if (b2 != 0) {
                byte[] bArr3 = Rotates;
                int i7 = b2 + (bArr3[0] - 1);
                if (i7 % 28 < bArr3[0]) {
                    i7 -= 28;
                }
                int i8 = PC1[i7];
                if (i8 > 0) {
                    int i9 = i8 - 1;
                    i8 = ((i9 | 7) - (i9 & 7)) + 1;
                }
                bArr[i6] = (byte) i8;
            }
        }
        init_perm(PC1ROT, bArr, 8);
        for (int i10 = 0; i10 < 2; i10++) {
            for (int i11 = 0; i11 < 64; i11++) {
                bArr2[i11] = 0;
                bArr[i11] = 0;
            }
            for (int i12 = 0; i12 < 64; i12++) {
                byte b3 = PC2[i12];
                if (b3 != 0) {
                    bArr2[b3 - 1] = (byte) (i12 + 1);
                }
            }
            for (int i13 = 0; i13 < 64; i13++) {
                byte b4 = PC2[i13];
                if (b4 != 0) {
                    int i14 = b4 + i10;
                    if (i14 % 28 <= i10) {
                        i14 -= 28;
                    }
                    bArr[i13] = bArr2[i14];
                }
            }
            init_perm(PC2ROT[i10], bArr, 8);
        }
        for (int i15 = 0; i15 < 8; i15++) {
            int i16 = 0;
            while (i16 < 8) {
                int i17 = i16 < 2 ? 0 : IP[ExpandTr[((i15 * 6) + i16) - 2] - 1];
                if (i17 > 32) {
                    i17 -= 32;
                } else if (i17 > 0) {
                    i17--;
                }
                if (i17 > 0) {
                    int i18 = i17 - 1;
                    i17 = ((i18 | 7) - (i18 & 7)) + 1;
                }
                bArr[(i15 * 8) + i16] = (byte) i17;
                i16++;
            }
        }
        init_perm(IE3264, bArr, 8);
        int i19 = 0;
        while (i19 < 64) {
            int i20 = IP[CIFP[i19] - 1];
            if (i20 > 0) {
                int i21 = i20 - 1;
                i20 = ((i21 | 7) - (i21 & 7)) + 1;
            }
            i19++;
            bArr[i20 - 1] = (byte) i19;
        }
        init_perm(CF6464, bArr, 8);
        for (int i22 = 0; i22 < 48; i22++) {
            bArr[i22] = P32Tr[ExpandTr[i22] - 1];
        }
        int i23 = 0;
        while (i23 < 8) {
            int i24 = 0;
            while (i24 < i) {
                byte b5 = S[i23][(((i24 >> 0) & 1) << 5) | (((i24 >> 1) & 1) << i3) | (((i24 >> 2) & 1) << i2) | (((i24 >> 3) & 1) << 1) | (((i24 >> 4) & 1) << 0) | (((i24 >> 5) & 1) << 4)];
                int i25 = (((b5 >> 0) & 1) << i3) | (((b5 >> 3) & 1) << 0) | (((b5 >> 2) & 1) << 1) | (((b5 >> 1) & 1) << i2);
                for (int i26 = 0; i26 < 32; i26++) {
                    bArr2[i26] = 0;
                }
                for (int i27 = 0; i27 < 4; i27++) {
                    bArr2[(i23 * 4) + i27] = (byte) ((i25 >> i27) & 1);
                }
                long j = 0;
                int i28 = 24;
                while (true) {
                    i28--;
                    if (i28 >= 0) {
                        j = bArr2[bArr[i28 + 24] - 1] | (bArr2[bArr[i28] - 1] << 32) | (j << 1);
                    }
                }
                SPE[i23][i24] = to_six_bit(j);
                i24++;
                i = 64;
                i2 = 2;
                i3 = 3;
            }
            i23++;
            i = 64;
            i2 = 2;
            i3 = 3;
        }
    }

    private UnixCrypt() {
    }

    private static long perm6464(long j, long[][] jArr) {
        long j2 = 0;
        int i = 8;
        while (true) {
            i--;
            if (i >= 0) {
                int i2 = (int) (255 & j);
                j >>= 8;
                int i3 = i << 1;
                j2 = j2 | jArr[i3][i2 & 15] | jArr[i3 + 1][i2 >> 4];
            } else {
                return j2;
            }
        }
    }

    private static long perm3264(int i, long[][] jArr) {
        long j = 0;
        int i2 = 4;
        while (true) {
            i2--;
            if (i2 >= 0) {
                int i3 = i & 255;
                i >>= 8;
                int i4 = i2 << 1;
                j = j | jArr[i4][i3 & 15] | jArr[i4 + 1][i3 >> 4];
            } else {
                return j;
            }
        }
    }

    private static long[] des_setkey(long j) {
        long perm6464 = perm6464(j, PC1ROT);
        long[] jArr = new long[16];
        jArr[0] = perm6464 & (-217020518463700993L);
        for (int i = 1; i < 16; i++) {
            jArr[i] = perm6464;
            perm6464 = perm6464(perm6464, PC2ROT[Rotates[i] - 1]);
            jArr[i] = perm6464 & (-217020518463700993L);
        }
        return jArr;
    }

    private static long des_cipher(long j, int i, int i2, long[] jArr) {
        int i3 = to_six_bit(i);
        long j2 = j & 6148914691236517205L;
        long j3 = (j & (-6148914694099828736L)) | ((j >> 1) & 1431655765);
        char c = ' ';
        long j4 = 4294967295L;
        int i4 = (int) (((((j2 << 32) | (j2 << 1)) & (-4294967296L)) | ((j3 | (j3 >> 32)) & 4294967295L)) >> 32);
        long[][] jArr2 = IE3264;
        long perm3264 = perm3264(i4, jArr2);
        long perm32642 = perm3264((int) (perm3264 & (-1)), jArr2);
        int i5 = i2;
        while (true) {
            i5--;
            if (i5 < 0) {
                return perm6464((((((perm3264 & (-1)) << 1) & 4042322160L) | ((perm3264 >> 35) & 252645135)) << 32) | (4042322160L & ((perm32642 & (-1)) << 1)) | ((perm32642 >> 35) & 252645135), CF6464);
            }
            int i6 = 0;
            while (i6 < 8) {
                int i7 = i6 << 1;
                long j5 = i3;
                long j6 = ((perm32642 >> c) ^ perm32642) & j5 & j4;
                long j7 = ((j6 | (j6 << c)) ^ perm32642) ^ jArr[i7];
                long[][] jArr3 = SPE;
                long j8 = perm32642;
                perm3264 ^= ((((((jArr3[0][(int) ((j7 >> 58) & 63)] ^ jArr3[1][(int) ((j7 >> 50) & 63)]) ^ jArr3[2][(int) ((j7 >> 42) & 63)]) ^ jArr3[3][(int) ((j7 >> 34) & 63)]) ^ jArr3[4][(int) ((j7 >> 26) & 63)]) ^ jArr3[5][(int) ((j7 >> 18) & 63)]) ^ jArr3[6][(int) ((j7 >> 10) & 63)]) ^ jArr3[7][(int) ((j7 >> 2) & 63)];
                long j9 = ((perm3264 >> 32) ^ perm3264) & j5 & 4294967295L;
                long j10 = jArr[i7 + 1] ^ ((j9 | (j9 << 32)) ^ perm3264);
                perm32642 = j8 ^ (jArr3[7][(int) ((j10 >> 2) & 63)] ^ ((((((jArr3[0][(int) ((j10 >> 58) & 63)] ^ jArr3[1][(int) ((j10 >> 50) & 63)]) ^ jArr3[2][(int) ((j10 >> 42) & 63)]) ^ jArr3[3][(int) ((j10 >> 34) & 63)]) ^ jArr3[4][(int) ((j10 >> 26) & 63)]) ^ jArr3[5][(int) ((j10 >> 18) & 63)]) ^ jArr3[6][(int) ((j10 >> 10) & 63)]));
                i6++;
                j4 = 4294967295L;
                c = ' ';
            }
            long j11 = perm32642;
            long j12 = perm3264 ^ j11;
            perm32642 = j11 ^ j12;
            perm3264 = j12 ^ perm32642;
            j4 = 4294967295L;
            c = ' ';
        }
    }

    private static void init_perm(long[][] jArr, byte[] bArr, int i) {
        for (int i2 = 0; i2 < i * 8; i2++) {
            int i3 = bArr[i2] - 1;
            if (i3 >= 0) {
                int i4 = i3 >> 2;
                int i5 = 1 << (i3 & 3);
                for (int i6 = 0; i6 < 16; i6++) {
                    int i7 = (i2 & 7) + ((7 - (i2 >> 3)) << 3);
                    if ((i6 & i5) != 0) {
                        long[] jArr2 = jArr[i4];
                        jArr2[i6] = jArr2[i6] | (1 << i7);
                    }
                }
            }
        }
    }

    public static String crypt(String str, String str2) {
        byte[] bArr = new byte[13];
        if (str == null || str2 == null) {
            return "*";
        }
        int length = str.length();
        long j = 0;
        int i = 0;
        while (i < 8) {
            j = (j << 8) | (i < length ? str.charAt(i) * 2 : 0);
            i++;
        }
        long[] des_setkey = des_setkey(j);
        int i2 = 2;
        int i3 = 0;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            char charAt = i2 < str2.length() ? str2.charAt(i2) : '.';
            bArr[i2] = (byte) charAt;
            i3 = (i3 << 6) | (A64TOI[charAt] & 255);
        }
        long des_cipher = des_cipher(0L, i3, 25, des_setkey);
        int i4 = 12;
        bArr[12] = ITOA64[(((int) des_cipher) << 2) & 63];
        char c = 4;
        while (true) {
            des_cipher >>= c;
            i4--;
            if (i4 >= 2) {
                bArr[i4] = ITOA64[((int) des_cipher) & 63];
                c = 6;
            } else {
                return new String(bArr, 0, 13);
            }
        }
    }

    public static void main(String[] strArr) {
        if (strArr.length != 2) {
            System.err.println("Usage - java org.eclipse.util.UnixCrypt <key> <salt>");
            System.exit(1);
        }
        PrintStream printStream = System.err;
        printStream.println("Crypt=" + crypt(strArr[0], strArr[1]));
    }
}

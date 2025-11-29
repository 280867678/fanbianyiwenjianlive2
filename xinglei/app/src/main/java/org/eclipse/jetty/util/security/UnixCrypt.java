package org.eclipse.jetty.util.security;

import com.facebook.stetho.dumpapp.Framer;
import java.io.PrintStream;
import java.lang.reflect.Array;
import kotlin.UByte;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.math.ec.Tnaf;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes11.dex */
public class UnixCrypt {
    private static final byte[] IP = {HttpTokens.COLON, 50, 42, 34, 26, 18, 10, 2, 60, TarConstants.LF_BLK, 44, 36, 28, 20, 12, 4, 62, TarConstants.LF_FIFO, 46, 38, 30, 22, 14, 6, 64, 56, TarConstants.LF_NORMAL, 40, HttpTokens.SPACE, 24, Tnaf.POW_2_WIDTH, 8, 57, 49, 41, Framer.ENTER_FRAME_PREFIX, 25, 17, 9, 1, HttpTokens.SEMI_COLON, TarConstants.LF_CHR, 43, 35, 27, 19, 11, 3, 61, TarConstants.LF_DIR, Framer.STDIN_FRAME_PREFIX, 37, 29, 21, HttpTokens.CARRIAGE_RETURN, 5, Utf8.REPLACEMENT_BYTE, TarConstants.LF_CONTIG, 47, 39, 31, 23, 15, 7};
    private static final byte[] ExpandTr = {HttpTokens.SPACE, 1, 2, 3, 4, 5, 4, 5, 6, 7, 8, 9, 8, 9, 10, 11, 12, HttpTokens.CARRIAGE_RETURN, 12, HttpTokens.CARRIAGE_RETURN, 14, 15, Tnaf.POW_2_WIDTH, 17, Tnaf.POW_2_WIDTH, 17, 18, 19, 20, 21, 20, 21, 22, 23, 24, 25, 24, 25, 26, 27, 28, 29, 28, 29, 30, 31, HttpTokens.SPACE, 1};
    private static final byte[] PC1 = {57, 49, 41, Framer.ENTER_FRAME_PREFIX, 25, 17, 9, 1, HttpTokens.COLON, 50, 42, 34, 26, 18, 10, 2, HttpTokens.SEMI_COLON, TarConstants.LF_CHR, 43, 35, 27, 19, 11, 3, 60, TarConstants.LF_BLK, 44, 36, Utf8.REPLACEMENT_BYTE, TarConstants.LF_CONTIG, 47, 39, 31, 23, 15, 7, 62, TarConstants.LF_FIFO, 46, 38, 30, 22, 14, 6, 61, TarConstants.LF_DIR, Framer.STDIN_FRAME_PREFIX, 37, 29, 21, HttpTokens.CARRIAGE_RETURN, 5, 28, 20, 12, 4};
    private static final byte[] Rotates = {1, 1, 2, 2, 2, 2, 2, 2, 1, 2, 2, 2, 2, 2, 2, 1};
    private static final byte[] PC2 = {9, 18, 14, 17, 11, 24, 1, 5, 22, 25, 3, 28, 15, 6, 21, 10, 35, 38, 23, 19, 12, 4, 26, 8, 43, TarConstants.LF_FIFO, Tnaf.POW_2_WIDTH, 7, 27, 20, HttpTokens.CARRIAGE_RETURN, 2, 0, 0, 41, TarConstants.LF_BLK, 31, 37, 47, TarConstants.LF_CONTIG, 0, 0, 30, 40, TarConstants.LF_CHR, Framer.STDIN_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_NORMAL, 0, 0, 44, 49, 39, 56, 34, TarConstants.LF_DIR, 0, 0, 46, 42, 50, 36, 29, HttpTokens.SPACE};
    private static final byte[][] S = {new byte[]{14, 4, HttpTokens.CARRIAGE_RETURN, 1, 2, 15, 11, 8, 3, 10, 6, 12, 5, 9, 0, 7, 0, 15, 7, 4, 14, 2, HttpTokens.CARRIAGE_RETURN, 1, 10, 6, 12, 11, 9, 5, 3, 8, 4, 1, 14, 8, HttpTokens.CARRIAGE_RETURN, 6, 2, 11, 15, 12, 9, 7, 3, 10, 5, 0, 15, 12, 8, 2, 4, 9, 1, 7, 5, 11, 3, 14, 10, 0, 6, HttpTokens.CARRIAGE_RETURN}, new byte[]{15, 1, 8, 14, 6, 11, 3, 4, 9, 7, 2, HttpTokens.CARRIAGE_RETURN, 12, 0, 5, 10, 3, HttpTokens.CARRIAGE_RETURN, 4, 7, 15, 2, 8, 14, 12, 0, 1, 10, 6, 9, 11, 5, 0, 14, 7, 11, 10, 4, HttpTokens.CARRIAGE_RETURN, 1, 5, 8, 12, 6, 9, 3, 2, 15, HttpTokens.CARRIAGE_RETURN, 8, 10, 1, 3, 15, 4, 2, 11, 6, 7, 12, 0, 5, 14, 9}, new byte[]{10, 0, 9, 14, 6, 3, 15, 5, 1, HttpTokens.CARRIAGE_RETURN, 12, 7, 11, 4, 2, 8, HttpTokens.CARRIAGE_RETURN, 7, 0, 9, 3, 4, 6, 10, 2, 8, 5, 14, 12, 11, 15, 1, HttpTokens.CARRIAGE_RETURN, 6, 4, 9, 8, 15, 3, 0, 11, 1, 2, 12, 5, 10, 14, 7, 1, 10, HttpTokens.CARRIAGE_RETURN, 0, 6, 9, 8, 7, 4, 15, 14, 3, 11, 5, 2, 12}, new byte[]{7, HttpTokens.CARRIAGE_RETURN, 14, 3, 0, 6, 9, 10, 1, 2, 8, 5, 11, 12, 4, 15, HttpTokens.CARRIAGE_RETURN, 8, 11, 5, 6, 15, 0, 3, 4, 7, 2, 12, 1, 10, 14, 9, 10, 6, 9, 0, 12, 11, 7, HttpTokens.CARRIAGE_RETURN, 15, 1, 3, 14, 5, 2, 8, 4, 3, 15, 0, 6, 10, 1, HttpTokens.CARRIAGE_RETURN, 8, 9, 4, 5, 11, 12, 7, 2, 14}, new byte[]{2, 12, 4, 1, 7, 10, 11, 6, 8, 5, 3, 15, HttpTokens.CARRIAGE_RETURN, 0, 14, 9, 14, 11, 2, 12, 4, 7, HttpTokens.CARRIAGE_RETURN, 1, 5, 0, 15, 10, 3, 9, 8, 6, 4, 2, 1, 11, 10, HttpTokens.CARRIAGE_RETURN, 7, 8, 15, 9, 12, 5, 6, 3, 0, 14, 11, 8, 12, 7, 1, 14, 2, HttpTokens.CARRIAGE_RETURN, 6, 15, 0, 9, 10, 4, 5, 3}, new byte[]{12, 1, 10, 15, 9, 2, 6, 8, 0, HttpTokens.CARRIAGE_RETURN, 3, 4, 14, 7, 5, 11, 10, 15, 4, 2, 7, 12, 9, 5, 6, 1, HttpTokens.CARRIAGE_RETURN, 14, 0, 11, 3, 8, 9, 14, 15, 5, 2, 8, 12, 3, 7, 0, 4, 10, 1, HttpTokens.CARRIAGE_RETURN, 11, 6, 4, 3, 2, 12, 9, 5, 15, 10, 11, 14, 1, 7, 6, 0, 8, HttpTokens.CARRIAGE_RETURN}, new byte[]{4, 11, 2, 14, 15, 0, 8, HttpTokens.CARRIAGE_RETURN, 3, 12, 9, 7, 5, 10, 6, 1, HttpTokens.CARRIAGE_RETURN, 0, 11, 7, 4, 9, 1, 10, 14, 3, 5, 12, 2, 15, 8, 6, 1, 4, 11, HttpTokens.CARRIAGE_RETURN, 12, 3, 7, 14, 10, 15, 6, 8, 0, 5, 9, 2, 6, 11, HttpTokens.CARRIAGE_RETURN, 8, 1, 4, 10, 7, 9, 5, 0, 15, 14, 2, 3, 12}, new byte[]{HttpTokens.CARRIAGE_RETURN, 2, 8, 4, 6, 15, 11, 1, 10, 9, 3, 14, 5, 0, 12, 7, 1, 15, HttpTokens.CARRIAGE_RETURN, 8, 10, 3, 7, 4, 12, 5, 6, 11, 0, 14, 9, 2, 7, 11, 4, 1, 9, 12, 14, 2, 0, 6, 10, HttpTokens.CARRIAGE_RETURN, 15, 3, 5, 8, 2, 1, 14, 7, 4, 10, 8, HttpTokens.CARRIAGE_RETURN, 15, 12, 9, 0, 3, 5, 6, 11}};
    private static final byte[] P32Tr = {Tnaf.POW_2_WIDTH, 7, 20, 21, 29, 12, 28, 17, 1, 15, 23, 26, 5, 18, 31, 10, 2, 8, 24, 14, HttpTokens.SPACE, 27, 3, 9, 19, HttpTokens.CARRIAGE_RETURN, 30, 6, 22, 11, 4, 25};
    private static final byte[] CIFP = {1, 2, 3, 4, 17, 18, 19, 20, 5, 6, 7, 8, 21, 22, 23, 24, 9, 10, 11, 12, 25, 26, 27, 28, HttpTokens.CARRIAGE_RETURN, 14, 15, Tnaf.POW_2_WIDTH, 29, 30, 31, HttpTokens.SPACE, Framer.ENTER_FRAME_PREFIX, 34, 35, 36, 49, 50, TarConstants.LF_CHR, TarConstants.LF_BLK, 37, 38, 39, 40, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 41, 42, 43, 44, 57, HttpTokens.COLON, HttpTokens.SEMI_COLON, 60, Framer.STDIN_FRAME_PREFIX, 46, 47, TarConstants.LF_NORMAL, 61, 62, Utf8.REPLACEMENT_BYTE, 64};
    private static final byte[] ITOA64 = {46, 47, TarConstants.LF_NORMAL, 49, 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, 77, 78, 79, 80, 81, 82, TarConstants.LF_GNUTYPE_SPARSE, 84, 85, 86, 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 89, 90, 97, 98, 99, 100, 101, 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};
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
        int i2 = 8;
        int i3 = 2;
        int i4 = 3;
        int i5 = 32;
        byte[] bArr = new byte[64];
        byte[] bArr2 = new byte[64];
        for (int i6 = 0; i6 < 64; i6++) {
            A64TOI[ITOA64[i6]] = (byte) i6;
        }
        for (int i7 = 0; i7 < 64; i7++) {
            bArr[i7] = 0;
        }
        for (int i8 = 0; i8 < 64; i8++) {
            byte b = PC2[i8];
            if (b != 0) {
                byte[] bArr3 = Rotates;
                int i9 = b + (bArr3[0] - 1);
                if (i9 % 28 < bArr3[0]) {
                    i9 -= 28;
                }
                int i10 = PC1[i9];
                if (i10 > 0) {
                    int i11 = i10 - 1;
                    i10 = ((i11 | 7) - (i11 & 7)) + 1;
                }
                bArr[i8] = (byte) i10;
            }
        }
        init_perm(PC1ROT, bArr, 8);
        for (int i12 = 0; i12 < 2; i12++) {
            for (int i13 = 0; i13 < 64; i13++) {
                bArr2[i13] = 0;
                bArr[i13] = 0;
            }
            for (int i14 = 0; i14 < 64; i14++) {
                byte b2 = PC2[i14];
                if (b2 != 0) {
                    bArr2[b2 - 1] = (byte) (i14 + 1);
                }
            }
            for (int i15 = 0; i15 < 64; i15++) {
                byte b3 = PC2[i15];
                if (b3 != 0) {
                    int i16 = b3 + i12;
                    if (i16 % 28 <= i12) {
                        i16 -= 28;
                    }
                    bArr[i15] = bArr2[i16];
                }
            }
            init_perm(PC2ROT[i12], bArr, 8);
        }
        for (int i17 = 0; i17 < 8; i17++) {
            int i18 = 0;
            while (i18 < 8) {
                int i19 = i18 < 2 ? 0 : IP[ExpandTr[((i17 * 6) + i18) - 2] - 1];
                if (i19 > 32) {
                    i19 -= 32;
                } else if (i19 > 0) {
                    i19--;
                }
                if (i19 > 0) {
                    int i20 = i19 - 1;
                    i19 = ((i20 | 7) - (i20 & 7)) + 1;
                }
                bArr[(i17 * 8) + i18] = (byte) i19;
                i18++;
            }
        }
        init_perm(IE3264, bArr, 8);
        int i21 = 0;
        while (i21 < 64) {
            int i22 = IP[CIFP[i21] - 1];
            if (i22 > 0) {
                int i23 = i22 - 1;
                i22 = ((i23 | 7) - (i23 & 7)) + 1;
            }
            i21++;
            bArr[i22 - 1] = (byte) i21;
        }
        init_perm(CF6464, bArr, 8);
        for (int i24 = 0; i24 < 48; i24++) {
            bArr[i24] = P32Tr[ExpandTr[i24] - 1];
        }
        int i25 = 0;
        while (i25 < i2) {
            int i26 = 0;
            while (i26 < i) {
                byte b4 = S[i25][(((i26 >> 0) & 1) << 5) | (((i26 >> 1) & 1) << i4) | (((i26 >> 2) & 1) << i3) | (((i26 >> 3) & 1) << 1) | (((i26 >> 4) & 1) << 0) | (((i26 >> 5) & 1) << 4)];
                int i27 = (((b4 >> 0) & 1) << i4) | (((b4 >> 3) & 1) << 0) | (((b4 >> 2) & 1) << 1) | (((b4 >> 1) & 1) << i3);
                for (int i28 = 0; i28 < i5; i28++) {
                    bArr2[i28] = 0;
                }
                for (int i29 = 0; i29 < 4; i29++) {
                    bArr2[(i25 * 4) + i29] = (byte) ((i27 >> i29) & 1);
                }
                long j = 0;
                int i30 = 24;
                while (true) {
                    i30--;
                    if (i30 >= 0) {
                        j = (bArr2[bArr[i30] - 1] << i5) | (j << 1) | bArr2[bArr[i30 + 24] - 1];
                        i5 = 32;
                    }
                }
                SPE[i25][i26] = to_six_bit(j);
                i26++;
                i = 64;
                i5 = 32;
                i3 = 2;
                i4 = 3;
            }
            i25++;
            i = 64;
            i2 = 8;
            i5 = 32;
            i3 = 2;
            i4 = 3;
        }
    }

    private UnixCrypt() {
    }

    private static long perm6464(long j, long[][] jArr) {
        long j2 = 0;
        long j3 = j;
        int i = 8;
        while (true) {
            i--;
            if (i < 0) {
                return j2;
            }
            int i2 = (int) (255 & j3);
            j3 >>= 8;
            int i3 = i << 1;
            j2 = j2 | jArr[i3][i2 & 15] | jArr[i3 + 1][i2 >> 4];
        }
    }

    private static long perm3264(int i, long[][] jArr) {
        long j = 0;
        int i2 = i;
        int i3 = 4;
        while (true) {
            i3--;
            if (i3 < 0) {
                return j;
            }
            int i4 = i2 & 255;
            i2 >>= 8;
            int i5 = i3 << 1;
            j = j | jArr[i5][i4 & 15] | jArr[i5 + 1][i4 >> 4];
        }
    }

    private static long[] des_setkey(long j) {
        long perm6464 = perm6464(j, PC1ROT);
        long[] jArr = new long[16];
        jArr[0] = perm6464 & (-217020518463700993L);
        long j2 = perm6464;
        for (int i = 1; i < 16; i++) {
            jArr[i] = j2;
            j2 = perm6464(j2, PC2ROT[Rotates[i] - 1]);
            jArr[i] = j2 & (-217020518463700993L);
        }
        return jArr;
    }

    private static long des_cipher(long j, int i, int i2, long[] jArr) {
        int i3 = to_six_bit(i);
        long j2 = j & 6148914691236517205L;
        int i4 = 1;
        long j3 = (j & (-6148914694099828736L)) | ((j >> 1) & 1431655765);
        char c = ' ';
        long j4 = BodyPartID.bodyIdMax;
        long perm3264 = perm3264((int) (((((j2 << 32) | (j2 << 1)) & (-4294967296L)) | ((j3 | (j3 >> 32)) & BodyPartID.bodyIdMax)) >> 32), IE3264);
        long perm32642 = perm3264((int) (perm3264 & (-1)), IE3264);
        long j5 = perm3264;
        int i5 = i2;
        while (true) {
            i5--;
            if (i5 < 0) {
                return perm6464(((((j5 >> 35) & 252645135) | (((j5 & (-1)) << 1) & 4042322160L)) << 32) | (252645135 & (perm32642 >> 35)) | ((((-1) & perm32642) << 1) & 4042322160L), CF6464);
            }
            char c2 = 0;
            long j6 = perm32642;
            long j7 = j5;
            int i6 = 0;
            while (i6 < 8) {
                int i7 = i6 << 1;
                long j8 = i3;
                long j9 = ((j6 >> c) ^ j6) & j8 & j4;
                long j10 = ((j9 | (j9 << c)) ^ j6) ^ jArr[i7];
                long[][] jArr2 = SPE;
                j7 ^= ((((((jArr2[i4][(int) ((j10 >> 50) & 63)] ^ jArr2[c2][(int) ((j10 >> 58) & 63)]) ^ jArr2[2][(int) ((j10 >> 42) & 63)]) ^ jArr2[3][(int) ((j10 >> 34) & 63)]) ^ jArr2[4][(int) ((j10 >> 26) & 63)]) ^ jArr2[5][(int) ((j10 >> 18) & 63)]) ^ jArr2[6][(int) ((j10 >> 10) & 63)]) ^ jArr2[7][(int) ((j10 >> 2) & 63)];
                long j11 = jArr[i7 + i4];
                long j12 = ((j7 >> 32) ^ j7) & j8 & BodyPartID.bodyIdMax;
                long j13 = j11 ^ ((j12 | (j12 << 32)) ^ j7);
                j6 ^= jArr2[7][(int) ((j13 >> 2) & 63)] ^ ((((((jArr2[i4][(int) ((j13 >> 50) & 63)] ^ jArr2[0][(int) ((j13 >> 58) & 63)]) ^ jArr2[2][(int) ((j13 >> 42) & 63)]) ^ jArr2[3][(int) ((j13 >> 34) & 63)]) ^ jArr2[4][(int) ((j13 >> 26) & 63)]) ^ jArr2[5][(int) ((j13 >> 18) & 63)]) ^ jArr2[6][(int) ((j13 >> 10) & 63)]);
                i6++;
                c2 = 0;
                i4 = 1;
                j4 = BodyPartID.bodyIdMax;
                c = ' ';
            }
            long j14 = j7 ^ j6;
            long j15 = j6 ^ j14;
            j5 = j14 ^ j15;
            perm32642 = j15;
            i4 = 1;
            j4 = BodyPartID.bodyIdMax;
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
            i3 = (i3 << 6) | (A64TOI[charAt] & UByte.MAX_VALUE);
        }
        long des_cipher = des_cipher(0L, i3, 25, des_setkey);
        int i4 = 12;
        bArr[12] = ITOA64[(((int) des_cipher) << 2) & 63];
        char c = 4;
        while (true) {
            des_cipher >>= c;
            i4--;
            if (i4 < 2) {
                return new String(bArr, 0, 13);
            }
            bArr[i4] = ITOA64[((int) des_cipher) & 63];
            c = 6;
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

package org.eclipse.jetty.util.security;

import com.facebook.stetho.dumpapp.Framer;
import java.io.PrintStream;
import java.lang.reflect.Array;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.math.ec.Tnaf;
import org.eclipse.jetty.http.HttpTokens;

public class UnixCrypt {
    private static final byte[] A64TOI = new byte[128];
    private static final long[][] CF6464;
    private static final byte[] CIFP = new byte[]{(byte) 1, (byte) 2, (byte) 3, (byte) 4, (byte) 17, (byte) 18, (byte) 19, (byte) 20, (byte) 5, (byte) 6, (byte) 7, (byte) 8, (byte) 21, (byte) 22, (byte) 23, (byte) 24, (byte) 9, (byte) 10, (byte) 11, (byte) 12, (byte) 25, (byte) 26, (byte) 27, (byte) 28, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 15, Tnaf.POW_2_WIDTH, (byte) 29, (byte) 30, (byte) 31, HttpTokens.SPACE, Framer.ENTER_FRAME_PREFIX, (byte) 34, (byte) 35, (byte) 36, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, (byte) 37, (byte) 38, (byte) 39, (byte) 40, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 41, (byte) 42, (byte) 43, (byte) 44, (byte) 57, HttpTokens.COLON, HttpTokens.SEMI_COLON, (byte) 60, Framer.STDIN_FRAME_PREFIX, (byte) 46, (byte) 47, TarConstants.LF_NORMAL, (byte) 61, (byte) 62, Utf8.REPLACEMENT_BYTE, (byte) 64};
    private static final byte[] ExpandTr = new byte[]{HttpTokens.SPACE, (byte) 1, (byte) 2, (byte) 3, (byte) 4, (byte) 5, (byte) 4, (byte) 5, (byte) 6, (byte) 7, (byte) 8, (byte) 9, (byte) 8, (byte) 9, (byte) 10, (byte) 11, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 15, Tnaf.POW_2_WIDTH, (byte) 17, Tnaf.POW_2_WIDTH, (byte) 17, (byte) 18, (byte) 19, (byte) 20, (byte) 21, (byte) 20, (byte) 21, (byte) 22, (byte) 23, (byte) 24, (byte) 25, (byte) 24, (byte) 25, (byte) 26, (byte) 27, (byte) 28, (byte) 29, (byte) 28, (byte) 29, (byte) 30, (byte) 31, HttpTokens.SPACE, (byte) 1};
    private static final long[][] IE3264;
    private static final byte[] IP = new byte[]{HttpTokens.COLON, (byte) 50, (byte) 42, (byte) 34, (byte) 26, (byte) 18, (byte) 10, (byte) 2, (byte) 60, TarConstants.LF_BLK, (byte) 44, (byte) 36, (byte) 28, (byte) 20, (byte) 12, (byte) 4, (byte) 62, TarConstants.LF_FIFO, (byte) 46, (byte) 38, (byte) 30, (byte) 22, (byte) 14, (byte) 6, (byte) 64, (byte) 56, TarConstants.LF_NORMAL, (byte) 40, HttpTokens.SPACE, (byte) 24, Tnaf.POW_2_WIDTH, (byte) 8, (byte) 57, (byte) 49, (byte) 41, Framer.ENTER_FRAME_PREFIX, (byte) 25, (byte) 17, (byte) 9, (byte) 1, HttpTokens.SEMI_COLON, TarConstants.LF_CHR, (byte) 43, (byte) 35, (byte) 27, (byte) 19, (byte) 11, (byte) 3, (byte) 61, TarConstants.LF_DIR, Framer.STDIN_FRAME_PREFIX, (byte) 37, (byte) 29, (byte) 21, HttpTokens.CARRIAGE_RETURN, (byte) 5, Utf8.REPLACEMENT_BYTE, TarConstants.LF_CONTIG, (byte) 47, (byte) 39, (byte) 31, (byte) 23, (byte) 15, (byte) 7};
    private static final byte[] ITOA64 = new byte[]{(byte) 46, (byte) 47, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, (byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70, (byte) 71, (byte) 72, (byte) 73, (byte) 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 77, (byte) 78, (byte) 79, (byte) 80, (byte) 81, (byte) 82, TarConstants.LF_GNUTYPE_SPARSE, (byte) 84, (byte) 85, (byte) 86, (byte) 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 89, (byte) 90, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 104, (byte) 105, (byte) 106, (byte) 107, (byte) 108, (byte) 109, (byte) 110, (byte) 111, (byte) 112, (byte) 113, (byte) 114, (byte) 115, (byte) 116, (byte) 117, (byte) 118, (byte) 119, (byte) 120, (byte) 121, (byte) 122};
    private static final byte[] P32Tr = new byte[]{Tnaf.POW_2_WIDTH, (byte) 7, (byte) 20, (byte) 21, (byte) 29, (byte) 12, (byte) 28, (byte) 17, (byte) 1, (byte) 15, (byte) 23, (byte) 26, (byte) 5, (byte) 18, (byte) 31, (byte) 10, (byte) 2, (byte) 8, (byte) 24, (byte) 14, HttpTokens.SPACE, (byte) 27, (byte) 3, (byte) 9, (byte) 19, HttpTokens.CARRIAGE_RETURN, (byte) 30, (byte) 6, (byte) 22, (byte) 11, (byte) 4, (byte) 25};
    private static final byte[] PC1 = new byte[]{(byte) 57, (byte) 49, (byte) 41, Framer.ENTER_FRAME_PREFIX, (byte) 25, (byte) 17, (byte) 9, (byte) 1, HttpTokens.COLON, (byte) 50, (byte) 42, (byte) 34, (byte) 26, (byte) 18, (byte) 10, (byte) 2, HttpTokens.SEMI_COLON, TarConstants.LF_CHR, (byte) 43, (byte) 35, (byte) 27, (byte) 19, (byte) 11, (byte) 3, (byte) 60, TarConstants.LF_BLK, (byte) 44, (byte) 36, Utf8.REPLACEMENT_BYTE, TarConstants.LF_CONTIG, (byte) 47, (byte) 39, (byte) 31, (byte) 23, (byte) 15, (byte) 7, (byte) 62, TarConstants.LF_FIFO, (byte) 46, (byte) 38, (byte) 30, (byte) 22, (byte) 14, (byte) 6, (byte) 61, TarConstants.LF_DIR, Framer.STDIN_FRAME_PREFIX, (byte) 37, (byte) 29, (byte) 21, HttpTokens.CARRIAGE_RETURN, (byte) 5, (byte) 28, (byte) 20, (byte) 12, (byte) 4};
    private static final long[][] PC1ROT;
    private static final byte[] PC2 = new byte[]{(byte) 9, (byte) 18, (byte) 14, (byte) 17, (byte) 11, (byte) 24, (byte) 1, (byte) 5, (byte) 22, (byte) 25, (byte) 3, (byte) 28, (byte) 15, (byte) 6, (byte) 21, (byte) 10, (byte) 35, (byte) 38, (byte) 23, (byte) 19, (byte) 12, (byte) 4, (byte) 26, (byte) 8, (byte) 43, TarConstants.LF_FIFO, Tnaf.POW_2_WIDTH, (byte) 7, (byte) 27, (byte) 20, HttpTokens.CARRIAGE_RETURN, (byte) 2, (byte) 0, (byte) 0, (byte) 41, TarConstants.LF_BLK, (byte) 31, (byte) 37, (byte) 47, TarConstants.LF_CONTIG, (byte) 0, (byte) 0, (byte) 30, (byte) 40, TarConstants.LF_CHR, Framer.STDIN_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_NORMAL, (byte) 0, (byte) 0, (byte) 44, (byte) 49, (byte) 39, (byte) 56, (byte) 34, TarConstants.LF_DIR, (byte) 0, (byte) 0, (byte) 46, (byte) 42, (byte) 50, (byte) 36, (byte) 29, HttpTokens.SPACE};
    private static final long[][][] PC2ROT;
    private static final byte[] Rotates = new byte[]{(byte) 1, (byte) 1, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 1, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 2, (byte) 1};
    private static final byte[][] S;
    private static final long[][] SPE;

    private static int to_six_bit(int i) {
        return ((i >> 16) & 252) | ((((i << 26) & -67108864) | ((i << 12) & 16515072)) | ((i >> 2) & 64512));
    }

    private static long to_six_bit(long j) {
        return ((j >> 16) & 1082331758844L) | ((((j << 26) & -288230371923853312L) | ((j << 12) & 70931694147600384L)) | ((j >> 2) & 277076930264064L));
    }

    static {
        int i;
        int i2;
        int i3;
        Class cls = long.class;
        int i4 = 64;
        int i5 = 8;
        r5 = new byte[8][];
        int i6 = 2;
        r5[2] = new byte[]{(byte) 10, (byte) 0, (byte) 9, (byte) 14, (byte) 6, (byte) 3, (byte) 15, (byte) 5, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 12, (byte) 7, (byte) 11, (byte) 4, (byte) 2, (byte) 8, HttpTokens.CARRIAGE_RETURN, (byte) 7, (byte) 0, (byte) 9, (byte) 3, (byte) 4, (byte) 6, (byte) 10, (byte) 2, (byte) 8, (byte) 5, (byte) 14, (byte) 12, (byte) 11, (byte) 15, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 6, (byte) 4, (byte) 9, (byte) 8, (byte) 15, (byte) 3, (byte) 0, (byte) 11, (byte) 1, (byte) 2, (byte) 12, (byte) 5, (byte) 10, (byte) 14, (byte) 7, (byte) 1, (byte) 10, HttpTokens.CARRIAGE_RETURN, (byte) 0, (byte) 6, (byte) 9, (byte) 8, (byte) 7, (byte) 4, (byte) 15, (byte) 14, (byte) 3, (byte) 11, (byte) 5, (byte) 2, (byte) 12};
        int i7 = 3;
        r5[3] = new byte[]{(byte) 7, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 3, (byte) 0, (byte) 6, (byte) 9, (byte) 10, (byte) 1, (byte) 2, (byte) 8, (byte) 5, (byte) 11, (byte) 12, (byte) 4, (byte) 15, HttpTokens.CARRIAGE_RETURN, (byte) 8, (byte) 11, (byte) 5, (byte) 6, (byte) 15, (byte) 0, (byte) 3, (byte) 4, (byte) 7, (byte) 2, (byte) 12, (byte) 1, (byte) 10, (byte) 14, (byte) 9, (byte) 10, (byte) 6, (byte) 9, (byte) 0, (byte) 12, (byte) 11, (byte) 7, HttpTokens.CARRIAGE_RETURN, (byte) 15, (byte) 1, (byte) 3, (byte) 14, (byte) 5, (byte) 2, (byte) 8, (byte) 4, (byte) 3, (byte) 15, (byte) 0, (byte) 6, (byte) 10, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 8, (byte) 9, (byte) 4, (byte) 5, (byte) 11, (byte) 12, (byte) 7, (byte) 2, (byte) 14};
        r5[4] = new byte[]{(byte) 2, (byte) 12, (byte) 4, (byte) 1, (byte) 7, (byte) 10, (byte) 11, (byte) 6, (byte) 8, (byte) 5, (byte) 3, (byte) 15, HttpTokens.CARRIAGE_RETURN, (byte) 0, (byte) 14, (byte) 9, (byte) 14, (byte) 11, (byte) 2, (byte) 12, (byte) 4, (byte) 7, HttpTokens.CARRIAGE_RETURN, (byte) 1, (byte) 5, (byte) 0, (byte) 15, (byte) 10, (byte) 3, (byte) 9, (byte) 8, (byte) 6, (byte) 4, (byte) 2, (byte) 1, (byte) 11, (byte) 10, HttpTokens.CARRIAGE_RETURN, (byte) 7, (byte) 8, (byte) 15, (byte) 9, (byte) 12, (byte) 5, (byte) 6, (byte) 3, (byte) 0, (byte) 14, (byte) 11, (byte) 8, (byte) 12, (byte) 7, (byte) 1, (byte) 14, (byte) 2, HttpTokens.CARRIAGE_RETURN, (byte) 6, (byte) 15, (byte) 0, (byte) 9, (byte) 10, (byte) 4, (byte) 5, (byte) 3};
        r5[5] = new byte[]{(byte) 12, (byte) 1, (byte) 10, (byte) 15, (byte) 9, (byte) 2, (byte) 6, (byte) 8, (byte) 0, HttpTokens.CARRIAGE_RETURN, (byte) 3, (byte) 4, (byte) 14, (byte) 7, (byte) 5, (byte) 11, (byte) 10, (byte) 15, (byte) 4, (byte) 2, (byte) 7, (byte) 12, (byte) 9, (byte) 5, (byte) 6, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 0, (byte) 11, (byte) 3, (byte) 8, (byte) 9, (byte) 14, (byte) 15, (byte) 5, (byte) 2, (byte) 8, (byte) 12, (byte) 3, (byte) 7, (byte) 0, (byte) 4, (byte) 10, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 11, (byte) 6, (byte) 4, (byte) 3, (byte) 2, (byte) 12, (byte) 9, (byte) 5, (byte) 15, (byte) 10, (byte) 11, (byte) 14, (byte) 1, (byte) 7, (byte) 6, (byte) 0, (byte) 8, HttpTokens.CARRIAGE_RETURN};
        r5[6] = new byte[]{(byte) 4, (byte) 11, (byte) 2, (byte) 14, (byte) 15, (byte) 0, (byte) 8, HttpTokens.CARRIAGE_RETURN, (byte) 3, (byte) 12, (byte) 9, (byte) 7, (byte) 5, (byte) 10, (byte) 6, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 0, (byte) 11, (byte) 7, (byte) 4, (byte) 9, (byte) 1, (byte) 10, (byte) 14, (byte) 3, (byte) 5, (byte) 12, (byte) 2, (byte) 15, (byte) 8, (byte) 6, (byte) 1, (byte) 4, (byte) 11, HttpTokens.CARRIAGE_RETURN, (byte) 12, (byte) 3, (byte) 7, (byte) 14, (byte) 10, (byte) 15, (byte) 6, (byte) 8, (byte) 0, (byte) 5, (byte) 9, (byte) 2, (byte) 6, (byte) 11, HttpTokens.CARRIAGE_RETURN, (byte) 8, (byte) 1, (byte) 4, (byte) 10, (byte) 7, (byte) 9, (byte) 5, (byte) 0, (byte) 15, (byte) 14, (byte) 2, (byte) 3, (byte) 12};
        r5[7] = new byte[]{HttpTokens.CARRIAGE_RETURN, (byte) 2, (byte) 8, (byte) 4, (byte) 6, (byte) 15, (byte) 11, (byte) 1, (byte) 10, (byte) 9, (byte) 3, (byte) 14, (byte) 5, (byte) 0, (byte) 12, (byte) 7, (byte) 1, (byte) 15, HttpTokens.CARRIAGE_RETURN, (byte) 8, (byte) 10, (byte) 3, (byte) 7, (byte) 4, (byte) 12, (byte) 5, (byte) 6, (byte) 11, (byte) 0, (byte) 14, (byte) 9, (byte) 2, (byte) 7, (byte) 11, (byte) 4, (byte) 1, (byte) 9, (byte) 12, (byte) 14, (byte) 2, (byte) 0, (byte) 6, (byte) 10, HttpTokens.CARRIAGE_RETURN, (byte) 15, (byte) 3, (byte) 5, (byte) 8, (byte) 2, (byte) 1, (byte) 14, (byte) 7, (byte) 4, (byte) 10, (byte) 8, HttpTokens.CARRIAGE_RETURN, (byte) 15, (byte) 12, (byte) 9, (byte) 0, (byte) 3, (byte) 5, (byte) 6, (byte) 11};
        S = r5;
        long j = 32;
        PC1ROT = (long[][]) Array.newInstance(cls, new int[]{16, 16});
        PC2ROT = (long[][][]) Array.newInstance(cls, new int[]{2, 16, 16});
        IE3264 = (long[][]) Array.newInstance(cls, new int[]{8, 16});
        SPE = (long[][]) Array.newInstance(cls, new int[]{8, 64});
        CF6464 = (long[][]) Array.newInstance(cls, new int[]{16, 16});
        byte[] bArr = new byte[64];
        byte[] bArr2 = new byte[64];
        for (i = 0; i < 64; i++) {
            A64TOI[ITOA64[i]] = (byte) i;
        }
        for (i = 0; i < 64; i++) {
            bArr[i] = (byte) 0;
        }
        for (i = 0; i < 64; i++) {
            byte b = PC2[i];
            if (b != (byte) 0) {
                byte[] bArr3 = Rotates;
                i2 = b + (bArr3[0] - 1);
                if (i2 % 28 < bArr3[0]) {
                    i2 -= 28;
                }
                i2 = PC1[i2];
                if (i2 > 0) {
                    i2--;
                    i2 = ((i2 | 7) - (i2 & 7)) + 1;
                }
                bArr[i] = (byte) i2;
            }
        }
        init_perm(PC1ROT, bArr, 8);
        for (i = 0; i < 2; i++) {
            for (i2 = 0; i2 < 64; i2++) {
                bArr2[i2] = (byte) 0;
                bArr[i2] = (byte) 0;
            }
            for (i2 = 0; i2 < 64; i2++) {
                byte b2 = PC2[i2];
                if (b2 != (byte) 0) {
                    bArr2[b2 - 1] = (byte) (i2 + 1);
                }
            }
            for (i2 = 0; i2 < 64; i2++) {
                b2 = PC2[i2];
                if (b2 != (byte) 0) {
                    i3 = b2 + i;
                    if (i3 % 28 <= i) {
                        i3 -= 28;
                    }
                    bArr[i2] = bArr2[i3];
                }
            }
            init_perm(PC2ROT[i], bArr, 8);
        }
        for (i = 0; i < 8; i++) {
            for (i2 = 0; i2 < 8; i2++) {
                if (i2 < 2) {
                    i3 = 0;
                } else {
                    i3 = IP[ExpandTr[((i * 6) + i2) - 2] - 1];
                }
                if (i3 > 32) {
                    i3 -= 32;
                } else if (i3 > 0) {
                    i3--;
                }
                if (i3 > 0) {
                    i3--;
                    i3 = ((i3 | 7) - (i3 & 7)) + 1;
                }
                bArr[(i * 8) + i2] = (byte) i3;
            }
        }
        init_perm(IE3264, bArr, 8);
        i = 0;
        while (i < 64) {
            i2 = IP[CIFP[i] - 1];
            if (i2 > 0) {
                i2--;
                i2 = ((i2 | 7) - (i2 & 7)) + 1;
            }
            i++;
            bArr[i2 - 1] = (byte) i;
        }
        init_perm(CF6464, bArr, 8);
        for (i = 0; i < 48; i++) {
            bArr[i] = P32Tr[ExpandTr[i] - 1];
        }
        int i8 = 0;
        while (i8 < i5) {
            i = 0;
            while (i < i4) {
                int i9;
                b = S[i8][(((((((i >> 0) & 1) << 5) | (((i >> 1) & 1) << i7)) | (((i >> 2) & 1) << i6)) | (((i >> 3) & 1) << 1)) | (((i >> 4) & 1) << 0)) | (((i >> 5) & 1) << 4)];
                i2 = (((b >> 0) & 1) << i7) | (((((b >> 3) & 1) << 0) | (((b >> 2) & 1) << 1)) | (((b >> 1) & 1) << i6));
                for (i9 = 0; i9 < j; i9++) {
                    bArr2[i9] = (byte) 0;
                }
                for (i9 = 0; i9 < 4; i9++) {
                    bArr2[(i8 * 4) + i9] = (byte) ((i2 >> i9) & 1);
                }
                long j2 = 0;
                i4 = 24;
                while (true) {
                    i4--;
                    if (i4 < 0) {
                        break;
                    }
                    j2 = ((((long) bArr2[bArr[i4] - 1]) << j) | (j2 << 1)) | ((long) bArr2[bArr[i4 + 24] - 1]);
                    j = 32;
                }
                SPE[i8][i] = to_six_bit(j2);
                i++;
                i4 = 64;
                j = 32;
                i6 = 2;
                i7 = 3;
            }
            i8++;
            i4 = 64;
            i5 = 8;
            j = 32;
            i6 = 2;
            i7 = 3;
        }
    }

    private UnixCrypt() {
    }

    private static long perm6464(long j, long[][] jArr) {
        long j2 = 0;
        long j3 = j;
        j = 8;
        while (true) {
            j--;
            if (j < null) {
                return j2;
            }
            int i = (int) (255 & j3);
            j3 >>= 8;
            int i2 = j << 1;
            j2 = (j2 | jArr[i2][i & 15]) | jArr[i2 + 1][i >> 4];
        }
    }

    private static long perm3264(int i, long[][] jArr) {
        long j = 0;
        int i2 = i;
        i = 4;
        while (true) {
            i--;
            if (i < 0) {
                return j;
            }
            int i3 = i2 & 255;
            i2 >>= 8;
            int i4 = i << 1;
            j = (j | jArr[i4][i3 & 15]) | jArr[i4 + 1][i3 >> 4];
        }
    }

    private static long[] des_setkey(long j) {
        j = perm6464(j, PC1ROT);
        long[] jArr = new long[16];
        jArr[0] = j & -217020518463700993L;
        long j2 = j;
        for (j = 1; j < 16; j++) {
            jArr[j] = j2;
            j2 = perm6464(j2, PC2ROT[Rotates[j] - 1]);
            jArr[j] = j2 & -217020518463700993L;
        }
        return jArr;
    }

    private static long des_cipher(long j, int i, int i2, long[] jArr) {
        int to_six_bit = to_six_bit(i);
        long j2 = j & 6148914691236517205L;
        int i3 = 1;
        long j3 = (j & -6148914694099828736L) | ((j >> 1) & 1431655765);
        long j4 = 32;
        j2 = ((j2 << 32) | (j2 << 1)) & -4294967296L;
        j3 |= j3 >> 32;
        long j5 = BodyPartID.bodyIdMax;
        j2 = perm3264((int) ((j2 | (j3 & BodyPartID.bodyIdMax)) >> 32), IE3264);
        long perm3264 = perm3264((int) (j2 & -1), IE3264);
        long j6 = j2;
        int i4 = i2;
        while (true) {
            i4--;
            if (i4 < 0) {
                return perm6464(((((j6 >> 35) & 252645135) | (((j6 & -1) << 1) & 4042322160L)) << 32) | ((252645135 & (perm3264 >> 35)) | (((-1 & perm3264) << 1) & 4042322160L)), CF6464);
            }
            long j7;
            int i5 = 0;
            long j8 = perm3264;
            long j9 = j6;
            int i6 = 0;
            while (i6 < 8) {
                int i7 = i6 << 1;
                j3 = (long) to_six_bit;
                long j10 = (((j8 >> j4) ^ j8) & j3) & j5;
                long j11 = ((j10 | (j10 << j4)) ^ j8) ^ jArr[i7];
                long[][] jArr2 = SPE;
                int i8 = i6;
                j9 ^= ((((((jArr2[i3][(int) ((j11 >> 50) & 63)] ^ jArr2[i5][(int) ((j11 >> 58) & 63)]) ^ jArr2[2][(int) ((j11 >> 42) & 63)]) ^ jArr2[3][(int) ((j11 >> 34) & 63)]) ^ jArr2[4][(int) ((j11 >> 26) & 63)]) ^ jArr2[5][(int) ((j11 >> 18) & 63)]) ^ jArr2[6][(int) ((j11 >> 10) & 63)]) ^ jArr2[7][(int) ((j11 >> 2) & 63)];
                j4 = (((j9 >> 32) ^ j9) & j3) & BodyPartID.bodyIdMax;
                j7 = jArr[i7 + i3] ^ ((j4 | (j4 << 32)) ^ j9);
                j8 ^= jArr2[7][(int) ((j7 >> 2) & 63)] ^ ((((((jArr2[i3][(int) ((j7 >> 50) & 63)] ^ jArr2[0][(int) ((j7 >> 58) & 63)]) ^ jArr2[2][(int) ((j7 >> 42) & 63)]) ^ jArr2[3][(int) ((j7 >> 34) & 63)]) ^ jArr2[4][(int) ((j7 >> 26) & 63)]) ^ jArr2[5][(int) ((j7 >> 18) & 63)]) ^ jArr2[6][(int) ((j7 >> 10) & 63)]);
                i6 = i8 + 1;
                i5 = 0;
                i3 = 1;
                j5 = BodyPartID.bodyIdMax;
                j4 = 32;
            }
            j7 = j9 ^ j8;
            long j12 = j8 ^ j7;
            j6 = j7 ^ j12;
            perm3264 = j12;
            i3 = 1;
            j5 = BodyPartID.bodyIdMax;
            j4 = 32;
        }
    }

    private static void init_perm(long[][] jArr, byte[] bArr, int i) {
        for (int i2 = 0; i2 < i * 8; i2++) {
            int i3 = bArr[i2] - 1;
            if (i3 >= 0) {
                int i4 = i3 >> 2;
                i3 = 1 << (i3 & 3);
                for (int i5 = 0; i5 < 16; i5++) {
                    int i6 = (i2 & 7) + ((7 - (i2 >> 3)) << 3);
                    if ((i5 & i3) != 0) {
                        long[] jArr2 = jArr[i4];
                        jArr2[i5] = jArr2[i5] | (1 << i6);
                    }
                }
            }
        }
    }

    public static String crypt(String str, String str2) {
        byte[] bArr = new byte[13];
        if (str != null) {
            if (str2 != null) {
                int length = str.length();
                long j = 0;
                int i = 0;
                while (i < 8) {
                    j = (j << 8) | ((long) (i < length ? str.charAt(i) * 2 : 0));
                    i++;
                }
                str = des_setkey(j);
                length = 2;
                i = 0;
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    }
                    int charAt = length < str2.length() ? str2.charAt(length) : 46;
                    bArr[length] = (byte) charAt;
                    i = (i << 6) | (A64TOI[charAt] & 255);
                }
                str = des_cipher(0, i, 25, str);
                int i2 = 12;
                bArr[12] = ITOA64[(((int) str) << 2) & 63];
                long j2 = 4;
                while (true) {
                    str >>= j2;
                    i2--;
                    if (i2 < 2) {
                        return new String(bArr, 0, 13);
                    }
                    bArr[i2] = ITOA64[((int) str) & 63];
                    j2 = 6;
                }
            }
        }
        return "*";
    }

    public static void main(String[] strArr) {
        if (strArr.length != 2) {
            System.err.println("Usage - java org.eclipse.util.UnixCrypt <key> <salt>");
            System.exit(1);
        }
        PrintStream printStream = System.err;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Crypt=");
        stringBuilder.append(crypt(strArr[0], strArr[1]));
        printStream.println(stringBuilder.toString());
    }
}

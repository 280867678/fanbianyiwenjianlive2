package org.bouncycastle.crypto.engines;

import com.facebook.stetho.dumpapp.Framer;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.eclipse.jetty.http.HttpTokens;

public final class TwofishEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int GF256_FDBK = 361;
    private static final int GF256_FDBK_2 = 180;
    private static final int GF256_FDBK_4 = 90;
    private static final int INPUT_WHITEN = 0;
    private static final int MAX_KEY_BITS = 256;
    private static final int MAX_ROUNDS = 16;
    private static final int OUTPUT_WHITEN = 4;
    private static final byte[][] P = new byte[][]{new byte[]{(byte) -87, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -77, (byte) -24, (byte) 4, (byte) -3, (byte) -93, (byte) 118, (byte) -102, (byte) -110, ByteCompanionObject.MIN_VALUE, (byte) 120, (byte) -28, (byte) -35, (byte) -47, (byte) 56, HttpTokens.CARRIAGE_RETURN, (byte) -58, TarConstants.LF_DIR, (byte) -104, (byte) 24, (byte) -9, (byte) -20, (byte) 108, (byte) 67, (byte) 117, TarConstants.LF_CONTIG, (byte) 38, (byte) -6, (byte) 19, (byte) -108, (byte) 72, (byte) -14, (byte) -48, (byte) -117, TarConstants.LF_NORMAL, (byte) -124, (byte) 84, (byte) -33, (byte) 35, (byte) 25, (byte) 91, (byte) 61, (byte) 89, (byte) -13, (byte) -82, (byte) -94, (byte) -126, (byte) 99, (byte) 1, (byte) -125, (byte) 46, (byte) -39, (byte) 81, (byte) -101, (byte) 124, (byte) -90, (byte) -21, (byte) -91, (byte) -66, (byte) 22, (byte) 12, (byte) -29, (byte) 97, (byte) -64, (byte) -116, HttpTokens.COLON, (byte) -11, (byte) 115, (byte) 44, (byte) 37, (byte) 11, (byte) -69, (byte) 78, (byte) -119, (byte) 107, TarConstants.LF_GNUTYPE_SPARSE, (byte) 106, (byte) -76, (byte) -15, (byte) -31, (byte) -26, (byte) -67, (byte) 69, (byte) -30, (byte) -12, (byte) -74, (byte) 102, (byte) -52, (byte) -107, (byte) 3, (byte) 86, (byte) -44, (byte) 28, (byte) 30, (byte) -41, (byte) -5, (byte) -61, (byte) -114, (byte) -75, (byte) -23, (byte) -49, (byte) -65, (byte) -70, (byte) -22, (byte) 119, (byte) 57, (byte) -81, TarConstants.LF_CHR, (byte) -55, (byte) 98, (byte) 113, (byte) -127, (byte) 121, (byte) 9, (byte) -83, (byte) 36, (byte) -51, (byte) -7, (byte) -40, (byte) -27, (byte) -59, (byte) -71, (byte) 77, (byte) 68, (byte) 8, (byte) -122, (byte) -25, (byte) -95, (byte) 29, (byte) -86, (byte) -19, (byte) 6, (byte) 112, (byte) -78, (byte) -46, (byte) 65, (byte) 123, (byte) -96, (byte) 17, (byte) 49, (byte) -62, (byte) 39, (byte) -112, HttpTokens.SPACE, (byte) -10, (byte) 96, (byte) -1, (byte) -106, (byte) 92, (byte) -79, (byte) -85, (byte) -98, (byte) -100, (byte) 82, (byte) 27, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -109, (byte) 10, (byte) -17, (byte) -111, (byte) -123, (byte) 73, (byte) -18, Framer.STDIN_FRAME_PREFIX, (byte) 79, (byte) -113, HttpTokens.SEMI_COLON, (byte) 71, (byte) -121, (byte) 109, (byte) 70, (byte) -42, (byte) 62, (byte) 105, (byte) 100, (byte) 42, (byte) -50, (byte) -53, (byte) 47, (byte) -4, (byte) -105, (byte) 5, (byte) 122, (byte) -84, ByteCompanionObject.MAX_VALUE, (byte) -43, (byte) 26, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 14, (byte) -89, (byte) 90, (byte) 40, (byte) 20, Utf8.REPLACEMENT_BYTE, (byte) 41, (byte) -120, (byte) 60, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 2, (byte) -72, (byte) -38, (byte) -80, (byte) 23, (byte) 85, (byte) 31, (byte) -118, (byte) 125, (byte) 87, (byte) -57, (byte) -115, (byte) 116, (byte) -73, (byte) -60, (byte) -97, (byte) 114, (byte) 126, (byte) 21, (byte) 34, (byte) 18, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 7, (byte) -103, TarConstants.LF_BLK, (byte) 110, (byte) 80, (byte) -34, (byte) 104, (byte) 101, PSSSigner.TRAILER_IMPLICIT, (byte) -37, (byte) -8, (byte) -56, (byte) -88, (byte) 43, (byte) 64, (byte) -36, (byte) -2, (byte) 50, (byte) -92, (byte) -54, Tnaf.POW_2_WIDTH, Framer.ENTER_FRAME_PREFIX, (byte) -16, (byte) -45, (byte) 93, (byte) 15, (byte) 0, (byte) 111, (byte) -99, TarConstants.LF_FIFO, (byte) 66, (byte) 74, (byte) 94, (byte) -63, (byte) -32}, new byte[]{(byte) 117, (byte) -13, (byte) -58, (byte) -12, (byte) -37, (byte) 123, (byte) -5, (byte) -56, (byte) 74, (byte) -45, (byte) -26, (byte) 107, (byte) 69, (byte) 125, (byte) -24, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -42, (byte) 50, (byte) -40, (byte) -3, TarConstants.LF_CONTIG, (byte) 113, (byte) -15, (byte) -31, TarConstants.LF_NORMAL, (byte) 15, (byte) -8, (byte) 27, (byte) -121, (byte) -6, (byte) 6, Utf8.REPLACEMENT_BYTE, (byte) 94, (byte) -70, (byte) -82, (byte) 91, (byte) -118, (byte) 0, PSSSigner.TRAILER_IMPLICIT, (byte) -99, (byte) 109, (byte) -63, (byte) -79, (byte) 14, ByteCompanionObject.MIN_VALUE, (byte) 93, (byte) -46, (byte) -43, (byte) -96, (byte) -124, (byte) 7, (byte) 20, (byte) -75, (byte) -112, (byte) 44, (byte) -93, (byte) -78, (byte) 115, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 84, (byte) -110, (byte) 116, TarConstants.LF_FIFO, (byte) 81, (byte) 56, (byte) -80, (byte) -67, (byte) 90, (byte) -4, (byte) 96, (byte) 98, (byte) -106, (byte) 108, (byte) 66, (byte) -9, Tnaf.POW_2_WIDTH, (byte) 124, (byte) 40, (byte) 39, (byte) -116, (byte) 19, (byte) -107, (byte) -100, (byte) -57, (byte) 36, (byte) 70, HttpTokens.SEMI_COLON, (byte) 112, (byte) -54, (byte) -29, (byte) -123, (byte) -53, (byte) 17, (byte) -48, (byte) -109, (byte) -72, (byte) -90, (byte) -125, HttpTokens.SPACE, (byte) -1, (byte) -97, (byte) 119, (byte) -61, (byte) -52, (byte) 3, (byte) 111, (byte) 8, (byte) -65, (byte) 64, (byte) -25, (byte) 43, (byte) -30, (byte) 121, (byte) 12, (byte) -86, (byte) -126, (byte) 65, HttpTokens.COLON, (byte) -22, (byte) -71, (byte) -28, (byte) -102, (byte) -92, (byte) -105, (byte) 126, (byte) -38, (byte) 122, (byte) 23, (byte) 102, (byte) -108, (byte) -95, (byte) 29, (byte) 61, (byte) -16, (byte) -34, (byte) -77, (byte) 11, (byte) 114, (byte) -89, (byte) 28, (byte) -17, (byte) -47, TarConstants.LF_GNUTYPE_SPARSE, (byte) 62, (byte) -113, TarConstants.LF_CHR, (byte) 38, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -20, (byte) 118, (byte) 42, (byte) 73, (byte) -127, (byte) -120, (byte) -18, Framer.ENTER_FRAME_PREFIX, (byte) -60, (byte) 26, (byte) -21, (byte) -39, (byte) -59, (byte) 57, (byte) -103, (byte) -51, (byte) -83, (byte) 49, (byte) -117, (byte) 1, (byte) 24, (byte) 35, (byte) -35, (byte) 31, (byte) 78, Framer.STDIN_FRAME_PREFIX, (byte) -7, (byte) 72, (byte) 79, (byte) -14, (byte) 101, (byte) -114, (byte) 120, (byte) 92, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 25, (byte) -115, (byte) -27, (byte) -104, (byte) 87, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, ByteCompanionObject.MAX_VALUE, (byte) 5, (byte) 100, (byte) -81, (byte) 99, (byte) -74, (byte) -2, (byte) -11, (byte) -73, (byte) 60, (byte) -91, (byte) -50, (byte) -23, (byte) 104, (byte) 68, (byte) -32, (byte) 77, (byte) 67, (byte) 105, (byte) 41, (byte) 46, (byte) -84, (byte) 21, (byte) 89, (byte) -88, (byte) 10, (byte) -98, (byte) 110, (byte) 71, (byte) -33, TarConstants.LF_BLK, TarConstants.LF_DIR, (byte) 106, (byte) -49, (byte) -36, (byte) 34, (byte) -55, (byte) -64, (byte) -101, (byte) -119, (byte) -44, (byte) -19, (byte) -85, (byte) 18, (byte) -94, HttpTokens.CARRIAGE_RETURN, (byte) 82, (byte) -69, (byte) 2, (byte) 47, (byte) -87, (byte) -41, (byte) 97, (byte) 30, (byte) -76, (byte) 80, (byte) 4, (byte) -10, (byte) -62, (byte) 22, (byte) 37, (byte) -122, (byte) 86, (byte) 85, (byte) 9, (byte) -66, (byte) -111}};
    private static final int P_00 = 1;
    private static final int P_01 = 0;
    private static final int P_02 = 0;
    private static final int P_03 = 1;
    private static final int P_04 = 1;
    private static final int P_10 = 0;
    private static final int P_11 = 0;
    private static final int P_12 = 1;
    private static final int P_13 = 1;
    private static final int P_14 = 0;
    private static final int P_20 = 1;
    private static final int P_21 = 1;
    private static final int P_22 = 0;
    private static final int P_23 = 0;
    private static final int P_24 = 0;
    private static final int P_30 = 0;
    private static final int P_31 = 1;
    private static final int P_32 = 1;
    private static final int P_33 = 0;
    private static final int P_34 = 1;
    private static final int ROUNDS = 16;
    private static final int ROUND_SUBKEYS = 8;
    private static final int RS_GF_FDBK = 333;
    private static final int SK_BUMP = 16843009;
    private static final int SK_ROTL = 9;
    private static final int SK_STEP = 33686018;
    private static final int TOTAL_SUBKEYS = 40;
    private boolean encrypting = false;
    private int[] gMDS0 = new int[256];
    private int[] gMDS1 = new int[256];
    private int[] gMDS2 = new int[256];
    private int[] gMDS3 = new int[256];
    private int[] gSBox;
    private int[] gSubKeys;
    private int k64Cnt = 0;
    private byte[] workingKey = null;

    public TwofishEngine() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        for (int i = 0; i < 256; i++) {
            int i2 = P[0][i] & 255;
            iArr[0] = i2;
            iArr2[0] = Mx_X(i2) & 255;
            iArr3[0] = Mx_Y(i2) & 255;
            i2 = P[1][i] & 255;
            iArr[1] = i2;
            iArr2[1] = Mx_X(i2) & 255;
            iArr3[1] = Mx_Y(i2) & 255;
            this.gMDS0[i] = ((iArr[1] | (iArr2[1] << 8)) | (iArr3[1] << 16)) | (iArr3[1] << 24);
            this.gMDS1[i] = ((iArr3[0] | (iArr3[0] << 8)) | (iArr2[0] << 16)) | (iArr[0] << 24);
            this.gMDS2[i] = (iArr3[1] << 24) | ((iArr2[1] | (iArr3[1] << 8)) | (iArr[1] << 16));
            this.gMDS3[i] = ((iArr2[0] | (iArr[0] << 8)) | (iArr3[0] << 16)) | (iArr2[0] << 24);
        }
    }

    private void Bits32ToBytes(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
    }

    private int BytesTo32Bits(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (((bArr[i] & 255) | ((bArr[i + 1] & 255) << 8)) | ((bArr[i + 2] & 255) << 16));
    }

    private int F32(int i, int[] iArr) {
        byte[][] bArr;
        int[] iArr2;
        byte[][] bArr2;
        int b0 = b0(i);
        int b1 = b1(i);
        int b2 = b2(i);
        i = b3(i);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = this.k64Cnt & 3;
        if (i6 == 0) {
            b0 = (P[1][b0] & 255) ^ b0(i5);
            b1 = (P[0][b1] & 255) ^ b1(i5);
            b2 = (P[0][b2] & 255) ^ b2(i5);
            i = (P[1][i] & 255) ^ b3(i5);
        } else if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return 0;
                }
            }
            iArr = this.gMDS0;
            bArr = P;
            i5 = iArr[(bArr[0][(bArr[0][b0] & 255) ^ b0(i3)] & 255) ^ b0(i2)];
            iArr2 = this.gMDS1;
            bArr = P;
            i5 ^= iArr2[(bArr[0][(bArr[1][b1] & 255) ^ b1(i3)] & 255) ^ b1(i2)];
            iArr2 = this.gMDS2;
            bArr2 = P;
            i5 ^= iArr2[(bArr2[1][(bArr2[0][b2] & 255) ^ b2(i3)] & 255) ^ b2(i2)];
            iArr2 = this.gMDS3;
            bArr2 = P;
            i = iArr2[(bArr2[1][(bArr2[1][i] & 255) ^ b3(i3)] & 255) ^ b3(i2)];
            return i5 ^ i;
        } else {
            i5 = (this.gMDS0[(P[0][b0] & 255) ^ b0(i2)] ^ this.gMDS1[(P[0][b1] & 255) ^ b1(i2)]) ^ this.gMDS2[(P[1][b2] & 255) ^ b2(i2)];
            i = this.gMDS3[(P[1][i] & 255) ^ b3(i2)];
            return i5 ^ i;
        }
        b0 = b0(i4) ^ (P[1][b0] & 255);
        b1 = b1(i4) ^ (P[1][b1] & 255);
        b2 = b2(i4) ^ (P[0][b2] & 255);
        i = (P[0][i] & 255) ^ b3(i4);
        iArr = this.gMDS0;
        bArr = P;
        i5 = iArr[(bArr[0][(bArr[0][b0] & 255) ^ b0(i3)] & 255) ^ b0(i2)];
        iArr2 = this.gMDS1;
        bArr = P;
        i5 ^= iArr2[(bArr[0][(bArr[1][b1] & 255) ^ b1(i3)] & 255) ^ b1(i2)];
        iArr2 = this.gMDS2;
        bArr2 = P;
        i5 ^= iArr2[(bArr2[1][(bArr2[0][b2] & 255) ^ b2(i3)] & 255) ^ b2(i2)];
        iArr2 = this.gMDS3;
        bArr2 = P;
        i = iArr2[(bArr2[1][(bArr2[1][i] & 255) ^ b3(i3)] & 255) ^ b3(i2)];
        return i5 ^ i;
    }

    private int Fe32_0(int i) {
        int[] iArr = this.gSBox;
        return iArr[(((i >>> 24) & 255) * 2) + 513] ^ ((iArr[((i & 255) * 2) + 0] ^ iArr[(((i >>> 8) & 255) * 2) + 1]) ^ iArr[(((i >>> 16) & 255) * 2) + 512]);
    }

    private int Fe32_3(int i) {
        int[] iArr = this.gSBox;
        return iArr[(((i >>> 16) & 255) * 2) + 513] ^ ((iArr[(((i >>> 24) & 255) * 2) + 0] ^ iArr[((i & 255) * 2) + 1]) ^ iArr[(((i >>> 8) & 255) * 2) + 512]);
    }

    private int LFSR1(int i) {
        return ((i & 1) != 0 ? 180 : 0) ^ (i >> 1);
    }

    private int LFSR2(int i) {
        int i2 = 0;
        int i3 = (i >> 2) ^ ((i & 2) != 0 ? 180 : 0);
        if ((i & 1) != 0) {
            i2 = 90;
        }
        return i3 ^ i2;
    }

    private int Mx_X(int i) {
        return i ^ LFSR2(i);
    }

    private int Mx_Y(int i) {
        return LFSR2(i) ^ (LFSR1(i) ^ i);
    }

    private int RS_MDS_Encode(int i, int i2) {
        int i3 = i2;
        for (i2 = 0; i2 < 4; i2++) {
            i3 = RS_rem(i3);
        }
        i ^= i3;
        for (int i4 = 0; i4 < 4; i4++) {
            i = RS_rem(i);
        }
        return i;
    }

    private int RS_rem(int i) {
        int i2 = (i >>> 24) & 255;
        int i3 = 0;
        int i4 = ((i2 << 1) ^ ((i2 & 128) != 0 ? 333 : 0)) & 255;
        int i5 = i2 >>> 1;
        if ((i2 & 1) != 0) {
            i3 = 166;
        }
        i5 = (i5 ^ i3) ^ i4;
        return ((((i << 8) ^ (i5 << 24)) ^ (i4 << 16)) ^ (i5 << 8)) ^ i2;
    }

    private int b0(int i) {
        return i & 255;
    }

    private int b1(int i) {
        return (i >>> 8) & 255;
    }

    private int b2(int i) {
        return (i >>> 16) & 255;
    }

    private int b3(int i) {
        return (i >>> 24) & 255;
    }

    private void decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int BytesTo32Bits = BytesTo32Bits(bArr, i + 8) ^ this.gSubKeys[6];
        int BytesTo32Bits2 = BytesTo32Bits(bArr, i + 4) ^ this.gSubKeys[5];
        int i3 = 39;
        int BytesTo32Bits3 = BytesTo32Bits(bArr, i) ^ this.gSubKeys[4];
        int BytesTo32Bits4 = BytesTo32Bits(bArr, i + 12) ^ this.gSubKeys[7];
        for (int i4 = 0; i4 < 16; i4 += 2) {
            int Fe32_0 = Fe32_0(BytesTo32Bits3);
            int Fe32_3 = Fe32_3(BytesTo32Bits2);
            int i5 = (Fe32_3 * 2) + Fe32_0;
            int[] iArr = this.gSubKeys;
            int i6 = i3 - 1;
            BytesTo32Bits4 ^= i5 + iArr[i3];
            BytesTo32Bits = (BytesTo32Bits >>> 31) | (BytesTo32Bits << 1);
            i3 = i6 - 1;
            BytesTo32Bits ^= (Fe32_0 + Fe32_3) + iArr[i6];
            BytesTo32Bits4 = (BytesTo32Bits4 << 31) | (BytesTo32Bits4 >>> 1);
            Fe32_0 = Fe32_0(BytesTo32Bits);
            Fe32_3 = Fe32_3(BytesTo32Bits4);
            i5 = (Fe32_3 * 2) + Fe32_0;
            iArr = this.gSubKeys;
            i6 = i3 - 1;
            BytesTo32Bits2 ^= i5 + iArr[i3];
            BytesTo32Bits3 = (BytesTo32Bits3 >>> 31) | (BytesTo32Bits3 << 1);
            i3 = i6 - 1;
            BytesTo32Bits3 ^= (Fe32_0 + Fe32_3) + iArr[i6];
            BytesTo32Bits2 = (BytesTo32Bits2 << 31) | (BytesTo32Bits2 >>> 1);
        }
        Bits32ToBytes(this.gSubKeys[0] ^ BytesTo32Bits, bArr2, i2);
        Bits32ToBytes(this.gSubKeys[1] ^ BytesTo32Bits4, bArr2, i2 + 4);
        Bits32ToBytes(this.gSubKeys[2] ^ BytesTo32Bits3, bArr2, i2 + 8);
        Bits32ToBytes(this.gSubKeys[3] ^ BytesTo32Bits2, bArr2, i2 + 12);
    }

    private void encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = 0;
        int BytesTo32Bits = BytesTo32Bits(bArr, i) ^ this.gSubKeys[0];
        int BytesTo32Bits2 = BytesTo32Bits(bArr, i + 4) ^ this.gSubKeys[1];
        int BytesTo32Bits3 = BytesTo32Bits(bArr, i + 8) ^ this.gSubKeys[2];
        int BytesTo32Bits4 = BytesTo32Bits(bArr, i + 12) ^ this.gSubKeys[3];
        i = 8;
        while (i3 < 16) {
            int Fe32_0 = Fe32_0(BytesTo32Bits);
            int Fe32_3 = Fe32_3(BytesTo32Bits2);
            int i4 = Fe32_0 + Fe32_3;
            int[] iArr = this.gSubKeys;
            int i5 = i + 1;
            i = BytesTo32Bits3 ^ (i4 + iArr[i]);
            BytesTo32Bits3 = (i >>> 1) | (i << 31);
            BytesTo32Bits4 = (BytesTo32Bits4 >>> 31) | (BytesTo32Bits4 << 1);
            i = i5 + 1;
            BytesTo32Bits4 ^= (Fe32_0 + (Fe32_3 * 2)) + iArr[i5];
            Fe32_0 = Fe32_0(BytesTo32Bits3);
            Fe32_3 = Fe32_3(BytesTo32Bits4);
            i4 = Fe32_0 + Fe32_3;
            iArr = this.gSubKeys;
            i5 = i + 1;
            i = BytesTo32Bits ^ (i4 + iArr[i]);
            BytesTo32Bits = (i >>> 1) | (i << 31);
            i = (BytesTo32Bits2 << 1) | (BytesTo32Bits2 >>> 31);
            i3 += 2;
            int i6 = i5 + 1;
            BytesTo32Bits2 = i ^ ((Fe32_0 + (Fe32_3 * 2)) + iArr[i5]);
            i = i6;
        }
        Bits32ToBytes(this.gSubKeys[4] ^ BytesTo32Bits3, bArr2, i2);
        Bits32ToBytes(BytesTo32Bits4 ^ this.gSubKeys[5], bArr2, i2 + 4);
        Bits32ToBytes(this.gSubKeys[6] ^ BytesTo32Bits, bArr2, i2 + 8);
        Bits32ToBytes(this.gSubKeys[7] ^ BytesTo32Bits2, bArr2, i2 + 12);
    }

    private void setKey(byte[] bArr) {
        byte[] bArr2 = bArr;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.gSubKeys = new int[40];
        int i = this.k64Cnt;
        if (i < 1) {
            throw new IllegalArgumentException("Key size less than 64 bits");
        } else if (i <= 4) {
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            for (i2 = 0; i2 < r0.k64Cnt; i2++) {
                i3 = i2 * 8;
                iArr[i2] = BytesTo32Bits(bArr2, i3);
                iArr2[i2] = BytesTo32Bits(bArr2, i3 + 4);
                iArr3[(r0.k64Cnt - 1) - i2] = RS_MDS_Encode(iArr[i2], iArr2[i2]);
            }
            for (i4 = 0; i4 < 20; i4++) {
                i5 = SK_STEP * i4;
                i2 = F32(i5, iArr);
                i5 = F32(i5 + SK_BUMP, iArr2);
                i5 = (i5 >>> 24) | (i5 << 8);
                i2 += i5;
                int[] iArr4 = r0.gSubKeys;
                i6 = i4 * 2;
                iArr4[i6] = i2;
                i2 += i5;
                iArr4[i6 + 1] = (i2 << 9) | (i2 >>> 23);
            }
            i4 = iArr3[0];
            i5 = iArr3[1];
            int i7 = 2;
            int i8 = iArr3[2];
            int i9 = iArr3[3];
            r0.gSBox = new int[1024];
            i3 = 0;
            while (i3 < 256) {
                int i10;
                int i11;
                int i12;
                int[] iArr5;
                int i13;
                byte[][] bArr3;
                int[] iArr6;
                byte[][] bArr4;
                int[] iArr7;
                byte[][] bArr5;
                i6 = r0.k64Cnt & 3;
                if (i6 != 0) {
                    if (i6 == 1) {
                        i10 = i3 * 2;
                        r0.gSBox[i10] = r0.gMDS0[(P[0][i3] & 255) ^ b0(i4)];
                        r0.gSBox[i10 + 1] = r0.gMDS1[(P[0][i3] & 255) ^ b1(i4)];
                        r0.gSBox[i10 + 512] = r0.gMDS2[(P[1][i3] & 255) ^ b2(i4)];
                        r0.gSBox[i10 + 513] = r0.gMDS3[(P[1][i3] & 255) ^ b3(i4)];
                    } else if (i6 == i7) {
                        i6 = i3;
                        i10 = i6;
                        i11 = i10;
                        i12 = i11;
                        iArr5 = r0.gSBox;
                        i13 = i3 * 2;
                        iArr = r0.gMDS0;
                        bArr3 = P;
                        iArr5[i13] = iArr[(bArr3[0][(bArr3[0][i6] & 255) ^ b0(i5)] & 255) ^ b0(i4)];
                        iArr = r0.gSBox;
                        i6 = i13 + 1;
                        iArr5 = r0.gMDS1;
                        bArr3 = P;
                        iArr[i6] = iArr5[(bArr3[0][(bArr3[1][i10] & 255) ^ b1(i5)] & 255) ^ b1(i4)];
                        iArr = r0.gSBox;
                        i6 = i13 + 512;
                        iArr6 = r0.gMDS2;
                        bArr4 = P;
                        iArr[i6] = iArr6[(bArr4[1][(bArr4[0][i11] & 255) ^ b2(i5)] & 255) ^ b2(i4)];
                        iArr = r0.gSBox;
                        i13 += 513;
                        iArr7 = r0.gMDS3;
                        bArr5 = P;
                        iArr[i13] = iArr7[(bArr5[1][(bArr5[1][i12] & 255) ^ b3(i5)] & 255) ^ b3(i4)];
                    } else if (i6 == 3) {
                        i6 = i3;
                        i10 = i6;
                        i11 = i10;
                        i12 = i11;
                    }
                    i3++;
                    i7 = 2;
                } else {
                    i6 = (P[1][i3] & 255) ^ b0(i9);
                    i10 = (P[0][i3] & 255) ^ b1(i9);
                    i11 = (P[0][i3] & 255) ^ b2(i9);
                    i12 = (P[1][i3] & 255) ^ b3(i9);
                }
                i6 = (P[1][i6] & 255) ^ b0(i8);
                i10 = (P[1][i10] & 255) ^ b1(i8);
                i11 = (P[0][i11] & 255) ^ b2(i8);
                i12 = (P[0][i12] & 255) ^ b3(i8);
                iArr5 = r0.gSBox;
                i13 = i3 * 2;
                iArr = r0.gMDS0;
                bArr3 = P;
                iArr5[i13] = iArr[(bArr3[0][(bArr3[0][i6] & 255) ^ b0(i5)] & 255) ^ b0(i4)];
                iArr = r0.gSBox;
                i6 = i13 + 1;
                iArr5 = r0.gMDS1;
                bArr3 = P;
                iArr[i6] = iArr5[(bArr3[0][(bArr3[1][i10] & 255) ^ b1(i5)] & 255) ^ b1(i4)];
                iArr = r0.gSBox;
                i6 = i13 + 512;
                iArr6 = r0.gMDS2;
                bArr4 = P;
                iArr[i6] = iArr6[(bArr4[1][(bArr4[0][i11] & 255) ^ b2(i5)] & 255) ^ b2(i4)];
                iArr = r0.gSBox;
                i13 += 513;
                iArr7 = r0.gMDS3;
                bArr5 = P;
                iArr[i13] = iArr7[(bArr5[1][(bArr5[1][i12] & 255) ^ b3(i5)] & 255) ^ b3(i4)];
                i3++;
                i7 = 2;
            }
        } else {
            throw new IllegalArgumentException("Key size larger than 256 bits");
        }
    }

    public String getAlgorithmName() {
        return "Twofish";
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.encrypting = z;
            this.workingKey = ((KeyParameter) cipherParameters).getKey();
            byte[] bArr = this.workingKey;
            this.k64Cnt = bArr.length / 8;
            setKey(bArr);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid parameter passed to Twofish init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (this.workingKey == null) {
            throw new IllegalStateException("Twofish not initialised");
        } else if (i + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + 16 <= bArr2.length) {
            if (this.encrypting) {
                encryptBlock(bArr, i, bArr2, i2);
            } else {
                decryptBlock(bArr, i, bArr2, i2);
            }
            return 16;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
        byte[] bArr = this.workingKey;
        if (bArr != null) {
            setKey(bArr);
        }
    }
}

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
import org.bouncycastle.crypto.params.RC2Parameters;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.eclipse.jetty.http.HttpTokens;

public class RC2Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 8;
    private static byte[] piTable = new byte[]{(byte) -39, (byte) 120, (byte) -7, (byte) -60, (byte) 25, (byte) -35, (byte) -75, (byte) -19, (byte) 40, (byte) -23, (byte) -3, (byte) 121, (byte) 74, (byte) -96, (byte) -40, (byte) -99, (byte) -58, (byte) 126, TarConstants.LF_CONTIG, (byte) -125, (byte) 43, (byte) 118, TarConstants.LF_GNUTYPE_SPARSE, (byte) -114, (byte) 98, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 100, (byte) -120, (byte) 68, (byte) -117, (byte) -5, (byte) -94, (byte) 23, (byte) -102, (byte) 89, (byte) -11, (byte) -121, (byte) -77, (byte) 79, (byte) 19, (byte) 97, (byte) 69, (byte) 109, (byte) -115, (byte) 9, (byte) -127, (byte) 125, (byte) 50, (byte) -67, (byte) -113, (byte) 64, (byte) -21, (byte) -122, (byte) -73, (byte) 123, (byte) 11, (byte) -16, (byte) -107, Framer.ENTER_FRAME_PREFIX, (byte) 34, (byte) 92, (byte) 107, (byte) 78, (byte) -126, (byte) 84, (byte) -42, (byte) 101, (byte) -109, (byte) -50, (byte) 96, (byte) -78, (byte) 28, (byte) 115, (byte) 86, (byte) -64, (byte) 20, (byte) -89, (byte) -116, (byte) -15, (byte) -36, (byte) 18, (byte) 117, (byte) -54, (byte) 31, HttpTokens.SEMI_COLON, (byte) -66, (byte) -28, (byte) -47, (byte) 66, (byte) 61, (byte) -44, TarConstants.LF_NORMAL, (byte) -93, (byte) 60, (byte) -74, (byte) 38, (byte) 111, (byte) -65, (byte) 14, (byte) -38, (byte) 70, (byte) 105, (byte) 7, (byte) 87, (byte) 39, (byte) -14, (byte) 29, (byte) -101, PSSSigner.TRAILER_IMPLICIT, (byte) -108, (byte) 67, (byte) 3, (byte) -8, (byte) 17, (byte) -57, (byte) -10, (byte) -112, (byte) -17, (byte) 62, (byte) -25, (byte) 6, (byte) -61, (byte) -43, (byte) 47, (byte) -56, (byte) 102, (byte) 30, (byte) -41, (byte) 8, (byte) -24, (byte) -22, (byte) -34, ByteCompanionObject.MIN_VALUE, (byte) 82, (byte) -18, (byte) -9, (byte) -124, (byte) -86, (byte) 114, (byte) -84, TarConstants.LF_DIR, (byte) 77, (byte) 106, (byte) 42, (byte) -106, (byte) 26, (byte) -46, (byte) 113, (byte) 90, (byte) 21, (byte) 73, (byte) 116, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -97, (byte) -48, (byte) 94, (byte) 4, (byte) 24, (byte) -92, (byte) -20, (byte) -62, (byte) -32, (byte) 65, (byte) 110, (byte) 15, (byte) 81, (byte) -53, (byte) -52, (byte) 36, (byte) -111, (byte) -81, (byte) 80, (byte) -95, (byte) -12, (byte) 112, (byte) 57, (byte) -103, (byte) 124, HttpTokens.COLON, (byte) -123, (byte) 35, (byte) -72, (byte) -76, (byte) 122, (byte) -4, (byte) 2, TarConstants.LF_FIFO, (byte) 91, (byte) 37, (byte) 85, (byte) -105, (byte) 49, Framer.STDIN_FRAME_PREFIX, (byte) 93, (byte) -6, (byte) -104, (byte) -29, (byte) -118, (byte) -110, (byte) -82, (byte) 5, (byte) -33, (byte) 41, Tnaf.POW_2_WIDTH, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 108, (byte) -70, (byte) -55, (byte) -45, (byte) 0, (byte) -26, (byte) -49, (byte) -31, (byte) -98, (byte) -88, (byte) 44, (byte) 99, (byte) 22, (byte) 1, Utf8.REPLACEMENT_BYTE, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -30, (byte) -119, (byte) -87, HttpTokens.CARRIAGE_RETURN, (byte) 56, TarConstants.LF_BLK, (byte) 27, (byte) -85, TarConstants.LF_CHR, (byte) -1, (byte) -80, (byte) -69, (byte) 72, (byte) 12, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -71, (byte) -79, (byte) -51, (byte) 46, (byte) -59, (byte) -13, (byte) -37, (byte) 71, (byte) -27, (byte) -91, (byte) -100, (byte) 119, (byte) 10, (byte) -90, HttpTokens.SPACE, (byte) 104, (byte) -2, ByteCompanionObject.MAX_VALUE, (byte) -63, (byte) -83};
    private boolean encrypting;
    private int[] workingKey;

    private void decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3;
        int i4 = ((bArr[i + 7] & 255) << 8) + (bArr[i + 6] & 255);
        int i5 = ((bArr[i + 5] & 255) << 8) + (bArr[i + 4] & 255);
        int i6 = ((bArr[i + 3] & 255) << 8) + (bArr[i + 2] & 255);
        int i7 = ((bArr[i + 1] & 255) << 8) + (bArr[i + 0] & 255);
        for (i3 = 60; i3 >= 44; i3 -= 4) {
            i4 = rotateWordLeft(i4, 11) - ((((i5 ^ -1) & i7) + (i6 & i5)) + this.workingKey[i3 + 3]);
            i5 = rotateWordLeft(i5, 13) - ((((i6 ^ -1) & i4) + (i7 & i6)) + this.workingKey[i3 + 2]);
            i6 = rotateWordLeft(i6, 14) - ((((i7 ^ -1) & i5) + (i4 & i7)) + this.workingKey[i3 + 1]);
            i7 = rotateWordLeft(i7, 15) - ((((i4 ^ -1) & i6) + (i5 & i4)) + this.workingKey[i3]);
        }
        int[] iArr = this.workingKey;
        i4 -= iArr[i5 & 63];
        i5 -= iArr[i6 & 63];
        i6 -= iArr[i7 & 63];
        i7 -= iArr[i4 & 63];
        for (i3 = 40; i3 >= 20; i3 -= 4) {
            i4 = rotateWordLeft(i4, 11) - ((((i5 ^ -1) & i7) + (i6 & i5)) + this.workingKey[i3 + 3]);
            i5 = rotateWordLeft(i5, 13) - ((((i6 ^ -1) & i4) + (i7 & i6)) + this.workingKey[i3 + 2]);
            i6 = rotateWordLeft(i6, 14) - ((((i7 ^ -1) & i5) + (i4 & i7)) + this.workingKey[i3 + 1]);
            i7 = rotateWordLeft(i7, 15) - ((((i4 ^ -1) & i6) + (i5 & i4)) + this.workingKey[i3]);
        }
        iArr = this.workingKey;
        i4 -= iArr[i5 & 63];
        i5 -= iArr[i6 & 63];
        i6 -= iArr[i7 & 63];
        i7 -= iArr[i4 & 63];
        for (i3 = 16; i3 >= 0; i3 -= 4) {
            i4 = rotateWordLeft(i4, 11) - ((((i5 ^ -1) & i7) + (i6 & i5)) + this.workingKey[i3 + 3]);
            i5 = rotateWordLeft(i5, 13) - ((((i6 ^ -1) & i4) + (i7 & i6)) + this.workingKey[i3 + 2]);
            i6 = rotateWordLeft(i6, 14) - ((((i7 ^ -1) & i5) + (i4 & i7)) + this.workingKey[i3 + 1]);
            i7 = rotateWordLeft(i7, 15) - ((((i4 ^ -1) & i6) + (i5 & i4)) + this.workingKey[i3]);
        }
        bArr2[i2 + 0] = (byte) i7;
        bArr2[i2 + 1] = (byte) (i7 >> 8);
        bArr2[i2 + 2] = (byte) i6;
        bArr2[i2 + 3] = (byte) (i6 >> 8);
        bArr2[i2 + 4] = (byte) i5;
        bArr2[i2 + 5] = (byte) (i5 >> 8);
        bArr2[i2 + 6] = (byte) i4;
        bArr2[i2 + 7] = (byte) (i4 >> 8);
    }

    private void encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3;
        int i4 = ((bArr[i + 7] & 255) << 8) + (bArr[i + 6] & 255);
        int i5 = ((bArr[i + 5] & 255) << 8) + (bArr[i + 4] & 255);
        int i6 = ((bArr[i + 3] & 255) << 8) + (bArr[i + 2] & 255);
        int i7 = 0;
        int i8 = ((bArr[i + 1] & 255) << 8) + (bArr[i + 0] & 255);
        while (i7 <= 16) {
            i8 = rotateWordLeft(((i8 + ((i4 ^ -1) & i6)) + (i5 & i4)) + this.workingKey[i7], 1);
            i6 = rotateWordLeft(((i6 + ((i8 ^ -1) & i5)) + (i4 & i8)) + this.workingKey[i7 + 1], 2);
            i5 = rotateWordLeft(((i5 + ((i6 ^ -1) & i4)) + (i8 & i6)) + this.workingKey[i7 + 2], 3);
            i4 = rotateWordLeft(((i4 + ((i5 ^ -1) & i8)) + (i6 & i5)) + this.workingKey[i7 + 3], 5);
            i7 += 4;
        }
        int[] iArr = this.workingKey;
        i8 += iArr[i4 & 63];
        i6 += iArr[i8 & 63];
        i5 += iArr[i6 & 63];
        i4 += iArr[i5 & 63];
        for (i3 = 20; i3 <= 40; i3 += 4) {
            i8 = rotateWordLeft(((i8 + ((i4 ^ -1) & i6)) + (i5 & i4)) + this.workingKey[i3], 1);
            i6 = rotateWordLeft(((i6 + ((i8 ^ -1) & i5)) + (i4 & i8)) + this.workingKey[i3 + 1], 2);
            i5 = rotateWordLeft(((i5 + ((i6 ^ -1) & i4)) + (i8 & i6)) + this.workingKey[i3 + 2], 3);
            i4 = rotateWordLeft(((i4 + ((i5 ^ -1) & i8)) + (i6 & i5)) + this.workingKey[i3 + 3], 5);
        }
        iArr = this.workingKey;
        i8 += iArr[i4 & 63];
        i6 += iArr[i8 & 63];
        i5 += iArr[i6 & 63];
        i4 += iArr[i5 & 63];
        for (i3 = 44; i3 < 64; i3 += 4) {
            i8 = rotateWordLeft(((i8 + ((i4 ^ -1) & i6)) + (i5 & i4)) + this.workingKey[i3], 1);
            i6 = rotateWordLeft(((i6 + ((i8 ^ -1) & i5)) + (i4 & i8)) + this.workingKey[i3 + 1], 2);
            i5 = rotateWordLeft(((i5 + ((i6 ^ -1) & i4)) + (i8 & i6)) + this.workingKey[i3 + 2], 3);
            i4 = rotateWordLeft(((i4 + ((i5 ^ -1) & i8)) + (i6 & i5)) + this.workingKey[i3 + 3], 5);
        }
        bArr2[i2 + 0] = (byte) i8;
        bArr2[i2 + 1] = (byte) (i8 >> 8);
        bArr2[i2 + 2] = (byte) i6;
        bArr2[i2 + 3] = (byte) (i6 >> 8);
        bArr2[i2 + 4] = (byte) i5;
        bArr2[i2 + 5] = (byte) (i5 >> 8);
        bArr2[i2 + 6] = (byte) i4;
        bArr2[i2 + 7] = (byte) (i4 >> 8);
    }

    private int[] generateWorkingKey(byte[] bArr, int i) {
        int i2;
        int[] iArr = new int[128];
        for (i2 = 0; i2 != bArr.length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        int length = bArr.length;
        if (length < 128) {
            i2 = iArr[length - 1];
            int i3 = length;
            length = 0;
            while (true) {
                int i4 = length + 1;
                i2 = piTable[(i2 + iArr[length]) & 255] & 255;
                length = i3 + 1;
                iArr[i3] = i2;
                if (length >= 128) {
                    break;
                }
                i3 = length;
                length = i4;
            }
        }
        length = (i + 7) >> 3;
        int i5 = 128 - length;
        i = piTable[(255 >> ((-i) & 7)) & iArr[i5]] & 255;
        iArr[i5] = i;
        for (i5--; i5 >= 0; i5--) {
            i = piTable[i ^ iArr[i5 + length]] & 255;
            iArr[i5] = i;
        }
        int[] iArr2 = new int[64];
        for (int i6 = 0; i6 != iArr2.length; i6++) {
            i = i6 * 2;
            iArr2[i6] = iArr[i] + (iArr[i + 1] << 8);
        }
        return iArr2;
    }

    private int rotateWordLeft(int i, int i2) {
        i &= 65535;
        return (i >> (16 - i2)) | (i << i2);
    }

    public String getAlgorithmName() {
        return "RC2";
    }

    public int getBlockSize() {
        return 8;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        this.encrypting = z;
        if (cipherParameters instanceof RC2Parameters) {
            RC2Parameters rC2Parameters = (RC2Parameters) cipherParameters;
            this.workingKey = generateWorkingKey(rC2Parameters.getKey(), rC2Parameters.getEffectiveKeyBits());
        } else if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            this.workingKey = generateWorkingKey(key, key.length * 8);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("invalid parameter passed to RC2 init - ");
            stringBuilder.append(cipherParameters.getClass().getName());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public final int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (this.workingKey == null) {
            throw new IllegalStateException("RC2 engine not initialised");
        } else if (i + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + 8 <= bArr2.length) {
            if (this.encrypting) {
                encryptBlock(bArr, i, bArr2, i2);
            } else {
                decryptBlock(bArr, i, bArr2, i2);
            }
            return 8;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
    }
}

package org.bouncycastle.crypto.engines;

import kotlin.jvm.internal.ByteCompanionObject;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;

public class NoekeonEngine implements BlockCipher {
    private static final int SIZE = 16;
    private static final byte[] roundConstants = new byte[]{ByteCompanionObject.MIN_VALUE, (byte) 27, TarConstants.LF_FIFO, (byte) 108, (byte) -40, (byte) -85, (byte) 77, (byte) -102, (byte) 47, (byte) 94, PSSSigner.TRAILER_IMPLICIT, (byte) 99, (byte) -58, (byte) -105, TarConstants.LF_DIR, (byte) 106, (byte) -44};
    private boolean _forEncryption;
    private boolean _initialised = false;
    private final int[] k = new int[4];

    private int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int i3 = i2;
        int bigEndianToInt = Pack.bigEndianToInt(bArr, i);
        int bigEndianToInt2 = Pack.bigEndianToInt(bArr3, i + 4);
        int bigEndianToInt3 = Pack.bigEndianToInt(bArr3, i + 8);
        int bigEndianToInt4 = Pack.bigEndianToInt(bArr3, i + 12);
        int[] iArr = this.k;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        int i8 = 16;
        while (true) {
            int i9 = bigEndianToInt ^ bigEndianToInt3;
            i9 ^= Integers.rotateLeft(i9, 8) ^ Integers.rotateLeft(i9, 24);
            bigEndianToInt ^= i4;
            bigEndianToInt2 = (bigEndianToInt2 ^ i9) ^ i5;
            bigEndianToInt3 ^= i6;
            bigEndianToInt4 = (bigEndianToInt4 ^ i9) ^ i7;
            i9 = bigEndianToInt2 ^ bigEndianToInt4;
            int rotateLeft = (Integers.rotateLeft(i9, 24) ^ Integers.rotateLeft(i9, 8)) ^ i9;
            bigEndianToInt3 ^= rotateLeft;
            bigEndianToInt = (bigEndianToInt ^ rotateLeft) ^ (roundConstants[i8] & 255);
            i8--;
            if (i8 < 0) {
                Pack.intToBigEndian(bigEndianToInt, bArr4, i3);
                Pack.intToBigEndian(bigEndianToInt2, bArr4, i3 + 4);
                Pack.intToBigEndian(bigEndianToInt3, bArr4, i3 + 8);
                Pack.intToBigEndian(bigEndianToInt4, bArr4, i3 + 12);
                return 16;
            }
            bigEndianToInt2 = Integers.rotateLeft(bigEndianToInt2, 1);
            bigEndianToInt3 = Integers.rotateLeft(bigEndianToInt3, 5);
            bigEndianToInt4 = Integers.rotateLeft(bigEndianToInt4, 2);
            bigEndianToInt2 ^= (bigEndianToInt4 ^ -1) & (bigEndianToInt3 ^ -1);
            bigEndianToInt ^= bigEndianToInt3 & bigEndianToInt2;
            bigEndianToInt3 ^= (bigEndianToInt4 ^ bigEndianToInt2) ^ bigEndianToInt;
            bigEndianToInt2 ^= (bigEndianToInt ^ -1) & (bigEndianToInt3 ^ -1);
            bigEndianToInt4 ^= bigEndianToInt3 & bigEndianToInt2;
            bigEndianToInt2 = Integers.rotateLeft(bigEndianToInt2, 31);
            bigEndianToInt3 = Integers.rotateLeft(bigEndianToInt3, 27);
            int rotateLeft2 = Integers.rotateLeft(bigEndianToInt, 30);
            bigEndianToInt = bigEndianToInt4;
            bigEndianToInt4 = rotateLeft2;
        }
    }

    private int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        int i3 = i2;
        int bigEndianToInt = Pack.bigEndianToInt(bArr, i);
        int bigEndianToInt2 = Pack.bigEndianToInt(bArr3, i + 4);
        int bigEndianToInt3 = Pack.bigEndianToInt(bArr3, i + 8);
        int bigEndianToInt4 = Pack.bigEndianToInt(bArr3, i + 12);
        int[] iArr = this.k;
        int i4 = 0;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        while (true) {
            bigEndianToInt ^= roundConstants[i4] & 255;
            int i9 = bigEndianToInt ^ bigEndianToInt3;
            i9 ^= Integers.rotateLeft(i9, 8) ^ Integers.rotateLeft(i9, 24);
            bigEndianToInt ^= i5;
            bigEndianToInt2 = (bigEndianToInt2 ^ i9) ^ i6;
            bigEndianToInt3 ^= i7;
            bigEndianToInt4 = (bigEndianToInt4 ^ i9) ^ i8;
            i9 = bigEndianToInt2 ^ bigEndianToInt4;
            int rotateLeft = (Integers.rotateLeft(i9, 24) ^ Integers.rotateLeft(i9, 8)) ^ i9;
            bigEndianToInt ^= rotateLeft;
            bigEndianToInt3 ^= rotateLeft;
            i4++;
            if (i4 > 16) {
                Pack.intToBigEndian(bigEndianToInt, bArr4, i3);
                Pack.intToBigEndian(bigEndianToInt2, bArr4, i3 + 4);
                Pack.intToBigEndian(bigEndianToInt3, bArr4, i3 + 8);
                Pack.intToBigEndian(bigEndianToInt4, bArr4, i3 + 12);
                return 16;
            }
            bigEndianToInt2 = Integers.rotateLeft(bigEndianToInt2, 1);
            bigEndianToInt3 = Integers.rotateLeft(bigEndianToInt3, 5);
            bigEndianToInt4 = Integers.rotateLeft(bigEndianToInt4, 2);
            bigEndianToInt2 ^= (bigEndianToInt4 ^ -1) & (bigEndianToInt3 ^ -1);
            bigEndianToInt ^= bigEndianToInt3 & bigEndianToInt2;
            bigEndianToInt3 ^= (bigEndianToInt4 ^ bigEndianToInt2) ^ bigEndianToInt;
            bigEndianToInt2 ^= (bigEndianToInt ^ -1) & (bigEndianToInt3 ^ -1);
            bigEndianToInt4 ^= bigEndianToInt3 & bigEndianToInt2;
            bigEndianToInt2 = Integers.rotateLeft(bigEndianToInt2, 31);
            bigEndianToInt3 = Integers.rotateLeft(bigEndianToInt3, 27);
            int rotateLeft2 = Integers.rotateLeft(bigEndianToInt, 30);
            bigEndianToInt = bigEndianToInt4;
            bigEndianToInt4 = rotateLeft2;
        }
    }

    public String getAlgorithmName() {
        return "Noekeon";
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this._forEncryption = z;
            this._initialised = true;
            Pack.bigEndianToInt(((KeyParameter) cipherParameters).getKey(), 0, this.k, 0, 4);
            if (!z) {
                int[] iArr = this.k;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = iArr[2];
                int i4 = i ^ i3;
                i4 ^= Integers.rotateLeft(i4, 8) ^ Integers.rotateLeft(i4, 24);
                i2 ^= i4;
                int i5 = iArr[3] ^ i4;
                i4 = i2 ^ i5;
                i4 ^= Integers.rotateLeft(i4, 8) ^ Integers.rotateLeft(i4, 24);
                i ^= i4;
                i3 ^= i4;
                int[] iArr2 = this.k;
                iArr2[0] = i;
                iArr2[1] = i2;
                iArr2[2] = i3;
                iArr2[3] = i5;
                return;
            }
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid parameter passed to Noekeon init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (!this._initialised) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getAlgorithmName());
            stringBuilder.append(" not initialised");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (i > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 <= bArr2.length - 16) {
            return this._forEncryption ? encryptBlock(bArr, i, bArr2, i2) : decryptBlock(bArr, i, bArr2, i2);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
    }
}

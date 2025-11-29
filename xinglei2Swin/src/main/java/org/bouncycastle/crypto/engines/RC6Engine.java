package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

public class RC6Engine implements BlockCipher {
    private static final int LGW = 5;
    private static final int P32 = -1209970333;
    private static final int Q32 = -1640531527;
    private static final int _noRounds = 20;
    private static final int bytesPerWord = 4;
    private static final int wordSize = 32;
    private int[] _S = null;
    private boolean forEncryption;

    private int bytesToWord(byte[] bArr, int i) {
        int i2 = 0;
        for (int i3 = 3; i3 >= 0; i3--) {
            i2 = (i2 << 8) + (bArr[i3 + i] & 255);
        }
        return i2;
    }

    private int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int bytesToWord = bytesToWord(bArr, i);
        int bytesToWord2 = bytesToWord(bArr, i + 4);
        int bytesToWord3 = bytesToWord(bArr, i + 8);
        int bytesToWord4 = bytesToWord(bArr, i + 12);
        int[] iArr = this._S;
        bytesToWord3 -= iArr[43];
        bytesToWord -= iArr[42];
        i = 20;
        while (i >= 1) {
            int rotateLeft = rotateLeft(((bytesToWord * 2) + 1) * bytesToWord, 5);
            int rotateLeft2 = rotateLeft(((bytesToWord3 * 2) + 1) * bytesToWord3, 5);
            int i3 = i * 2;
            i--;
            int i4 = bytesToWord;
            bytesToWord = rotateRight(bytesToWord4 - this._S[i3], rotateLeft2) ^ rotateLeft;
            bytesToWord4 = bytesToWord3;
            bytesToWord3 = rotateRight(bytesToWord2 - this._S[i3 + 1], rotateLeft) ^ rotateLeft2;
            bytesToWord2 = i4;
        }
        iArr = this._S;
        bytesToWord4 -= iArr[1];
        bytesToWord2 -= iArr[0];
        wordToBytes(bytesToWord, bArr2, i2);
        wordToBytes(bytesToWord2, bArr2, i2 + 4);
        wordToBytes(bytesToWord3, bArr2, i2 + 8);
        wordToBytes(bytesToWord4, bArr2, i2 + 12);
        return 16;
    }

    private int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int bytesToWord = bytesToWord(bArr, i);
        int bytesToWord2 = bytesToWord(bArr, i + 4);
        int bytesToWord3 = bytesToWord(bArr, i + 8);
        int bytesToWord4 = bytesToWord(bArr, i + 12);
        int[] iArr = this._S;
        bytesToWord2 += iArr[0];
        i = bytesToWord4 + iArr[1];
        bytesToWord4 = 1;
        while (bytesToWord4 <= 20) {
            int rotateLeft = rotateLeft(((bytesToWord2 * 2) + 1) * bytesToWord2, 5);
            int rotateLeft2 = rotateLeft(((i * 2) + 1) * i, 5);
            int i3 = bytesToWord4 * 2;
            bytesToWord4++;
            int rotateLeft3 = rotateLeft(bytesToWord3 ^ rotateLeft2, rotateLeft) + this._S[i3 + 1];
            bytesToWord3 = i;
            i = rotateLeft(bytesToWord ^ rotateLeft, rotateLeft2) + this._S[i3];
            bytesToWord = bytesToWord2;
            bytesToWord2 = rotateLeft3;
        }
        int[] iArr2 = this._S;
        bytesToWord3 += iArr2[43];
        wordToBytes(bytesToWord + iArr2[42], bArr2, i2);
        wordToBytes(bytesToWord2, bArr2, i2 + 4);
        wordToBytes(bytesToWord3, bArr2, i2 + 8);
        wordToBytes(i, bArr2, i2 + 12);
        return 16;
    }

    private int rotateLeft(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    private int rotateRight(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private void setKey(byte[] bArr) {
        int length;
        int i;
        int[] iArr;
        int length2 = (bArr.length + 3) / 4;
        int[] iArr2 = new int[(((bArr.length + 4) - 1) / 4)];
        for (length = bArr.length - 1; length >= 0; length--) {
            i = length / 4;
            iArr2[i] = (iArr2[i] << 8) + (bArr[length] & 255);
        }
        this._S = new int[44];
        i = 0;
        this._S[0] = P32;
        int i2 = 1;
        while (true) {
            iArr = this._S;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = iArr[i2 - 1] + Q32;
            i2++;
        }
        i2 = (iArr2.length > iArr.length ? iArr2.length : iArr.length) * 3;
        length = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i < i2) {
            int[] iArr3 = this._S;
            i3 = rotateLeft((iArr3[length] + i3) + i4, 3);
            iArr3[length] = i3;
            i4 = rotateLeft((iArr2[i5] + i3) + i4, i4 + i3);
            iArr2[i5] = i4;
            length = (length + 1) % this._S.length;
            i5 = (i5 + 1) % iArr2.length;
            i++;
        }
    }

    private void wordToBytes(int i, byte[] bArr, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            bArr[i3 + i2] = (byte) i;
            i >>>= 8;
        }
    }

    public String getAlgorithmName() {
        return "RC6";
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            KeyParameter keyParameter = (KeyParameter) cipherParameters;
            this.forEncryption = z;
            setKey(keyParameter.getKey());
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid parameter passed to RC6 init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int blockSize = getBlockSize();
        if (this._S == null) {
            throw new IllegalStateException("RC6 engine not initialised");
        } else if (i + blockSize > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (blockSize + i2 <= bArr2.length) {
            return this.forEncryption ? encryptBlock(bArr, i, bArr2, i2) : decryptBlock(bArr, i, bArr2, i2);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
    }
}

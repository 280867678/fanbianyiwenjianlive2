package org.bouncycastle.crypto.engines;

public final class CAST6Engine extends CAST5Engine {
    protected static final int BLOCK_SIZE = 16;
    protected static final int ROUNDS = 12;
    protected int[] _Km = new int[48];
    protected int[] _Kr = new int[48];
    protected int[] _Tm = new int[192];
    protected int[] _Tr = new int[192];
    private int[] _workingKey = new int[8];

    protected final void CAST_Decipher(int i, int i2, int i3, int i4, int[] iArr) {
        int i5 = i;
        i = 0;
        while (true) {
            int i6 = 6;
            if (i >= 6) {
                break;
            }
            i6 = (11 - i) * 4;
            i3 ^= F1(i4, this._Km[i6], this._Kr[i6]);
            int i7 = i6 + 1;
            i2 ^= F2(i3, this._Km[i7], this._Kr[i7]);
            i7 = i6 + 2;
            i5 ^= F3(i2, this._Km[i7], this._Kr[i7]);
            i6 += 3;
            i4 ^= F1(i5, this._Km[i6], this._Kr[i6]);
            i++;
        }
        while (i6 < 12) {
            i = (11 - i6) * 4;
            i7 = i + 3;
            i4 ^= F1(i5, this._Km[i7], this._Kr[i7]);
            i7 = i + 2;
            i5 ^= F3(i2, this._Km[i7], this._Kr[i7]);
            i7 = i + 1;
            i2 ^= F2(i3, this._Km[i7], this._Kr[i7]);
            i3 ^= F1(i4, this._Km[i], this._Kr[i]);
            i6++;
        }
        iArr[0] = i5;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
    }

    protected final void CAST_Encipher(int i, int i2, int i3, int i4, int[] iArr) {
        int i5 = i;
        i = 0;
        while (true) {
            int i6 = 6;
            if (i >= 6) {
                break;
            }
            i6 = i * 4;
            i3 ^= F1(i4, this._Km[i6], this._Kr[i6]);
            int i7 = i6 + 1;
            i2 ^= F2(i3, this._Km[i7], this._Kr[i7]);
            i7 = i6 + 2;
            i5 ^= F3(i2, this._Km[i7], this._Kr[i7]);
            i6 += 3;
            i4 ^= F1(i5, this._Km[i6], this._Kr[i6]);
            i++;
        }
        while (i6 < 12) {
            i = i6 * 4;
            i7 = i + 3;
            i4 ^= F1(i5, this._Km[i7], this._Kr[i7]);
            i7 = i + 2;
            i5 ^= F3(i2, this._Km[i7], this._Kr[i7]);
            i7 = i + 1;
            i2 ^= F2(i3, this._Km[i7], this._Kr[i7]);
            i3 ^= F1(i4, this._Km[i], this._Kr[i]);
            i6++;
        }
        iArr[0] = i5;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
    }

    protected int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int[] iArr = new int[4];
        CAST_Decipher(BytesTo32bits(bArr, i), BytesTo32bits(bArr, i + 4), BytesTo32bits(bArr, i + 8), BytesTo32bits(bArr, i + 12), iArr);
        Bits32ToBytes(iArr[0], bArr2, i2);
        Bits32ToBytes(iArr[1], bArr2, i2 + 4);
        Bits32ToBytes(iArr[2], bArr2, i2 + 8);
        Bits32ToBytes(iArr[3], bArr2, i2 + 12);
        return 16;
    }

    protected int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int[] iArr = new int[4];
        CAST_Encipher(BytesTo32bits(bArr, i), BytesTo32bits(bArr, i + 4), BytesTo32bits(bArr, i + 8), BytesTo32bits(bArr, i + 12), iArr);
        Bits32ToBytes(iArr[0], bArr2, i2);
        Bits32ToBytes(iArr[1], bArr2, i2 + 4);
        Bits32ToBytes(iArr[2], bArr2, i2 + 8);
        Bits32ToBytes(iArr[3], bArr2, i2 + 12);
        return 16;
    }

    public String getAlgorithmName() {
        return "CAST6";
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
    }

    protected void setKey(byte[] bArr) {
        int i;
        CAST5Engine cAST5Engine = this;
        Object obj = bArr;
        int i2 = 0;
        int i3 = 1518500249;
        int i4 = 19;
        while (i2 < 24) {
            int i5 = i4;
            i4 = i3;
            for (i3 = 0; i3 < 8; i3++) {
                int i6 = (i2 * 8) + i3;
                cAST5Engine._Tm[i6] = i4;
                i4 += 1859775393;
                cAST5Engine._Tr[i6] = i5;
                i5 = (i5 + 17) & 31;
            }
            i2++;
            i3 = i4;
            i4 = i5;
        }
        Object obj2 = new byte[64];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        for (i = 0; i < 8; i++) {
            cAST5Engine._workingKey[i] = BytesTo32bits(obj2, i * 4);
        }
        for (i = 0; i < 12; i++) {
            i2 = i * 2;
            i3 = i2 * 8;
            int[] iArr = cAST5Engine._workingKey;
            iArr[6] = iArr[6] ^ F1(iArr[7], cAST5Engine._Tm[i3], cAST5Engine._Tr[i3]);
            iArr = cAST5Engine._workingKey;
            int i7 = i3 + 1;
            iArr[5] = iArr[5] ^ F2(iArr[6], cAST5Engine._Tm[i7], cAST5Engine._Tr[i7]);
            iArr = cAST5Engine._workingKey;
            int i8 = i3 + 2;
            iArr[4] = iArr[4] ^ F3(iArr[5], cAST5Engine._Tm[i8], cAST5Engine._Tr[i8]);
            iArr = cAST5Engine._workingKey;
            int i9 = i3 + 3;
            iArr[3] = F1(iArr[4], cAST5Engine._Tm[i9], cAST5Engine._Tr[i9]) ^ iArr[3];
            iArr = cAST5Engine._workingKey;
            i9 = i3 + 4;
            iArr[2] = F2(iArr[3], cAST5Engine._Tm[i9], cAST5Engine._Tr[i9]) ^ iArr[2];
            iArr = cAST5Engine._workingKey;
            i9 = i3 + 5;
            iArr[1] = F3(iArr[2], cAST5Engine._Tm[i9], cAST5Engine._Tr[i9]) ^ iArr[1];
            iArr = cAST5Engine._workingKey;
            i8 = i3 + 6;
            iArr[0] = iArr[0] ^ F1(iArr[1], cAST5Engine._Tm[i8], cAST5Engine._Tr[i8]);
            iArr = cAST5Engine._workingKey;
            i3 += 7;
            iArr[7] = F2(iArr[0], cAST5Engine._Tm[i3], cAST5Engine._Tr[i3]) ^ iArr[7];
            i2 = (i2 + 1) * 8;
            int[] iArr2 = cAST5Engine._workingKey;
            iArr2[6] = iArr2[6] ^ F1(iArr2[7], cAST5Engine._Tm[i2], cAST5Engine._Tr[i2]);
            iArr2 = cAST5Engine._workingKey;
            i7 = i2 + 1;
            iArr2[5] = iArr2[5] ^ F2(iArr2[6], cAST5Engine._Tm[i7], cAST5Engine._Tr[i7]);
            iArr2 = cAST5Engine._workingKey;
            i8 = i2 + 2;
            iArr2[4] = iArr2[4] ^ F3(iArr2[5], cAST5Engine._Tm[i8], cAST5Engine._Tr[i8]);
            iArr2 = cAST5Engine._workingKey;
            i8 = i2 + 3;
            iArr2[3] = F1(iArr2[4], cAST5Engine._Tm[i8], cAST5Engine._Tr[i8]) ^ iArr2[3];
            iArr2 = cAST5Engine._workingKey;
            i8 = i2 + 4;
            iArr2[2] = F2(iArr2[3], cAST5Engine._Tm[i8], cAST5Engine._Tr[i8]) ^ iArr2[2];
            iArr2 = cAST5Engine._workingKey;
            i7 = i2 + 5;
            iArr2[1] = F3(iArr2[2], cAST5Engine._Tm[i7], cAST5Engine._Tr[i7]) ^ iArr2[1];
            iArr2 = cAST5Engine._workingKey;
            i7 = i2 + 6;
            iArr2[0] = iArr2[0] ^ F1(iArr2[1], cAST5Engine._Tm[i7], cAST5Engine._Tr[i7]);
            iArr2 = cAST5Engine._workingKey;
            i2 += 7;
            iArr2[7] = F2(iArr2[0], cAST5Engine._Tm[i2], cAST5Engine._Tr[i2]) ^ iArr2[7];
            int[] iArr3 = cAST5Engine._Kr;
            i3 = i * 4;
            iArr = cAST5Engine._workingKey;
            iArr3[i3] = iArr[0] & 31;
            int i10 = i3 + 1;
            iArr3[i10] = iArr[2] & 31;
            int i11 = i3 + 2;
            iArr3[i11] = iArr[4] & 31;
            i7 = i3 + 3;
            iArr3[i7] = iArr[6] & 31;
            iArr3 = cAST5Engine._Km;
            iArr3[i3] = iArr[7];
            iArr3[i10] = iArr[5];
            iArr3[i11] = iArr[3];
            iArr3[i7] = iArr[1];
        }
    }
}

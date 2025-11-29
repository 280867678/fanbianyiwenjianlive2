package com.example.websocket.com.neovisionaries.ws.client;

/* loaded from: classes.dex */
public class Huffman {
    public final int mMaxCodeLen;
    public final int[] mMaxCodeValsFromCodeLen;
    public final int mMinCodeLen;
    public final int[] mSymsFromCodeVal;

    public Huffman(int[] iArr) {
        this.mMinCodeLen = Math.max(Misc.min(iArr), 1);
        this.mMaxCodeLen = Misc.max(iArr);
        Object[] objArr = new Object[2];
        this.mMaxCodeValsFromCodeLen = createMaxCodeValsFromCodeLen(createCountsFromCodeLen(iArr, this.mMaxCodeLen), this.mMaxCodeLen, objArr);
        this.mSymsFromCodeVal = createSymsFromCodeVal(iArr, (int[]) objArr[0], ((Integer) objArr[1]).intValue());
    }

    public static int[] createCountsFromCodeLen(int[] iArr, int i2) {
        int[] iArr2 = new int[i2 + 1];
        for (int i3 : iArr) {
            iArr2[i3] = iArr2[i3] + 1;
        }
        return iArr2;
    }

    public static int[] createIntArray(int i2, int i3) {
        int[] iArr = new int[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i4] = i3;
        }
        return iArr;
    }

    public static int[] createMaxCodeValsFromCodeLen(int[] iArr, int i2, Object[] objArr) {
        int i3 = i2 + 1;
        int[] createIntArray = createIntArray(i3, -1);
        iArr[0] = 0;
        int[] iArr2 = new int[i3];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iArr.length; i6++) {
            i5 = (i5 + iArr[i6 - 1]) << 1;
            iArr2[i6] = i5;
            i4 = (iArr[i6] + i5) - 1;
            createIntArray[i6] = i4;
        }
        objArr[0] = iArr2;
        objArr[1] = Integer.valueOf(i4);
        return createIntArray;
    }

    public static int[] createSymsFromCodeVal(int[] iArr, int[] iArr2, int i2) {
        int[] iArr3 = new int[i2 + 1];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            if (i4 != 0) {
                int i5 = iArr2[i4];
                iArr2[i4] = i5 + 1;
                iArr3[i5] = i3;
            }
        }
        return iArr3;
    }

    public int readSym(ByteArray byteArray, int[] iArr) throws FormatException {
        int huffmanBits;
        for (int i2 = this.mMinCodeLen; i2 <= this.mMaxCodeLen; i2++) {
            int i3 = this.mMaxCodeValsFromCodeLen[i2];
            if (i3 >= 0 && i3 >= (huffmanBits = byteArray.getHuffmanBits(iArr[0], i2))) {
                int i4 = this.mSymsFromCodeVal[huffmanBits];
                iArr[0] = iArr[0] + i2;
                return i4;
            }
        }
        throw new FormatException(String.format("[%s] Bad code at the bit index '%d'.", getClass().getSimpleName(), Integer.valueOf(iArr[0])));
    }
}

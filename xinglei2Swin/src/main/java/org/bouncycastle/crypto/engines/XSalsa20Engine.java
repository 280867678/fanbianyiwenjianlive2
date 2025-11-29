package org.bouncycastle.crypto.engines;

import org.bouncycastle.util.Pack;

public class XSalsa20Engine extends Salsa20Engine {
    public String getAlgorithmName() {
        return "XSalsa20";
    }

    protected int getNonceSize() {
        return 24;
    }

    protected void setKey(byte[] bArr, byte[] bArr2) {
        StringBuilder stringBuilder;
        if (bArr == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(getAlgorithmName());
            stringBuilder.append(" doesn't support re-init with null key");
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (bArr.length == 32) {
            super.setKey(bArr, bArr2);
            Pack.littleEndianToInt(bArr2, 8, this.engineState, 8, 2);
            int[] iArr = this.engineState;
            int[] iArr2 = new int[iArr.length];
            Salsa20Engine.salsaCore(20, iArr, iArr2);
            iArr = this.engineState;
            iArr[1] = iArr2[0] - iArr[0];
            iArr[2] = iArr2[5] - iArr[5];
            iArr[3] = iArr2[10] - iArr[10];
            iArr[4] = iArr2[15] - iArr[15];
            iArr[11] = iArr2[6] - iArr[6];
            iArr[12] = iArr2[7] - iArr[7];
            iArr[13] = iArr2[8] - iArr[8];
            iArr[14] = iArr2[9] - iArr[9];
            Pack.littleEndianToInt(bArr2, 16, iArr, 6, 2);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(getAlgorithmName());
            stringBuilder.append(" requires a 256 bit key");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}

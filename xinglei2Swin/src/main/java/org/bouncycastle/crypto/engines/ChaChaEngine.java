package org.bouncycastle.crypto.engines;

import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;

public class ChaChaEngine extends Salsa20Engine {
    public ChaChaEngine(int i) {
        super(i);
    }

    public static void chachaCore(int i, int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i2 = 16;
        if (iArr3.length != 16) {
            throw new IllegalArgumentException();
        } else if (iArr4.length != 16) {
            throw new IllegalArgumentException();
        } else if (i % 2 == 0) {
            int i3 = 0;
            int i4 = iArr3[0];
            int i5 = iArr3[1];
            int i6 = iArr3[2];
            int i7 = iArr3[3];
            int i8 = iArr3[4];
            int i9 = iArr3[5];
            int i10 = iArr3[6];
            int i11 = 7;
            int i12 = iArr3[7];
            int i13 = 8;
            int i14 = iArr3[8];
            int i15 = iArr3[9];
            int i16 = iArr3[10];
            int i17 = iArr3[11];
            int i18 = 12;
            int i19 = iArr3[12];
            int i20 = iArr3[13];
            int i21 = iArr3[14];
            int i22 = iArr3[15];
            int i23 = i21;
            i21 = i20;
            i20 = i19;
            i19 = i17;
            i17 = i16;
            i16 = i15;
            i15 = i14;
            i14 = i12;
            i12 = i10;
            i10 = i9;
            i9 = i8;
            i8 = i7;
            i7 = i6;
            i6 = i5;
            i5 = i4;
            i4 = i;
            while (i4 > 0) {
                i5 += i9;
                int rotateLeft = Integers.rotateLeft(i20 ^ i5, i2);
                i15 += rotateLeft;
                i9 = Integers.rotateLeft(i9 ^ i15, i18);
                i5 += i9;
                rotateLeft = Integers.rotateLeft(rotateLeft ^ i5, i13);
                i15 += rotateLeft;
                i9 = Integers.rotateLeft(i9 ^ i15, i11);
                i6 += i10;
                int rotateLeft2 = Integers.rotateLeft(i21 ^ i6, i2);
                i16 += rotateLeft2;
                int rotateLeft3 = Integers.rotateLeft(i10 ^ i16, i18);
                i6 += rotateLeft3;
                rotateLeft2 = Integers.rotateLeft(rotateLeft2 ^ i6, i13);
                i16 += rotateLeft2;
                rotateLeft3 = Integers.rotateLeft(rotateLeft3 ^ i16, i11);
                i7 += i12;
                i3 = Integers.rotateLeft(i23 ^ i7, i2);
                i17 += i3;
                i2 = Integers.rotateLeft(i12 ^ i17, i18);
                i7 += i2;
                i3 = Integers.rotateLeft(i3 ^ i7, i13);
                i17 += i3;
                i2 = Integers.rotateLeft(i2 ^ i17, i11);
                i8 += i14;
                i11 = Integers.rotateLeft(i22 ^ i8, 16);
                i19 += i11;
                i13 = Integers.rotateLeft(i14 ^ i19, i18);
                i8 += i13;
                i11 = Integers.rotateLeft(i11 ^ i8, 8);
                i19 += i11;
                i18 = Integers.rotateLeft(i13 ^ i19, 7);
                i5 += rotateLeft3;
                i13 = Integers.rotateLeft(i11 ^ i5, 16);
                i17 += i13;
                rotateLeft3 = Integers.rotateLeft(rotateLeft3 ^ i17, 12);
                i5 += rotateLeft3;
                i22 = Integers.rotateLeft(i13 ^ i5, 8);
                i17 += i22;
                i10 = Integers.rotateLeft(rotateLeft3 ^ i17, 7);
                i6 += i2;
                rotateLeft3 = Integers.rotateLeft(rotateLeft ^ i6, 16);
                i19 += rotateLeft3;
                i2 = Integers.rotateLeft(i2 ^ i19, 12);
                i6 += i2;
                i20 = Integers.rotateLeft(rotateLeft3 ^ i6, 8);
                i19 += i20;
                i12 = Integers.rotateLeft(i2 ^ i19, 7);
                i7 += i18;
                i2 = Integers.rotateLeft(rotateLeft2 ^ i7, 16);
                i15 += i2;
                rotateLeft3 = Integers.rotateLeft(i18 ^ i15, 12);
                i7 += rotateLeft3;
                i21 = Integers.rotateLeft(i2 ^ i7, 8);
                i15 += i21;
                i14 = Integers.rotateLeft(rotateLeft3 ^ i15, 7);
                i8 += i9;
                i2 = 16;
                i3 = Integers.rotateLeft(i3 ^ i8, 16);
                i16 += i3;
                rotateLeft3 = Integers.rotateLeft(i9 ^ i16, 12);
                i8 += rotateLeft3;
                i23 = Integers.rotateLeft(i3 ^ i8, 8);
                i16 += i23;
                i9 = Integers.rotateLeft(rotateLeft3 ^ i16, 7);
                i4 -= 2;
                i3 = 0;
                i18 = 12;
                i13 = 8;
                i11 = 7;
            }
            iArr4[i3] = i5 + iArr3[i3];
            iArr4[1] = i6 + iArr3[1];
            iArr4[2] = i7 + iArr3[2];
            iArr4[3] = i8 + iArr3[3];
            iArr4[4] = i9 + iArr3[4];
            iArr4[5] = i10 + iArr3[5];
            iArr4[6] = i12 + iArr3[6];
            iArr4[7] = i14 + iArr3[7];
            iArr4[8] = i15 + iArr3[8];
            iArr4[9] = i16 + iArr3[9];
            iArr4[10] = i17 + iArr3[10];
            iArr4[11] = i19 + iArr3[11];
            iArr4[12] = i20 + iArr3[12];
            iArr4[13] = i21 + iArr3[13];
            iArr4[14] = i23 + iArr3[14];
            iArr4[15] = i22 + iArr3[15];
        } else {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
    }

    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[12] + 1;
        iArr[12] = i;
        if (i == 0) {
            iArr[13] = iArr[13] + 1;
        }
    }

    protected void advanceCounter(long j) {
        int[] iArr;
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            iArr = this.engineState;
            iArr[13] = iArr[13] + i;
        }
        iArr = this.engineState;
        int i3 = iArr[12];
        iArr[12] = iArr[12] + i2;
        if (i3 != 0 && iArr[12] < i3) {
            iArr[13] = iArr[13] + 1;
        }
    }

    protected void generateKeyStream(byte[] bArr) {
        chachaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, bArr, 0);
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChaCha");
        stringBuilder.append(this.rounds);
        return stringBuilder.toString();
    }

    protected long getCounter() {
        int[] iArr = this.engineState;
        return (((long) iArr[13]) << 32) | (((long) iArr[12]) & BodyPartID.bodyIdMax);
    }

    protected void resetCounter() {
        int[] iArr = this.engineState;
        iArr[13] = 0;
        iArr[12] = 0;
    }

    protected void retreatCounter() {
        int[] iArr = this.engineState;
        if (iArr[12] == 0) {
            if (iArr[13] == 0) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        iArr = this.engineState;
        int i = iArr[12] - 1;
        iArr[12] = i;
        if (i == -1) {
            iArr[13] = iArr[13] - 1;
        }
    }

    protected void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        String str = "attempt to reduce counter past zero.";
        if (i != 0) {
            int[] iArr = this.engineState;
            if ((((long) iArr[13]) & BodyPartID.bodyIdMax) >= (((long) i) & BodyPartID.bodyIdMax)) {
                iArr[13] = iArr[13] - i;
            } else {
                throw new IllegalStateException(str);
            }
        }
        int[] iArr2 = this.engineState;
        if ((((long) iArr2[12]) & BodyPartID.bodyIdMax) >= (BodyPartID.bodyIdMax & ((long) i2))) {
            iArr2[12] = iArr2[12] - i2;
        } else if (iArr2[13] != 0) {
            iArr2[13] = iArr2[13] - 1;
            iArr2[12] = iArr2[12] - i2;
        } else {
            throw new IllegalStateException(str);
        }
    }

    protected void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16) {
                if (bArr.length != 32) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(getAlgorithmName());
                    stringBuilder.append(" requires 128 bit or 256 bit key");
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            packTauOrSigma(bArr.length, this.engineState, 0);
            Pack.littleEndianToInt(bArr, 0, this.engineState, 4, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 8, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 14, 2);
    }
}

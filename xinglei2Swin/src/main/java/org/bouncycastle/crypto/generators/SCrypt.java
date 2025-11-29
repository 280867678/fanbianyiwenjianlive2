package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.engines.Salsa20Engine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;

public class SCrypt {
    private SCrypt() {
    }

    private static void BlockMix(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i) {
        System.arraycopy(iArr, iArr.length - 16, iArr2, 0, 16);
        int length = iArr.length >>> 1;
        int i2 = 0;
        int i3 = 0;
        for (i *= 2; i > 0; i--) {
            Xor(iArr2, iArr, i2, iArr3);
            Salsa20Engine.salsaCore(8, iArr3, iArr2);
            System.arraycopy(iArr2, 0, iArr4, i3, 16);
            i3 = (length + i2) - i3;
            i2 += 16;
        }
    }

    private static void Clear(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    private static void Clear(int[] iArr) {
        if (iArr != null) {
            Arrays.fill(iArr, 0);
        }
    }

    private static void ClearAll(int[][] iArr) {
        for (int[] Clear : iArr) {
            Clear(Clear);
        }
    }

    private static byte[] MFcrypt(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        int i5 = i2 * 128;
        bArr2 = SingleIterationPBKDF2(bArr, bArr2, i3 * i5);
        int[] iArr = null;
        try {
            int length = bArr2.length >>> 2;
            iArr = new int[length];
            Pack.littleEndianToInt(bArr2, 0, iArr);
            int i6 = i * i2;
            int i7 = 0;
            while (i - i7 > 2 && i6 > 1024) {
                i7++;
                i6 >>>= 1;
            }
            i5 >>>= 2;
            for (int i8 = 0; i8 < length; i8 += i5) {
                SMix(iArr, i8, i, i7, i2);
            }
            Pack.intToLittleEndian(iArr, bArr2, 0);
            bArr = SingleIterationPBKDF2(bArr, bArr2, i4);
            return bArr;
        } finally {
            Clear(bArr2);
            Clear(iArr);
        }
    }

    private static void SMix(int[] iArr, int i, int i2, int i3, int i4) {
        int i5 = i;
        int i6 = i2;
        int i7 = i4;
        int i8 = i6 >>> i3;
        int i9 = 1 << i3;
        int i10 = i8 - 1;
        int numberOfTrailingZeros = Integers.numberOfTrailingZeros(i2) - i3;
        int i11 = i7 * 32;
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        Object obj = new int[i11];
        Object obj2 = new int[i11];
        int[][] iArr4 = new int[i9][];
        try {
            int i12;
            System.arraycopy(iArr, i5, obj2, 0, i11);
            int i13 = 0;
            while (i13 < i9) {
                int i14;
                Object obj3 = new int[(i8 * i11)];
                iArr4[i13] = obj3;
                int i15 = i9;
                i12 = 0;
                i9 = 0;
                while (i9 < i8) {
                    i14 = i8;
                    System.arraycopy(obj2, 0, obj3, i12, i11);
                    i12 += i11;
                    BlockMix(obj2, iArr2, iArr3, obj, i7);
                    System.arraycopy(obj, 0, obj3, i12, i11);
                    i12 += i11;
                    BlockMix(obj, iArr2, iArr3, obj2, i7);
                    i9 += 2;
                    i8 = i14;
                }
                i14 = i8;
                i13++;
                int[] iArr5 = iArr;
                i9 = i15;
            }
            i12 = i6 - 1;
            for (i8 = 0; i8 < i6; i8++) {
                int i16 = obj2[i11 - 16] & i12;
                System.arraycopy(iArr4[i16 >>> numberOfTrailingZeros], (i16 & i10) * i11, obj, 0, i11);
                Xor(obj, obj2, 0, obj);
                BlockMix(obj, iArr2, iArr3, obj2, i7);
            }
            System.arraycopy(obj2, 0, iArr, i5, i11);
            ClearAll(iArr4);
            ClearAll(new int[][]{obj2, iArr2, iArr3, obj});
        } catch (Throwable th) {
            ClearAll(iArr4);
            ClearAll(new int[][]{obj2, iArr2, iArr3, obj});
        }
    }

    private static byte[] SingleIterationPBKDF2(byte[] bArr, byte[] bArr2, int i) {
        PBEParametersGenerator pKCS5S2ParametersGenerator = new PKCS5S2ParametersGenerator(new SHA256Digest());
        pKCS5S2ParametersGenerator.init(bArr, bArr2, 1);
        return ((KeyParameter) pKCS5S2ParametersGenerator.generateDerivedMacParameters(i * 8)).getKey();
    }

    private static void Xor(int[] iArr, int[] iArr2, int i, int[] iArr3) {
        for (int length = iArr3.length - 1; length >= 0; length--) {
            iArr3[length] = iArr[length] ^ iArr2[i + length];
        }
    }

    public static byte[] generate(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if (bArr == null) {
            throw new IllegalArgumentException("Passphrase P must be provided.");
        } else if (bArr2 == null) {
            throw new IllegalArgumentException("Salt S must be provided.");
        } else if (i <= 1 || !isPowerOf2(i)) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and a power of 2");
        } else {
            if (i2 == 1) {
                if (i >= 65536) {
                    throw new IllegalArgumentException("Cost parameter N must be > 1 and < 65536.");
                }
            }
            if (i2 >= 1) {
                int i5 = Integer.MAX_VALUE / ((i2 * 128) * 8);
                if (i3 < 1 || i3 > i5) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Parallelisation parameter p must be >= 1 and <= ");
                    stringBuilder.append(i5);
                    stringBuilder.append(" (based on block size r of ");
                    stringBuilder.append(i2);
                    stringBuilder.append(")");
                    throw new IllegalArgumentException(stringBuilder.toString());
                } else if (i4 >= 1) {
                    return MFcrypt(bArr, bArr2, i, i2, i3, i4);
                } else {
                    throw new IllegalArgumentException("Generated key length dkLen must be >= 1.");
                }
            }
            throw new IllegalArgumentException("Block size r must be >= 1.");
        }
    }

    private static boolean isPowerOf2(int i) {
        return (i & (i + -1)) == 0;
    }
}

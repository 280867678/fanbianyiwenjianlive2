package com.google.zxing.pdf417.decoder;

import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.pdf417.PDF417Common;
import java.lang.reflect.Array;

/* loaded from: classes5.dex */
final class PDF417CodewordDecoder {
    private static final float[][] RATIOS_TABLE = (float[][]) Array.newInstance(float.class, new int[]{PDF417Common.SYMBOL_TABLE.length, 8});

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException
        */
    static {
        /*
            int[] r0 = com.google.zxing.pdf417.PDF417Common.SYMBOL_TABLE
            int r0 = r0.length
            r1 = 8
            int[] r0 = new int[]{r0, r1}
            java.lang.Class<float> r2 = float.class
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r2, r0)
            float[][] r0 = (float[][]) r0
            com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.RATIOS_TABLE = r0
            r0 = 0
            r2 = 0
        L15:
            int[] r3 = com.google.zxing.pdf417.PDF417Common.SYMBOL_TABLE
            int r4 = r3.length
            if (r2 >= r4) goto L42
            r3 = r3[r2]
            r4 = r3 & 1
            r5 = r4
            r4 = r3
            r3 = 0
        L21:
            if (r3 >= r1) goto L3f
            r6 = 0
        L24:
            r7 = r4 & 1
            if (r7 != r5) goto L2e
            r7 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 + r7
            int r4 = r4 >> 1
            goto L24
        L2e:
            float[][] r5 = com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.RATIOS_TABLE
            r5 = r5[r2]
            int r8 = 8 - r3
            int r8 = r8 + (-1)
            r9 = 1099431936(0x41880000, float:17.0)
            float r6 = r6 / r9
            r5[r8] = r6
            int r3 = r3 + 1
            r5 = r7
            goto L21
        L3f:
            int r2 = r2 + 1
            goto L15
        L42:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.PDF417CodewordDecoder.<clinit>():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getDecodedValue(int[] iArr) {
        int decodedCodewordValue = getDecodedCodewordValue(sampleBitCounts(iArr));
        return decodedCodewordValue != -1 ? decodedCodewordValue : getClosestDecodedValue(iArr);
    }

    private static int[] sampleBitCounts(int[] iArr) {
        float sum = MathUtils.sum(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            if (iArr[i2] + i <= (sum / 34.0f) + ((i3 * sum) / 17.0f)) {
                i += iArr[i2];
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }

    private static int getDecodedCodewordValue(int[] iArr) {
        int bitValue = getBitValue(iArr);
        if (PDF417Common.getCodeword(bitValue) == -1) {
            return -1;
        }
        return bitValue;
    }

    private static int getBitValue(int[] iArr) {
        long j = 0;
        int i = 0;
        while (i < iArr.length) {
            long j2 = j;
            for (int i2 = 0; i2 < iArr[i]; i2++) {
                int i3 = 1;
                long j3 = j2 << 1;
                if (i % 2 != 0) {
                    i3 = 0;
                }
                j2 = j3 | i3;
            }
            i++;
            j = j2;
        }
        return (int) j;
    }

    private static int getClosestDecodedValue(int[] iArr) {
        int sum = MathUtils.sum(iArr);
        float[] fArr = new float[8];
        if (sum > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / sum;
            }
        }
        int i2 = -1;
        int i3 = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            float[][] fArr2 = RATIOS_TABLE;
            if (i3 >= fArr2.length) {
                return i2;
            }
            float[] fArr3 = fArr2[i3];
            float f2 = 0.0f;
            for (int i4 = 0; i4 < 8; i4++) {
                float f3 = fArr3[i4] - fArr[i4];
                f2 += f3 * f3;
                if (f2 >= f) {
                    break;
                }
            }
            if (f2 < f) {
                i2 = PDF417Common.SYMBOL_TABLE[i3];
                f = f2;
            }
            i3++;
        }
    }
}

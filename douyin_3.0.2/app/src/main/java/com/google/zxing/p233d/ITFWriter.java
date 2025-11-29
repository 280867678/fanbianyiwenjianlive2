package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.o */
/* loaded from: classes.dex */
public final class ITFWriter extends OneDimensionalCodeWriter {

    /* renamed from: c */
    private static final int f24115c = 3;

    /* renamed from: d */
    private static final int f24116d = 1;

    /* renamed from: a */
    private static final int[] f24113a = {1, 1, 1, 1};

    /* renamed from: b */
    private static final int[] f24114b = {3, 1, 1};

    /* renamed from: e */
    private static final int[][] f24117e = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // com.google.zxing.p233d.OneDimensionalCodeWriter, com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.ITF) {
            return super.mo12404a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.p233d.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo12858a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        } else if (length <= 80) {
            boolean[] zArr = new boolean[(length * 9) + 9];
            int b = m12856b(zArr, 0, f24113a, true);
            for (int i = 0; i < length; i += 2) {
                int digit = Character.digit(str.charAt(i), 10);
                int digit2 = Character.digit(str.charAt(i + 1), 10);
                int[] iArr = new int[10];
                for (int i2 = 0; i2 < 5; i2++) {
                    int i3 = i2 * 2;
                    int[][] iArr2 = f24117e;
                    iArr[i3] = iArr2[digit][i2];
                    iArr[i3 + 1] = iArr2[digit2][i2];
                }
                b += m12856b(zArr, b, iArr, true);
            }
            m12856b(zArr, b, f24114b, true);
            return zArr;
        } else {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
    }
}

package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.s */
/* loaded from: classes.dex */
public abstract class OneDimensionalCodeWriter implements Writer {
    /* renamed from: a */
    public int mo12832a() {
        return 10;
    }

    /* renamed from: a */
    public abstract boolean[] mo12858a(String str);

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public final BitMatrix mo12405a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo12404a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        } else {
            int a = mo12832a();
            if (map != null && map.containsKey(EncodeHintType.MARGIN)) {
                a = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
            }
            return m12857a(mo12858a(str), i, i2, a);
        }
    }

    /* renamed from: a */
    private static BitMatrix m12857a(boolean[] zArr, int i, int i2, int i3) {
        int length = zArr.length;
        int i4 = i3 + length;
        int max = Math.max(i, i4);
        int max2 = Math.max(1, i2);
        int i5 = max / i4;
        BitMatrix bVar = new BitMatrix(max, max2);
        int i6 = (max - (length * i5)) / 2;
        int i7 = 0;
        while (i7 < length) {
            if (zArr[i7]) {
                bVar.m13103a(i6, 0, i5, max2);
            }
            i7++;
            i6 += i5;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static int m12856b(boolean[] zArr, int i, int[] iArr, boolean z) {
        int length = iArr.length;
        int i2 = i;
        boolean z2 = z;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            for (int i6 = 0; i6 < i5; i6++) {
                i2++;
                zArr[i2] = z2;
            }
            i4 += i5;
            z2 = !z2;
            i3++;
            i2 = i2;
        }
        return i4;
    }
}

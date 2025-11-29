package com.google.zxing.oned;

import com.google.zxing.AbstractC7116n;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.oned.r */
/* loaded from: classes4.dex */
public abstract class AbstractC7135r implements AbstractC7116n {

    /* renamed from: a */
    private static final Pattern f23496a = Pattern.compile("[0-9]+");

    /* renamed from: a */
    public int mo46361a() {
        return 10;
    }

    /* renamed from: a */
    public abstract boolean[] mo46492a(String str);

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public final C7061b mo46071a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo46070a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        } else {
            int a = mo46361a();
            if (map != null && map.containsKey(EncodeHintType.MARGIN)) {
                a = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
            }
            return m46491a(mo46492a(str), i, i2, a);
        }
    }

    /* renamed from: a */
    private static C7061b m46491a(boolean[] zArr, int i, int i2, int i3) {
        int length = zArr.length;
        int i4 = i3 + length;
        int max = Math.max(i, i4);
        int max2 = Math.max(1, i2);
        int i5 = max / i4;
        C7061b bVar = new C7061b(max, max2);
        int i6 = (max - (length * i5)) / 2;
        int i7 = 0;
        while (i7 < length) {
            if (zArr[i7]) {
                bVar.m46792a(i6, 0, i5, max2);
            }
            i7++;
            i6 += i5;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static void m46489c(String str) {
        if (!f23496a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static int m46490b(boolean[] zArr, int i, int[] iArr, boolean z) {
        int length = iArr.length;
        int i2 = i;
        boolean z2 = z;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            int i6 = i2;
            for (int i7 = 0; i7 < i5; i7++) {
                i6++;
                zArr[i6] = z2;
            }
            i4 += i5;
            z2 = !z2;
            i3++;
            i2 = i6;
        }
        return i4;
    }
}

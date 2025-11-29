package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import java.util.Map;

/* renamed from: com.google.zxing.oned.i */
/* loaded from: classes4.dex */
public final class C7126i extends AbstractC7170y {

    /* renamed from: a */
    private static final int f23472a = 95;

    @Override // com.google.zxing.oned.AbstractC7135r, com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.mo46070a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.AbstractC7135r
    /* renamed from: a */
    public boolean[] mo46492a(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + AbstractC7169x.m46362b(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else if (length == 13) {
            try {
                if (!AbstractC7169x.m46363a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
        }
        m46489c(str);
        int i = C7125h.f23470a[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int b = m46490b(zArr, 0, AbstractC7169x.f23596b, true) + 0;
        for (int i2 = 1; i2 <= 6; i2++) {
            int digit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                digit += 10;
            }
            b += m46490b(zArr, b, AbstractC7169x.f23600f[digit], false);
        }
        int b2 = b + m46490b(zArr, b, AbstractC7169x.f23597c, false);
        for (int i3 = 7; i3 <= 12; i3++) {
            b2 += m46490b(zArr, b2, AbstractC7169x.f23599e[Character.digit(str.charAt(i3), 10)], true);
        }
        m46490b(zArr, b2, AbstractC7169x.f23596b, true);
        return zArr;
    }
}

package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import java.util.Map;

/* renamed from: com.google.zxing.oned.aa */
/* loaded from: classes4.dex */
public final class C7118aa extends AbstractC7170y {

    /* renamed from: a */
    private static final int f23436a = 51;

    @Override // com.google.zxing.oned.AbstractC7135r, com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.UPC_E) {
            return super.mo46070a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.AbstractC7135r
    /* renamed from: a */
    public boolean[] mo46492a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC7169x.m46362b(C7171z.m46355b(str));
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else if (length == 8) {
            try {
                if (!AbstractC7169x.m46363a((CharSequence) C7171z.m46355b(str))) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
        }
        m46489c(str);
        int digit = Character.digit(str.charAt(0), 10);
        if (digit == 0 || digit == 1) {
            int i = C7171z.f23605a[digit][Character.digit(str.charAt(7), 10)];
            boolean[] zArr = new boolean[51];
            int b = m46490b(zArr, 0, AbstractC7169x.f23596b, true) + 0;
            for (int i2 = 1; i2 <= 6; i2++) {
                int digit2 = Character.digit(str.charAt(i2), 10);
                if (((i >> (6 - i2)) & 1) == 1) {
                    digit2 += 10;
                }
                b += m46490b(zArr, b, AbstractC7169x.f23600f[digit2], false);
            }
            m46490b(zArr, b, AbstractC7169x.f23598d, false);
            return zArr;
        }
        throw new IllegalArgumentException("Number system must be 0 or 1");
    }
}

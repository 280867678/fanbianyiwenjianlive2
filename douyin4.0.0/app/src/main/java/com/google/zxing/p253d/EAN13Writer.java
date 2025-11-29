package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.j */
/* loaded from: classes2.dex */
public final class EAN13Writer extends UPCEANWriter {

    /* renamed from: a */
    private static final int f26124a = 95;

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter, com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.mo14989a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo15443a(String str) {
        int length = str.length();
        switch (length) {
            case 12:
                try {
                    str = str + UPCEANReader.m15418b(str);
                    break;
                } catch (FormatException e) {
                    throw new IllegalArgumentException(e);
                }
            case 13:
                try {
                    if (UPCEANReader.m15421a((CharSequence) str)) {
                        break;
                    } else {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            default:
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
        }
        int i = EAN13Reader.f26122a[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int b = m15441b(zArr, 0, UPCEANReader.f26157b, true) + 0;
        for (int i2 = 1; i2 <= 6; i2++) {
            int digit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                digit += 10;
            }
            b += m15441b(zArr, b, UPCEANReader.f26161f[digit], false);
        }
        int b2 = b + m15441b(zArr, b, UPCEANReader.f26158c, false);
        for (int i3 = 7; i3 <= 12; i3++) {
            b2 += m15441b(zArr, b2, UPCEANReader.f26160e[Character.digit(str.charAt(i3), 10)], true);
        }
        m15441b(zArr, b2, UPCEANReader.f26157b, true);
        return zArr;
    }
}

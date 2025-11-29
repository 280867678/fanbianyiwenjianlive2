package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.l */
/* loaded from: classes.dex */
public final class EAN8Writer extends UPCEANWriter {

    /* renamed from: a */
    private static final int f24100a = 67;

    @Override // com.google.zxing.p233d.OneDimensionalCodeWriter, com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.mo12404a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.p233d.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo12858a(String str) {
        int length = str.length();
        switch (length) {
            case 7:
                try {
                    str = str + UPCEANReader.m12833b(str);
                    break;
                } catch (FormatException e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                try {
                    if (UPCEANReader.m12836a((CharSequence) str)) {
                        break;
                    } else {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            default:
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[67];
        int b = m12856b(zArr, 0, UPCEANReader.f24131b, true) + 0;
        for (int i = 0; i <= 3; i++) {
            b += m12856b(zArr, b, UPCEANReader.f24134e[Character.digit(str.charAt(i), 10)], false);
        }
        int b2 = b + m12856b(zArr, b, UPCEANReader.f24132c, false);
        for (int i2 = 4; i2 <= 7; i2++) {
            b2 += m12856b(zArr, b2, UPCEANReader.f24134e[Character.digit(str.charAt(i2), 10)], true);
        }
        m12856b(zArr, b2, UPCEANReader.f24131b, true);
        return zArr;
    }
}

package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.l */
/* loaded from: classes2.dex */
public final class EAN8Writer extends UPCEANWriter {

    /* renamed from: a */
    private static final int f26126a = 67;

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter, com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.mo14989a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.p253d.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo15443a(String str) {
        int length = str.length();
        switch (length) {
            case 7:
                try {
                    str = str + UPCEANReader.m15418b(str);
                    break;
                } catch (FormatException e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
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
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[67];
        int b = m15441b(zArr, 0, UPCEANReader.f26157b, true) + 0;
        for (int i = 0; i <= 3; i++) {
            b += m15441b(zArr, b, UPCEANReader.f26160e[Character.digit(str.charAt(i), 10)], false);
        }
        int b2 = b + m15441b(zArr, b, UPCEANReader.f26158c, false);
        for (int i2 = 4; i2 <= 7; i2++) {
            b2 += m15441b(zArr, b2, UPCEANReader.f26160e[Character.digit(str.charAt(i2), 10)], true);
        }
        m15441b(zArr, b2, UPCEANReader.f26157b, true);
        return zArr;
    }
}

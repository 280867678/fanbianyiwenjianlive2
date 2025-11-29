package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.a;
import com.google.zxing.common.b;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;

/* compiled from: QRCodeWriter.java */
/* renamed from: ig  reason: default package */
/* loaded from: classes.dex */
public final class ig implements a {
    public b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        ErrorCorrectionLevel errorCorrectionLevel;
        if (str.length() == 0) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        } else {
            ErrorCorrectionLevel errorCorrectionLevel2 = ErrorCorrectionLevel.L;
            if (!(map == null || (errorCorrectionLevel = (ErrorCorrectionLevel) map.get(EncodeHintType.ERROR_CORRECTION)) == null)) {
                errorCorrectionLevel2 = errorCorrectionLevel;
            }
            og ogVar = new og();
            lg.a(str, errorCorrectionLevel2, map, ogVar);
            return a(ogVar, i, i2);
        }
    }

    private static b a(og ogVar, int i, int i2) {
        kg b = ogVar.b();
        if (b != null) {
            int c = b.c();
            int b2 = b.b();
            int i3 = c + 8;
            int i4 = b2 + 8;
            int max = Math.max(i, i3);
            int max2 = Math.max(i2, i4);
            int min = Math.min(max / i3, max2 / i4);
            int i5 = (max - (c * min)) / 2;
            int i6 = (max2 - (b2 * min)) / 2;
            b bVar = new b(max, max2);
            int i7 = 0;
            while (i7 < b2) {
                int i8 = i5;
                int i9 = 0;
                while (i9 < c) {
                    if (b.a(i9, i7) == 1) {
                        bVar.a(i8, i6, min, min);
                    }
                    i9++;
                    i8 += min;
                }
                i7++;
                i6 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}

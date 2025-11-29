package e.j.b.u;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import e.j.b.m;
import e.j.b.u.e.c;
import e.j.b.u.e.f;
import java.util.Map;

/* compiled from: QRCodeWriter.java */
/* loaded from: classes.dex */
public final class b implements m {
    @Override // e.j.b.m
    public e.j.b.o.b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        } else if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i2 + 'x' + i3);
        } else {
            ErrorCorrectionLevel errorCorrectionLevel = ErrorCorrectionLevel.L;
            int i4 = 4;
            if (map != null) {
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    errorCorrectionLevel = ErrorCorrectionLevel.valueOf(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i4 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
            }
            return a(c.a(str, errorCorrectionLevel, map), i2, i3, i4);
        }
    }

    public static e.j.b.o.b a(f fVar, int i2, int i3, int i4) {
        e.j.b.u.e.b a2 = fVar.a();
        if (a2 != null) {
            int c2 = a2.c();
            int b2 = a2.b();
            int i5 = i4 << 1;
            int i6 = c2 + i5;
            int i7 = i5 + b2;
            int max = Math.max(i2, i6);
            int max2 = Math.max(i3, i7);
            int min = Math.min(max / i6, max2 / i7);
            int i8 = (max - (c2 * min)) / 2;
            int i9 = (max2 - (b2 * min)) / 2;
            e.j.b.o.b bVar = new e.j.b.o.b(max, max2);
            int i10 = 0;
            while (i10 < b2) {
                int i11 = i8;
                int i12 = 0;
                while (i12 < c2) {
                    if (a2.a(i12, i10) == 1) {
                        bVar.a(i11, i9, min, min);
                    }
                    i12++;
                    i11 += min;
                }
                i10++;
                i9 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}

package p067e.p170j.p222b.p244u;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;
import p067e.p170j.p222b.Writer;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p244u.p247e.ByteMatrix;
import p067e.p170j.p222b.p244u.p247e.C4695c;
import p067e.p170j.p222b.p244u.p247e.QRCode;

/* renamed from: e.j.b.u.b */
/* loaded from: classes.dex */
public final class QRCodeWriter implements Writer {
    @Override // p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        } else {
            ErrorCorrectionLevel errorCorrectionLevel = ErrorCorrectionLevel.L;
            int i3 = 4;
            if (map != null) {
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    errorCorrectionLevel = ErrorCorrectionLevel.valueOf(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i3 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
            }
            return m5272a(C4695c.m5179a(str, errorCorrectionLevel, map), i, i2, i3);
        }
    }

    /* renamed from: a */
    public static BitMatrix m5272a(QRCode fVar, int i, int i2, int i3) {
        ByteMatrix a = fVar.m5145a();
        if (a != null) {
            int c = a.m5195c();
            int b = a.m5196b();
            int i4 = i3 << 1;
            int i5 = c + i4;
            int i6 = i4 + b;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (c * min)) / 2;
            int i8 = (max2 - (b * min)) / 2;
            BitMatrix bVar = new BitMatrix(max, max2);
            int i9 = 0;
            while (i9 < b) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < c) {
                    if (a.m5199a(i11, i9) == 1) {
                        bVar.m5821a(i10, i8, min, min);
                    }
                    i11++;
                    i10 += min;
                }
                i9++;
                i8 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}

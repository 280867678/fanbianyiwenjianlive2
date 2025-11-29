package com.google.zxing.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.p243b.ByteMatrix;
import com.google.zxing.qrcode.p243b.C4297c;
import com.google.zxing.qrcode.p243b.QRCode;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.b */
/* loaded from: classes.dex */
public final class QRCodeWriter implements Writer {

    /* renamed from: a */
    private static final int f24445a = 4;

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12405a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo12404a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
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
            return m12406a(C4297c.m12375a(str, errorCorrectionLevel, map), i, i2, i3);
        }
    }

    /* renamed from: a */
    private static BitMatrix m12406a(QRCode fVar, int i, int i2, int i3) {
        ByteMatrix e = fVar.m12332e();
        if (e != null) {
            int b = e.m12395b();
            int a = e.m12401a();
            int i4 = i3 << 1;
            int i5 = b + i4;
            int i6 = i4 + a;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (b * min)) / 2;
            int i8 = (max2 - (a * min)) / 2;
            BitMatrix bVar = new BitMatrix(max, max2);
            int i9 = 0;
            while (i9 < a) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < b) {
                    if (e.m12399a(i11, i9) == 1) {
                        bVar.m13103a(i10, i8, min, min);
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

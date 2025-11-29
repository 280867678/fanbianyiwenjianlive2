package com.google.zxing.qrcode;

import com.google.zxing.AbstractC7116n;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.p227a.C7200b;
import com.google.zxing.qrcode.p227a.C7201c;
import com.google.zxing.qrcode.p227a.C7205f;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.b */
/* loaded from: classes4.dex */
public final class C7206b implements AbstractC7116n {

    /* renamed from: a */
    private static final int f23795a = 4;

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46071a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo46070a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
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
            return m46072a(C7201c.m46116a(str, errorCorrectionLevel, map), i, i2, i3);
        }
    }

    /* renamed from: a */
    private static C7061b m46072a(C7205f fVar, int i, int i2, int i3) {
        C7200b e = fVar.m46073e();
        if (e != null) {
            int b = e.m46136b();
            int a = e.m46142a();
            int i4 = i3 << 1;
            int i5 = b + i4;
            int i6 = i4 + a;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (b * min)) / 2;
            int i8 = (max2 - (a * min)) / 2;
            C7061b bVar = new C7061b(max, max2);
            int i9 = 0;
            while (i9 < a) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < b) {
                    if (e.m46140a(i11, i9) == 1) {
                        bVar.m46792a(i10, i8, min, min);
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

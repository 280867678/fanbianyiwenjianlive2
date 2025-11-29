package com.google.p277a.p280b;

import com.google.p277a.BarcodeFormat;
import com.google.p277a.EncodeHintType;
import com.google.p277a.WriterException;
import com.google.p277a.p278a.BitMatrix;
import com.google.p277a.p280b.p281a.ErrorCorrectionLevel;
import com.google.p277a.p280b.p282b.ByteMatrix;
import com.google.p277a.p280b.p282b.C3037c;
import com.google.p277a.p280b.p282b.QRCode;
import java.util.Map;

/* renamed from: com.google.a.b.a */
/* loaded from: classes.dex */
public final class QRCodeWriter {
    /* renamed from: a */
    public BitMatrix m9793a(String str, BarcodeFormat aVar, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        } else if (aVar != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        } else if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        } else {
            ErrorCorrectionLevel aVar2 = ErrorCorrectionLevel.L;
            int i3 = 4;
            if (map != null) {
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    aVar2 = ErrorCorrectionLevel.valueOf(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i3 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
            }
            return m9794a(C3037c.m9751a(str, aVar2, map), i, i2, i3);
        }
    }

    /* renamed from: a */
    private static BitMatrix m9794a(QRCode fVar, int i, int i2, int i3) {
        ByteMatrix a = fVar.m9719a();
        if (a != null) {
            int b = a.m9770b();
            int a2 = a.m9775a();
            int i4 = i3 << 1;
            int i5 = b + i4;
            int i6 = i4 + a2;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (b * min)) / 2;
            int i8 = (max2 - (a2 * min)) / 2;
            BitMatrix bVar = new BitMatrix(max, max2);
            int i9 = 0;
            while (i9 < a2) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < b) {
                    if (a.m9773a(i11, i9) == 1) {
                        bVar.m9799a(i10, i8, min, min);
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

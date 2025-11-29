package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.u */
/* loaded from: classes.dex */
public final class UPCAWriter implements Writer {

    /* renamed from: a */
    private final EAN13Writer f24121a = new EAN13Writer();

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12405a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo12404a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.UPC_A) {
            return this.f24121a.mo12404a("0".concat(String.valueOf(str)), BarcodeFormat.EAN_13, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
    }
}

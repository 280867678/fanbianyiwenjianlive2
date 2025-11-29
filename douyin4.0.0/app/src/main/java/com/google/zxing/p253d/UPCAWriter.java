package com.google.zxing.p253d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.d.u */
/* loaded from: classes2.dex */
public final class UPCAWriter implements Writer {

    /* renamed from: a */
    private final EAN13Writer f26147a = new EAN13Writer();

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14990a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo14989a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.UPC_A) {
            return this.f26147a.mo14989a("0".concat(String.valueOf(str)), BarcodeFormat.EAN_13, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
    }
}

package com.google.zxing;

import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.n */
/* loaded from: classes2.dex */
public interface Writer {
    /* renamed from: a */
    BitMatrix mo14990a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException;

    /* renamed from: a */
    BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException;
}

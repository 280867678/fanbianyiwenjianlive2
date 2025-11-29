package com.google.zxing;

import com.google.zxing.common.BitMatrix;
import java.util.Map;

/* renamed from: com.google.zxing.n */
/* loaded from: classes.dex */
public interface Writer {
    /* renamed from: a */
    BitMatrix mo12405a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException;

    /* renamed from: a */
    BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException;
}

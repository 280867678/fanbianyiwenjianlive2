package com.google.zxing;

import com.google.zxing.common.b;
import java.util.Map;

/* compiled from: Writer.java */
/* loaded from: classes.dex */
public interface n {
    b a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException;

    b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException;
}

package com.google.zxing.p249c;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import java.util.Map;

/* renamed from: com.google.zxing.c.c */
/* loaded from: classes2.dex */
public interface MultipleBarcodeReader {
    /* renamed from: a_ */
    Result[] mo15122a_(BinaryBitmap bVar) throws NotFoundException;

    /* renamed from: a_ */
    Result[] mo15121a_(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException;
}

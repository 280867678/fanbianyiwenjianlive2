package com.google.zxing.r;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.k;
import java.util.Map;

/* compiled from: MultipleBarcodeReader.java */
/* loaded from: classes2.dex */
public interface c {
    k[] b(b bVar) throws NotFoundException;

    k[] b(b bVar, Map<DecodeHintType, ?> map) throws NotFoundException;
}

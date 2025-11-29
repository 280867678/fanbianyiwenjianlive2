package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.p */
/* loaded from: classes2.dex */
public final class ISBNResultParser extends ResultParser {
    /* renamed from: a */
    public ISBNParsedResult mo15723b(Result kVar) {
        if (kVar.m15256e() != BarcodeFormat.EAN_13) {
            return null;
        }
        String c = m15742c(kVar);
        if (c.length() != 13) {
            return null;
        }
        if (c.startsWith("978") || c.startsWith("979")) {
            return new ISBNParsedResult(c);
        }
        return null;
    }
}

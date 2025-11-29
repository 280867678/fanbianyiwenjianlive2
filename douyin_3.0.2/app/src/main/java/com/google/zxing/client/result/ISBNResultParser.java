package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.p */
/* loaded from: classes.dex */
public final class ISBNResultParser extends ResultParser {
    /* renamed from: a */
    public ISBNParsedResult mo13138b(Result kVar) {
        if (kVar.m12671e() != BarcodeFormat.EAN_13) {
            return null;
        }
        String c = m13157c(kVar);
        if (c.length() != 13) {
            return null;
        }
        if (c.startsWith("978") || c.startsWith("979")) {
            return new ISBNParsedResult(c);
        }
        return null;
    }
}

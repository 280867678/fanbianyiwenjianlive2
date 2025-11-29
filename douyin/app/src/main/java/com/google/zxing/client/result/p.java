package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.k;

/* compiled from: ISBNResultParser.java */
/* loaded from: classes.dex */
public final class p extends t {
    @Override // com.google.zxing.client.result.t
    public o a(k kVar) {
        if (kVar.a() != BarcodeFormat.EAN_13) {
            return null;
        }
        String b2 = t.b(kVar);
        if (b2.length() != 13) {
            return null;
        }
        if (b2.startsWith("978") || b2.startsWith("979")) {
            return new o(b2);
        }
        return null;
    }
}

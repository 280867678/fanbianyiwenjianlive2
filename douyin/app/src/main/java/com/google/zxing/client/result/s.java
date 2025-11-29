package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.k;
import com.google.zxing.s.a0;

/* compiled from: ProductResultParser.java */
/* loaded from: classes.dex */
public final class s extends t {
    @Override // com.google.zxing.client.result.t
    public r a(k kVar) {
        BarcodeFormat a2 = kVar.a();
        if (a2 != BarcodeFormat.UPC_A && a2 != BarcodeFormat.UPC_E && a2 != BarcodeFormat.EAN_8 && a2 != BarcodeFormat.EAN_13) {
            return null;
        }
        String b2 = t.b(kVar);
        if (!t.b(b2, b2.length())) {
            return null;
        }
        return new r(b2, (a2 == BarcodeFormat.UPC_E && b2.length() == 8) ? a0.b(b2) : b2);
    }
}

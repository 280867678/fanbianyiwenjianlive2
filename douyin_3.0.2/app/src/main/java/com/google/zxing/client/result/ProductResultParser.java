package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.p233d.UPCEReader;

/* renamed from: com.google.zxing.client.result.s */
/* loaded from: classes.dex */
public final class ProductResultParser extends ResultParser {
    /* renamed from: a */
    public ProductParsedResult mo13138b(Result kVar) {
        BarcodeFormat e = kVar.m12671e();
        if (e != BarcodeFormat.UPC_A && e != BarcodeFormat.UPC_E && e != BarcodeFormat.EAN_8 && e != BarcodeFormat.EAN_13) {
            return null;
        }
        String c = m13157c(kVar);
        if (!m13166a(c, c.length())) {
            return null;
        }
        return new ProductParsedResult(c, (e == BarcodeFormat.UPC_E && c.length() == 8) ? UPCEReader.m12894b(c) : c);
    }
}

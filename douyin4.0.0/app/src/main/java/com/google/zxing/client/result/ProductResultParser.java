package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.p253d.UPCEReader;

/* renamed from: com.google.zxing.client.result.s */
/* loaded from: classes2.dex */
public final class ProductResultParser extends ResultParser {
    /* renamed from: a */
    public ProductParsedResult mo15723b(Result kVar) {
        BarcodeFormat e = kVar.m15256e();
        if (e != BarcodeFormat.UPC_A && e != BarcodeFormat.UPC_E && e != BarcodeFormat.EAN_8 && e != BarcodeFormat.EAN_13) {
            return null;
        }
        String c = m15742c(kVar);
        if (!m15751a(c, c.length())) {
            return null;
        }
        return new ProductParsedResult(c, (e == BarcodeFormat.UPC_E && c.length() == 8) ? UPCEReader.m15479b(c) : c);
    }
}

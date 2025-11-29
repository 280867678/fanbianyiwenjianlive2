package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.oned.C7171z;

/* renamed from: com.google.zxing.client.result.s */
/* loaded from: classes4.dex */
public final class C7049s extends AbstractC7050t {
    /* renamed from: a */
    public C7048r mo46827b(C7107k kVar) {
        BarcodeFormat e = kVar.m46548e();
        if (e != BarcodeFormat.UPC_A && e != BarcodeFormat.UPC_E && e != BarcodeFormat.EAN_8 && e != BarcodeFormat.EAN_13) {
            return null;
        }
        String c = m46846c(kVar);
        if (!m46855a(c, c.length())) {
            return null;
        }
        return new C7048r(c, (e == BarcodeFormat.UPC_E && c.length() == 8) ? C7171z.m46355b(c) : c);
    }
}

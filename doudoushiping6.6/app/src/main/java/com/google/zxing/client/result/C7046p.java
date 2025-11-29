package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.p */
/* loaded from: classes4.dex */
public final class C7046p extends AbstractC7050t {
    /* renamed from: a */
    public C7045o mo46827b(C7107k kVar) {
        if (kVar.m46548e() != BarcodeFormat.EAN_13) {
            return null;
        }
        String c = m46846c(kVar);
        if (c.length() != 13) {
            return null;
        }
        if (c.startsWith("978") || c.startsWith("979")) {
            return new C7045o(c);
        }
        return null;
    }
}

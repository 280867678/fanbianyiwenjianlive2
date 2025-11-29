package com.google.zxing.client.result;

import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.ad */
/* loaded from: classes4.dex */
public final class C7025ad extends AbstractC7050t {
    /* renamed from: a */
    public C7023ab mo46827b(C7107k kVar) {
        int indexOf;
        String c = m46846c(kVar);
        String str = null;
        if ((!c.startsWith("urlto:") && !c.startsWith("URLTO:")) || (indexOf = c.indexOf(58, 6)) < 0) {
            return null;
        }
        if (indexOf > 6) {
            str = c.substring(6, indexOf);
        }
        return new C7023ab(c.substring(indexOf + 1), str);
    }
}

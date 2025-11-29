package com.google.zxing.client.result;

import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.z */
/* loaded from: classes4.dex */
public final class C7056z extends AbstractC7050t {
    /* renamed from: a */
    public C7055y mo46827b(C7107k kVar) {
        String str;
        String c = m46846c(kVar);
        if (!c.startsWith("tel:") && !c.startsWith("TEL:")) {
            return null;
        }
        if (c.startsWith("TEL:")) {
            str = "tel:" + c.substring(4);
        } else {
            str = c;
        }
        int indexOf = c.indexOf(63, 4);
        return new C7055y(indexOf < 0 ? c.substring(4) : c.substring(4, indexOf), str, null);
    }
}

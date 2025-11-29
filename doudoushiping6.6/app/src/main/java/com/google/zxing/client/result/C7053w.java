package com.google.zxing.client.result;

import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.w */
/* loaded from: classes4.dex */
public final class C7053w extends AbstractC7050t {
    /* renamed from: a */
    public C7052v mo46827b(C7107k kVar) {
        String str;
        String c = m46846c(kVar);
        if (!c.startsWith("smsto:") && !c.startsWith("SMSTO:") && !c.startsWith("mmsto:") && !c.startsWith("MMSTO:")) {
            return null;
        }
        String substring = c.substring(6);
        int indexOf = substring.indexOf(58);
        if (indexOf >= 0) {
            str = substring.substring(indexOf + 1);
            substring = substring.substring(0, indexOf);
        } else {
            str = null;
        }
        return new C7052v(substring, (String) null, (String) null, str);
    }
}

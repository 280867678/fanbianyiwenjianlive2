package com.google.zxing.client.result;

import com.google.zxing.k;

/* compiled from: URLTOResultParser.java */
/* loaded from: classes.dex */
public final class d0 extends t {
    @Override // com.google.zxing.client.result.t
    public b0 a(k kVar) {
        int indexOf;
        String b2 = t.b(kVar);
        String str = null;
        if ((!b2.startsWith("urlto:") && !b2.startsWith("URLTO:")) || (indexOf = b2.indexOf(58, 6)) < 0) {
            return null;
        }
        if (indexOf > 6) {
            str = b2.substring(6, indexOf);
        }
        return new b0(b2.substring(indexOf + 1), str);
    }
}

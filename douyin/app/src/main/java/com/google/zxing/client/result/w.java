package com.google.zxing.client.result;

import com.google.zxing.k;

/* compiled from: SMSTOMMSTOResultParser.java */
/* loaded from: classes.dex */
public final class w extends t {
    @Override // com.google.zxing.client.result.t
    public v a(k kVar) {
        String str;
        String b2 = t.b(kVar);
        if (!b2.startsWith("smsto:") && !b2.startsWith("SMSTO:") && !b2.startsWith("mmsto:") && !b2.startsWith("MMSTO:")) {
            return null;
        }
        String substring = b2.substring(6);
        int indexOf = substring.indexOf(58);
        if (indexOf >= 0) {
            str = substring.substring(indexOf + 1);
            substring = substring.substring(0, indexOf);
        } else {
            str = null;
        }
        return new v(substring, (String) null, (String) null, str);
    }
}

package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.ad */
/* loaded from: classes.dex */
public final class URLTOResultParser extends ResultParser {
    /* renamed from: a */
    public URIParsedResult mo13138b(Result kVar) {
        int indexOf;
        String c = m13157c(kVar);
        String str = null;
        if ((!c.startsWith("urlto:") && !c.startsWith("URLTO:")) || (indexOf = c.indexOf(58, 6)) < 0) {
            return null;
        }
        if (indexOf > 6) {
            str = c.substring(6, indexOf);
        }
        return new URIParsedResult(c.substring(indexOf + 1), str);
    }
}

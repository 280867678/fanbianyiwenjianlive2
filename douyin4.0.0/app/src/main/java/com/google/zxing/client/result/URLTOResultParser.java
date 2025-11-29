package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.ad */
/* loaded from: classes2.dex */
public final class URLTOResultParser extends ResultParser {
    /* renamed from: a */
    public URIParsedResult mo15723b(Result kVar) {
        int indexOf;
        String c = m15742c(kVar);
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

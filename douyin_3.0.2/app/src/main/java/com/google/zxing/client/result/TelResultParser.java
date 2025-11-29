package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.z */
/* loaded from: classes.dex */
public final class TelResultParser extends ResultParser {
    /* renamed from: a */
    public TelParsedResult mo13138b(Result kVar) {
        String str;
        String c = m13157c(kVar);
        if (!c.startsWith("tel:") && !c.startsWith("TEL:")) {
            return null;
        }
        if (c.startsWith("TEL:")) {
            str = "tel:" + c.substring(4);
        } else {
            str = c;
        }
        int indexOf = c.indexOf(63, 4);
        return new TelParsedResult(indexOf < 0 ? c.substring(4) : c.substring(4, indexOf), str, null);
    }
}

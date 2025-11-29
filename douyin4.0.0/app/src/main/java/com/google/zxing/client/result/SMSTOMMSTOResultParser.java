package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.w */
/* loaded from: classes2.dex */
public final class SMSTOMMSTOResultParser extends ResultParser {
    /* renamed from: a */
    public SMSParsedResult mo15723b(Result kVar) {
        String str;
        String c = m15742c(kVar);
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
        return new SMSParsedResult(substring, (String) null, (String) null, str);
    }
}

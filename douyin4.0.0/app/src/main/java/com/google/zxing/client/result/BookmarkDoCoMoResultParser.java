package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.f */
/* loaded from: classes2.dex */
public final class BookmarkDoCoMoResultParser extends AbstractDoCoMoResultParser {
    /* renamed from: a */
    public URIParsedResult mo15723b(Result kVar) {
        String a = kVar.m15263a();
        if (!a.startsWith("MEBKM:")) {
            return null;
        }
        String b = m15888b("TITLE:", a, true);
        String[] a2 = m15889a("URL:", a, true);
        if (a2 == null) {
            return null;
        }
        String str = a2[0];
        if (URIResultParser.m15879a(str)) {
            return new URIParsedResult(str, b);
        }
        return null;
    }
}

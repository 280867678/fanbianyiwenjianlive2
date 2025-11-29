package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.f */
/* loaded from: classes.dex */
public final class BookmarkDoCoMoResultParser extends AbstractDoCoMoResultParser {
    /* renamed from: a */
    public URIParsedResult mo13138b(Result kVar) {
        String a = kVar.m12678a();
        if (!a.startsWith("MEBKM:")) {
            return null;
        }
        String b = m13303b("TITLE:", a, true);
        String[] a2 = m13304a("URL:", a, true);
        if (a2 == null) {
            return null;
        }
        String str = a2[0];
        if (URIResultParser.m13294a(str)) {
            return new URIParsedResult(str, b);
        }
        return null;
    }
}

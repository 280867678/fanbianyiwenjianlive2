package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.aj */
/* loaded from: classes.dex */
public final class WifiResultParser extends ResultParser {
    /* renamed from: a */
    public WifiParsedResult mo13138b(Result kVar) {
        String substring;
        String b;
        String c = m13157c(kVar);
        if (!c.startsWith("WIFI:") || (b = m13158b("S:", (substring = c.substring(5)), ';', false)) == null || b.isEmpty()) {
            return null;
        }
        String b2 = m13158b("P:", substring, ';', false);
        String b3 = m13158b("T:", substring, ';', false);
        return new WifiParsedResult(b3 == null ? "nopass" : b3, b, b2, Boolean.parseBoolean(m13158b("H:", substring, ';', false)), m13158b("I:", substring, ';', false), m13158b("A:", substring, ';', false), m13158b("E:", substring, ';', false), m13158b("H:", substring, ';', false));
    }
}

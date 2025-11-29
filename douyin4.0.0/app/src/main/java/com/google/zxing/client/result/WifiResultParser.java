package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.aj */
/* loaded from: classes2.dex */
public final class WifiResultParser extends ResultParser {
    /* renamed from: a */
    public WifiParsedResult mo15723b(Result kVar) {
        String substring;
        String b;
        String c = m15742c(kVar);
        if (!c.startsWith("WIFI:") || (b = m15743b("S:", (substring = c.substring(5)), ';', false)) == null || b.isEmpty()) {
            return null;
        }
        String b2 = m15743b("P:", substring, ';', false);
        String b3 = m15743b("T:", substring, ';', false);
        return new WifiParsedResult(b3 == null ? "nopass" : b3, b, b2, Boolean.parseBoolean(m15743b("H:", substring, ';', false)), m15743b("I:", substring, ';', false), m15743b("A:", substring, ';', false), m15743b("E:", substring, ';', false), m15743b("H:", substring, ';', false));
    }
}

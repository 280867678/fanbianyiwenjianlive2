package com.google.zxing.client.result;

import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.aj */
/* loaded from: classes4.dex */
public final class C7031aj extends AbstractC7050t {
    /* renamed from: a */
    public C7030ai mo46827b(C7107k kVar) {
        String substring;
        String b;
        String c = m46846c(kVar);
        if (!c.startsWith("WIFI:") || (b = m46847b("S:", (substring = c.substring(5)), ';', false)) == null || b.isEmpty()) {
            return null;
        }
        String b2 = m46847b("P:", substring, ';', false);
        String b3 = m46847b("T:", substring, ';', false);
        if (b3 == null) {
            b3 = "nopass";
        }
        return new C7030ai(b3, b, b2, Boolean.parseBoolean(m46847b("H:", substring, ';', false)), m46847b("I:", substring, ';', false), m46847b("A:", substring, ';', false), m46847b("E:", substring, ';', false), m46847b("H:", substring, ';', false));
    }
}

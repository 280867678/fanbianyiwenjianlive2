package com.google.zxing.client.result;

import com.google.zxing.k;

/* compiled from: WifiResultParser.java */
/* loaded from: classes.dex */
public final class j0 extends t {
    @Override // com.google.zxing.client.result.t
    public i0 a(k kVar) {
        String substring;
        String b2;
        String b3 = t.b(kVar);
        if (!b3.startsWith("WIFI:") || (b2 = t.b("S:", (substring = b3.substring(5)), ';', false)) == null || b2.isEmpty()) {
            return null;
        }
        String b4 = t.b("P:", substring, ';', false);
        String b5 = t.b("T:", substring, ';', false);
        if (b5 == null) {
            b5 = "nopass";
        }
        return new i0(b5, b2, b4, Boolean.parseBoolean(t.b("H:", substring, ';', false)), t.b("I:", substring, ';', false), t.b("A:", substring, ';', false), t.b("E:", substring, ';', false), t.b("H:", substring, ';', false));
    }
}

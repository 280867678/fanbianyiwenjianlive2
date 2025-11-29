package com.google.zxing.client.result;

import com.google.zxing.C7107k;

/* renamed from: com.google.zxing.client.result.c */
/* loaded from: classes4.dex */
public final class C7033c extends AbstractC7021a {
    /* renamed from: a */
    public C7034d mo46827b(C7107k kVar) {
        String[] a;
        String c = m46846c(kVar);
        if (!c.startsWith("MECARD:") || (a = m46992a("N:", c, true)) == null) {
            return null;
        }
        String a2 = m46936a(a[0]);
        String b = m46991b("SOUND:", c, true);
        String[] a3 = m46992a("TEL:", c, true);
        String[] a4 = m46992a("EMAIL:", c, true);
        String b2 = m46991b("NOTE:", c, false);
        String[] a5 = m46992a("ADR:", c, true);
        String b3 = m46991b("BDAY:", c, true);
        return new C7034d(m46848b(a2), null, b, a3, null, a4, null, null, b2, a5, null, m46991b("ORG:", c, true), !m46855a(b3, 8) ? null : b3, null, m46992a("URL:", c, true), null);
    }

    /* renamed from: a */
    private static String m46936a(String str) {
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(indexOf + 1) + ' ' + str.substring(0, indexOf);
    }
}

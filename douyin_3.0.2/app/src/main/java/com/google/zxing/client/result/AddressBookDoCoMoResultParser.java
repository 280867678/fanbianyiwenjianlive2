package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.c */
/* loaded from: classes.dex */
public final class AddressBookDoCoMoResultParser extends AbstractDoCoMoResultParser {
    /* renamed from: a */
    public AddressBookParsedResult mo13138b(Result kVar) {
        String[] a;
        String c = m13157c(kVar);
        if (!c.startsWith("MECARD:") || (a = m13304a("N:", c, true)) == null) {
            return null;
        }
        String a2 = m13249a(a[0]);
        String b = m13303b("SOUND:", c, true);
        String[] a3 = m13304a("TEL:", c, true);
        String[] a4 = m13304a("EMAIL:", c, true);
        String b2 = m13303b("NOTE:", c, false);
        String[] a5 = m13304a("ADR:", c, true);
        String b3 = m13303b("BDAY:", c, true);
        return new AddressBookParsedResult(m13159b(a2), null, b, a3, null, a4, null, null, b2, a5, null, m13303b("ORG:", c, true), !m13166a(b3, 8) ? null : b3, null, m13304a("URL:", c, true), null);
    }

    /* renamed from: a */
    private static String m13249a(String str) {
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(indexOf + 1) + ' ' + str.substring(0, indexOf);
    }
}

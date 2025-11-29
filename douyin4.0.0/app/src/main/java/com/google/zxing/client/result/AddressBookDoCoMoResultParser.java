package com.google.zxing.client.result;

import com.google.zxing.Result;

/* renamed from: com.google.zxing.client.result.c */
/* loaded from: classes2.dex */
public final class AddressBookDoCoMoResultParser extends AbstractDoCoMoResultParser {
    /* renamed from: a */
    public AddressBookParsedResult mo15723b(Result kVar) {
        String[] a;
        String c = m15742c(kVar);
        if (!c.startsWith("MECARD:") || (a = m15889a("N:", c, true)) == null) {
            return null;
        }
        String a2 = m15834a(a[0]);
        String b = m15888b("SOUND:", c, true);
        String[] a3 = m15889a("TEL:", c, true);
        String[] a4 = m15889a("EMAIL:", c, true);
        String b2 = m15888b("NOTE:", c, false);
        String[] a5 = m15889a("ADR:", c, true);
        String b3 = m15888b("BDAY:", c, true);
        return new AddressBookParsedResult(m15744b(a2), null, b, a3, null, a4, null, null, b2, a5, null, m15888b("ORG:", c, true), !m15751a(b3, 8) ? null : b3, null, m15889a("URL:", c, true), null);
    }

    /* renamed from: a */
    private static String m15834a(String str) {
        int indexOf = str.indexOf(44);
        if (indexOf < 0) {
            return str;
        }
        return str.substring(indexOf + 1) + ' ' + str.substring(0, indexOf);
    }
}

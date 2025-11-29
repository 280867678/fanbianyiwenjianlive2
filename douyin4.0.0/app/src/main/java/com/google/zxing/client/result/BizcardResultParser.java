package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

/* renamed from: com.google.zxing.client.result.e */
/* loaded from: classes2.dex */
public final class BizcardResultParser extends AbstractDoCoMoResultParser {
    /* renamed from: a */
    public AddressBookParsedResult mo15723b(Result kVar) {
        String c = m15742c(kVar);
        if (!c.startsWith("BIZCARD:")) {
            return null;
        }
        String a = m15816a(m15888b("N:", c, true), m15888b("X:", c, true));
        String b = m15888b("T:", c, true);
        String b2 = m15888b("C:", c, true);
        return new AddressBookParsedResult(m15744b(a), null, null, m15815a(m15888b("B:", c, true), m15888b("M:", c, true), m15888b("F:", c, true)), null, m15744b(m15888b("E:", c, true)), null, null, null, m15889a("A:", c, true), null, b2, null, b, null, null);
    }

    /* renamed from: a */
    private static String[] m15815a(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(3);
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (str3 != null) {
            arrayList.add(str3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[size]);
    }

    /* renamed from: a */
    private static String m15816a(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + ' ' + str2;
    }
}

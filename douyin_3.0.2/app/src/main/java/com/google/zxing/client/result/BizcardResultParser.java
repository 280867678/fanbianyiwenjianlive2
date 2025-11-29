package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

/* renamed from: com.google.zxing.client.result.e */
/* loaded from: classes.dex */
public final class BizcardResultParser extends AbstractDoCoMoResultParser {
    /* renamed from: a */
    public AddressBookParsedResult mo13138b(Result kVar) {
        String c = m13157c(kVar);
        if (!c.startsWith("BIZCARD:")) {
            return null;
        }
        String a = m13231a(m13303b("N:", c, true), m13303b("X:", c, true));
        String b = m13303b("T:", c, true);
        String b2 = m13303b("C:", c, true);
        return new AddressBookParsedResult(m13159b(a), null, null, m13230a(m13303b("B:", c, true), m13303b("M:", c, true), m13303b("F:", c, true)), null, m13159b(m13303b("E:", c, true)), null, null, null, m13304a("A:", c, true), null, b2, null, b, null, null);
    }

    /* renamed from: a */
    private static String[] m13230a(String str, String str2, String str3) {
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
    private static String m13231a(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + ' ' + str2;
    }
}

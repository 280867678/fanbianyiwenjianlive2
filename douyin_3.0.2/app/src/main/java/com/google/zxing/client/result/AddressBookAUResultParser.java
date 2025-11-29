package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

/* renamed from: com.google.zxing.client.result.b */
/* loaded from: classes.dex */
public final class AddressBookAUResultParser extends ResultParser {
    /* renamed from: a */
    public AddressBookParsedResult mo13138b(Result kVar) {
        String c = m13157c(kVar);
        String[] strArr = null;
        if (!c.contains("MEMORY") || !c.contains("\r\n")) {
            return null;
        }
        String b = m13158b("NAME1:", c, '\r', true);
        String b2 = m13158b("NAME2:", c, '\r', true);
        String[] a = m13251a("TEL", 3, c, true);
        String[] a2 = m13251a("MAIL", 3, c, true);
        String b3 = m13158b("MEMORY:", c, '\r', false);
        String b4 = m13158b("ADD:", c, '\r', true);
        if (b4 != null) {
            strArr = new String[]{b4};
        }
        return new AddressBookParsedResult(m13159b(b), null, b2, a, null, a2, null, null, b3, strArr, null, null, null, null, null, null);
    }

    /* renamed from: a */
    private static String[] m13251a(String str, int i, String str2, boolean z) {
        ArrayList arrayList = null;
        for (int i2 = 1; i2 <= i; i2++) {
            String b = m13158b(str + i2 + ':', str2, '\r', z);
            if (b == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(i);
            }
            arrayList.add(b);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}

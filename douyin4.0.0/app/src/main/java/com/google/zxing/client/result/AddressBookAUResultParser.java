package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

/* renamed from: com.google.zxing.client.result.b */
/* loaded from: classes2.dex */
public final class AddressBookAUResultParser extends ResultParser {
    /* renamed from: a */
    public AddressBookParsedResult mo15723b(Result kVar) {
        String c = m15742c(kVar);
        String[] strArr = null;
        if (!c.contains("MEMORY") || !c.contains("\r\n")) {
            return null;
        }
        String b = m15743b("NAME1:", c, '\r', true);
        String b2 = m15743b("NAME2:", c, '\r', true);
        String[] a = m15836a("TEL", 3, c, true);
        String[] a2 = m15836a("MAIL", 3, c, true);
        String b3 = m15743b("MEMORY:", c, '\r', false);
        String b4 = m15743b("ADD:", c, '\r', true);
        if (b4 != null) {
            strArr = new String[]{b4};
        }
        return new AddressBookParsedResult(m15744b(b), null, b2, a, null, a2, null, null, b3, strArr, null, null, null, null, null, null);
    }

    /* renamed from: a */
    private static String[] m15836a(String str, int i, String str2, boolean z) {
        ArrayList arrayList = null;
        for (int i2 = 1; i2 <= i; i2++) {
            String b = m15743b(str + i2 + ':', str2, '\r', z);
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

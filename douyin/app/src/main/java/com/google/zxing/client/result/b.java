package com.google.zxing.client.result;

import com.google.zxing.k;
import java.util.ArrayList;

/* compiled from: AddressBookAUResultParser.java */
/* loaded from: classes.dex */
public final class b extends t {
    @Override // com.google.zxing.client.result.t
    public d a(k kVar) {
        String b2 = t.b(kVar);
        String[] strArr = null;
        if (!b2.contains("MEMORY") || !b2.contains("\r\n")) {
            return null;
        }
        String b3 = t.b("NAME1:", b2, '\r', true);
        String b4 = t.b("NAME2:", b2, '\r', true);
        String[] a2 = a("TEL", 3, b2, true);
        String[] a3 = a("MAIL", 3, b2, true);
        String b5 = t.b("MEMORY:", b2, '\r', false);
        String b6 = t.b("ADD:", b2, '\r', true);
        if (b6 != null) {
            strArr = new String[]{b6};
        }
        return new d(t.a(b3), null, b4, a2, null, a3, null, null, b5, strArr, null, null, null, null, null, null);
    }

    private static String[] a(String str, int i, String str2, boolean z) {
        ArrayList arrayList = null;
        for (int i2 = 1; i2 <= i; i2++) {
            String b2 = t.b(str + i2 + ':', str2, '\r', z);
            if (b2 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(i);
            }
            arrayList.add(b2);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}

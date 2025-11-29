package com.google.zxing.client.result;

import com.google.zxing.C7107k;
import java.util.ArrayList;

/* renamed from: com.google.zxing.client.result.b */
/* loaded from: classes4.dex */
public final class C7032b extends AbstractC7050t {
    /* renamed from: a */
    public C7034d mo46827b(C7107k kVar) {
        String c = m46846c(kVar);
        String[] strArr = null;
        if (!c.contains("MEMORY") || !c.contains("\r\n")) {
            return null;
        }
        String b = m46847b("NAME1:", c, '\r', true);
        String b2 = m46847b("NAME2:", c, '\r', true);
        String[] a = m46938a("TEL", 3, c, true);
        String[] a2 = m46938a("MAIL", 3, c, true);
        String b3 = m46847b("MEMORY:", c, '\r', false);
        String b4 = m46847b("ADD:", c, '\r', true);
        if (b4 != null) {
            strArr = new String[]{b4};
        }
        return new C7034d(m46848b(b), null, b2, a, null, a2, null, null, b3, strArr, null, null, null, null, null, null);
    }

    /* renamed from: a */
    private static String[] m46938a(String str, int i, String str2, boolean z) {
        ArrayList arrayList = null;
        for (int i2 = 1; i2 <= i; i2++) {
            String b = m46847b(str + i2 + ':', str2, '\r', z);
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
        return (String[]) arrayList.toArray(f23192a);
    }
}

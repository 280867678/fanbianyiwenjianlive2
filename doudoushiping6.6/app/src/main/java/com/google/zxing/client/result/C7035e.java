package com.google.zxing.client.result;

import com.google.zxing.C7107k;
import java.util.ArrayList;

/* renamed from: com.google.zxing.client.result.e */
/* loaded from: classes4.dex */
public final class C7035e extends AbstractC7021a {
    /* renamed from: a */
    public C7034d mo46827b(C7107k kVar) {
        String c = m46846c(kVar);
        if (!c.startsWith("BIZCARD:")) {
            return null;
        }
        String a = m46918a(m46991b("N:", c, true), m46991b("X:", c, true));
        String b = m46991b("T:", c, true);
        String b2 = m46991b("C:", c, true);
        return new C7034d(m46848b(a), null, null, m46917a(m46991b("B:", c, true), m46991b("M:", c, true), m46991b("F:", c, true)), null, m46848b(m46991b("E:", c, true)), null, null, null, m46992a("A:", c, true), null, b2, null, b, null, null);
    }

    /* renamed from: a */
    private static String[] m46917a(String str, String str2, String str3) {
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
    private static String m46918a(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + ' ' + str2;
    }
}

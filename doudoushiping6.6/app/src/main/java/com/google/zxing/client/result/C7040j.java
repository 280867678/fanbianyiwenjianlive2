package com.google.zxing.client.result;

import com.google.zxing.C7107k;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.j */
/* loaded from: classes4.dex */
public final class C7040j extends AbstractC7021a {

    /* renamed from: b */
    private static final Pattern f23165b = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    /* renamed from: a */
    public C7038h mo46827b(C7107k kVar) {
        String[] a;
        String c = m46846c(kVar);
        if (!c.startsWith("MATMSG:") || (a = m46992a("TO:", c, true)) == null) {
            return null;
        }
        for (String str : a) {
            if (!m46889a(str)) {
                return null;
            }
        }
        return new C7038h(a, null, null, m46991b("SUB:", c, false), m46991b("BODY:", c, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m46889a(String str) {
        return str != null && f23165b.matcher(str).matches() && str.indexOf(64) >= 0;
    }
}

package com.google.zxing.client.result;

import com.google.zxing.k;
import java.util.regex.Pattern;

/* compiled from: EmailDoCoMoResultParser.java */
/* loaded from: classes.dex */
public final class j extends a {
    private static final Pattern f = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(String str) {
        return str != null && f.matcher(str).matches() && str.indexOf(64) >= 0;
    }

    @Override // com.google.zxing.client.result.t
    public h a(k kVar) {
        String[] a2;
        String b2 = t.b(kVar);
        if (!b2.startsWith("MATMSG:") || (a2 = a.a("TO:", b2, true)) == null) {
            return null;
        }
        for (String str : a2) {
            if (!e(str)) {
                return null;
            }
        }
        return new h(a2, null, null, a.b("SUB:", b2, false), a.b("BODY:", b2, false));
    }
}

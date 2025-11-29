package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.j */
/* loaded from: classes.dex */
public final class EmailDoCoMoResultParser extends AbstractDoCoMoResultParser {

    /* renamed from: a */
    private static final Pattern f23812a = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    /* renamed from: a */
    public EmailAddressParsedResult mo13138b(Result kVar) {
        String[] a;
        String c = m13157c(kVar);
        if (!c.startsWith("MATMSG:") || (a = m13304a("TO:", c, true)) == null) {
            return null;
        }
        for (String str : a) {
            if (!m13202a(str)) {
                return null;
            }
        }
        return new EmailAddressParsedResult(a, null, null, m13303b("SUB:", c, false), m13303b("BODY:", c, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13202a(String str) {
        return str != null && f23812a.matcher(str).matches() && str.indexOf(64) >= 0;
    }
}

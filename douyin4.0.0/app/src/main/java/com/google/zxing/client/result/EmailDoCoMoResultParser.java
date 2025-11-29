package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.j */
/* loaded from: classes2.dex */
public final class EmailDoCoMoResultParser extends AbstractDoCoMoResultParser {

    /* renamed from: a */
    private static final Pattern f25838a = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    /* renamed from: a */
    public EmailAddressParsedResult mo15723b(Result kVar) {
        String[] a;
        String c = m15742c(kVar);
        if (!c.startsWith("MATMSG:") || (a = m15889a("TO:", c, true)) == null) {
            return null;
        }
        for (String str : a) {
            if (!m15787a(str)) {
                return null;
            }
        }
        return new EmailAddressParsedResult(a, null, null, m15888b("SUB:", c, false), m15888b("BODY:", c, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15787a(String str) {
        return str != null && f25838a.matcher(str).matches() && str.indexOf(64) >= 0;
    }
}

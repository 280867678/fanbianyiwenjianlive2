package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ac */
/* loaded from: classes2.dex */
public final class URIResultParser extends ResultParser {

    /* renamed from: a */
    private static final Pattern f25771a = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* renamed from: b */
    private static final Pattern f25772b = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    /* renamed from: a */
    public URIParsedResult mo15723b(Result kVar) {
        String c = m15742c(kVar);
        if (c.startsWith("URL:") || c.startsWith("URI:")) {
            return new URIParsedResult(c.substring(4).trim(), null);
        }
        String trim = c.trim();
        if (m15879a(trim)) {
            return new URIParsedResult(trim, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15879a(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f25771a.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f25772b.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }
}

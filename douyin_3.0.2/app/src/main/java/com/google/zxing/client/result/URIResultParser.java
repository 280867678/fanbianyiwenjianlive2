package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ac */
/* loaded from: classes.dex */
public final class URIResultParser extends ResultParser {

    /* renamed from: a */
    private static final Pattern f23745a = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* renamed from: b */
    private static final Pattern f23746b = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    /* renamed from: a */
    public URIParsedResult mo13138b(Result kVar) {
        String c = m13157c(kVar);
        if (c.startsWith("URL:") || c.startsWith("URI:")) {
            return new URIParsedResult(c.substring(4).trim(), null);
        }
        String trim = c.trim();
        if (m13294a(trim)) {
            return new URIParsedResult(trim, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13294a(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f23745a.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f23746b.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }
}

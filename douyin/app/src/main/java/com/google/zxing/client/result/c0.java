package com.google.zxing.client.result;

import com.google.zxing.k;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: URIResultParser.java */
/* loaded from: classes.dex */
public final class c0 extends t {
    private static final Pattern f = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");
    private static final Pattern g = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = g.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    @Override // com.google.zxing.client.result.t
    public b0 a(k kVar) {
        String b2 = t.b(kVar);
        if (b2.startsWith("URL:") || b2.startsWith("URI:")) {
            return new b0(b2.substring(4).trim(), null);
        }
        String trim = b2.trim();
        if (e(trim)) {
            return new b0(trim, null);
        }
        return null;
    }
}

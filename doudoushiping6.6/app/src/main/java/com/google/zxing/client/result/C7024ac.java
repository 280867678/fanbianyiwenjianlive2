package com.google.zxing.client.result;

import com.google.zxing.C7107k;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ac */
/* loaded from: classes4.dex */
public final class C7024ac extends AbstractC7050t {

    /* renamed from: b */
    private static final Pattern f23096b = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");

    /* renamed from: c */
    private static final Pattern f23097c = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* renamed from: d */
    private static final Pattern f23098d = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* renamed from: e */
    private static final Pattern f23099e = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    /* renamed from: a */
    public C7023ab mo46827b(C7107k kVar) {
        String c = m46846c(kVar);
        if (c.startsWith("URL:") || c.startsWith("URI:")) {
            return new C7023ab(c.substring(4).trim(), null);
        }
        String trim = c.trim();
        if (!m46981f(trim) || m46982a(trim)) {
            return null;
        }
        return new C7023ab(trim, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m46982a(String str) {
        return !f23096b.matcher(str).matches() || f23097c.matcher(str).find();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static boolean m46981f(String str) {
        if (str.contains(ConstantUtils.PLACEHOLDER_STR_ONE)) {
            return false;
        }
        Matcher matcher = f23098d.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f23099e.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }
}

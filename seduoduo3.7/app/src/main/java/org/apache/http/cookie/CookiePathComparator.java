package org.apache.http.cookie;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes3.dex */
public class CookiePathComparator implements Serializable, Comparator<Cookie> {

    /* renamed from: a */
    public static final CookiePathComparator f42927a = new CookiePathComparator();

    /* renamed from: a */
    public final String m1754a(Cookie cookie) {
        String F = cookie.mo897F();
        if (F == null) {
            F = "/";
        }
        if (F.endsWith("/")) {
            return F;
        }
        return F + '/';
    }

    /* renamed from: a */
    public int compare(Cookie cookie, Cookie cookie2) {
        String a = m1754a(cookie);
        String a2 = m1754a(cookie2);
        if (a.equals(a2)) {
            return 0;
        }
        if (a.startsWith(a2)) {
            return -1;
        }
        return a2.startsWith(a) ? 1 : 0;
    }
}

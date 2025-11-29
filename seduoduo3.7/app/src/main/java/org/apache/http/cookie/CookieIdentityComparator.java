package org.apache.http.cookie;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes3.dex */
public class CookieIdentityComparator implements Serializable, Comparator<Cookie> {
    /* renamed from: a */
    public int compare(Cookie cookie, Cookie cookie2) {
        int compareTo = cookie.getName().compareTo(cookie2.getName());
        if (compareTo == 0) {
            String d = cookie.mo888d();
            String str = "";
            if (d == null) {
                d = str;
            } else if (d.indexOf(46) == -1) {
                d = d + ".local";
            }
            String d2 = cookie2.mo888d();
            if (d2 != null) {
                if (d2.indexOf(46) == -1) {
                    str = d2 + ".local";
                } else {
                    str = d2;
                }
            }
            compareTo = d.compareToIgnoreCase(str);
        }
        if (compareTo != 0) {
            return compareTo;
        }
        String F = cookie.mo897F();
        if (F == null) {
            F = "/";
        }
        String F2 = cookie2.mo897F();
        if (F2 == null) {
            F2 = "/";
        }
        return F.compareTo(F2);
    }
}

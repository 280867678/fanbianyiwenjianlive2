package org.apache.http.cookie;

import java.util.Comparator;
import java.util.Date;
import org.apache.http.impl.cookie.BasicClientCookie;

/* loaded from: classes3.dex */
public class CookiePriorityComparator implements Comparator<Cookie> {

    /* renamed from: a */
    public static final CookiePriorityComparator f42928a = new CookiePriorityComparator();

    /* renamed from: a */
    public final int m1752a(Cookie cookie) {
        String F = cookie.mo897F();
        if (F != null) {
            return F.length();
        }
        return 1;
    }

    /* renamed from: a */
    public int compare(Cookie cookie, Cookie cookie2) {
        int a = m1752a(cookie2) - m1752a(cookie);
        if (a == 0 && (cookie instanceof BasicClientCookie) && (cookie2 instanceof BasicClientCookie)) {
            Date f = ((BasicClientCookie) cookie).m885f();
            Date f2 = ((BasicClientCookie) cookie2).m885f();
            if (!(f == null || f2 == null)) {
                return (int) (f.getTime() - f2.getTime());
            }
        }
        return a;
    }
}

package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public abstract class CookieSpecBase extends AbstractCookieSpec {
    public CookieSpecBase() {
    }

    /* renamed from: a */
    public static String m876a(CookieOrigin cookieOrigin) {
        return cookieOrigin.m1758a();
    }

    /* renamed from: b */
    public static String m875b(CookieOrigin cookieOrigin) {
        String b = cookieOrigin.m1757b();
        int lastIndexOf = b.lastIndexOf(47);
        if (lastIndexOf < 0) {
            return b;
        }
        if (lastIndexOf == 0) {
            lastIndexOf = 1;
        }
        return b.substring(0, lastIndexOf);
    }

    public CookieSpecBase(CommonCookieAttributeHandler... commonCookieAttributeHandlerArr) {
        super(commonCookieAttributeHandlerArr);
    }

    /* renamed from: a */
    public List<Cookie> mo857a(HeaderElement[] headerElementArr, CookieOrigin cookieOrigin) throws MalformedCookieException {
        ArrayList arrayList = new ArrayList(headerElementArr.length);
        for (HeaderElement headerElement : headerElementArr) {
            String name = headerElement.getName();
            String value = headerElement.getValue();
            if (name != null && !name.isEmpty()) {
                BasicClientCookie basicClientCookie = new BasicClientCookie(name, value);
                basicClientCookie.mo892b(m875b(cookieOrigin));
                basicClientCookie.mo895a(m876a(cookieOrigin));
                NameValuePair[] a = headerElement.mo726a();
                for (int length = a.length - 1; length >= 0; length--) {
                    NameValuePair nameValuePair = a[length];
                    String lowerCase = nameValuePair.getName().toLowerCase(Locale.ROOT);
                    basicClientCookie.m894a(lowerCase, nameValuePair.getValue());
                    CookieAttributeHandler a2 = m900a(lowerCase);
                    if (a2 != null) {
                        a2.mo852a(basicClientCookie, nameValuePair.getValue());
                    }
                }
                arrayList.add(basicClientCookie);
            }
        }
        return arrayList;
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: b */
    public boolean mo843b(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        for (CookieAttributeHandler cookieAttributeHandler : m899b()) {
            if (!cookieAttributeHandler.mo851b(cookie, cookieOrigin)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.http.cookie.CookieSpec
    /* renamed from: a */
    public void mo845a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        for (CookieAttributeHandler cookieAttributeHandler : m899b()) {
            cookieAttributeHandler.mo840a(cookie, cookieOrigin);
        }
    }
}

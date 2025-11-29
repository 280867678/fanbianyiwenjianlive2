package org.apache.http.impl.cookie;

import java.util.Locale;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RFC2109DomainHandler implements CommonCookieAttributeHandler {
    @Override // org.apache.http.cookie.CommonCookieAttributeHandler
    /* renamed from: a */
    public String mo853a() {
        return "domain";
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo852a(SetCookie setCookie, String str) throws MalformedCookieException {
        Args.m475a(setCookie, "Cookie");
        if (str == null) {
            throw new MalformedCookieException("Missing value for domain attribute");
        } else if (!str.trim().isEmpty()) {
            setCookie.mo895a(str);
        } else {
            throw new MalformedCookieException("Blank value for domain attribute");
        }
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: b */
    public boolean mo851b(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        String a = cookieOrigin.m1758a();
        String d = cookie.mo888d();
        if (d == null) {
            return false;
        }
        return a.equals(d) || (d.startsWith(".") && a.endsWith(d));
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        String a = cookieOrigin.m1758a();
        String d = cookie.mo888d();
        if (d == null) {
            throw new CookieRestrictionViolationException("Cookie domain may not be null");
        } else if (d.equals(a)) {
        } else {
            if (d.indexOf(46) == -1) {
                throw new CookieRestrictionViolationException("Domain attribute \"" + d + "\" does not match the host \"" + a + "\"");
            } else if (d.startsWith(".")) {
                int indexOf = d.indexOf(46, 1);
                if (indexOf < 0 || indexOf == d.length() - 1) {
                    throw new CookieRestrictionViolationException("Domain attribute \"" + d + "\" violates RFC 2109: domain must contain an embedded dot");
                }
                String lowerCase = a.toLowerCase(Locale.ROOT);
                if (!lowerCase.endsWith(d)) {
                    throw new CookieRestrictionViolationException("Illegal domain attribute \"" + d + "\". Domain of origin: \"" + lowerCase + "\"");
                } else if (lowerCase.substring(0, lowerCase.length() - d.length()).indexOf(46) != -1) {
                    throw new CookieRestrictionViolationException("Domain attribute \"" + d + "\" violates RFC 2109: host minus domain may not contain any dots");
                }
            } else {
                throw new CookieRestrictionViolationException("Domain attribute \"" + d + "\" violates RFC 2109: domain must start with a dot");
            }
        }
    }
}

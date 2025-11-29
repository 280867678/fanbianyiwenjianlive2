package org.apache.http.impl.cookie;

import java.util.Locale;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RFC2965DomainAttributeHandler implements CommonCookieAttributeHandler {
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
            String lowerCase = str.toLowerCase(Locale.ROOT);
            if (!str.startsWith(".")) {
                lowerCase = '.' + lowerCase;
            }
            setCookie.mo895a(lowerCase);
        } else {
            throw new MalformedCookieException("Blank value for domain attribute");
        }
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: b */
    public boolean mo851b(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        String lowerCase = cookieOrigin.m1758a().toLowerCase(Locale.ROOT);
        String d = cookie.mo888d();
        return m861a(lowerCase, d) && lowerCase.substring(0, lowerCase.length() - d.length()).indexOf(46) == -1;
    }

    /* renamed from: a */
    public boolean m861a(String str, String str2) {
        return str.equals(str2) || (str2.startsWith(".") && str.endsWith(str2));
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        String lowerCase = cookieOrigin.m1758a().toLowerCase(Locale.ROOT);
        if (cookie.mo888d() != null) {
            String lowerCase2 = cookie.mo888d().toLowerCase(Locale.ROOT);
            if (!(cookie instanceof ClientCookie) || !((ClientCookie) cookie).mo886e("domain")) {
                if (!cookie.mo888d().equals(lowerCase)) {
                    throw new CookieRestrictionViolationException("Illegal domain attribute: \"" + cookie.mo888d() + "\".Domain of origin: \"" + lowerCase + "\"");
                }
            } else if (lowerCase2.startsWith(".")) {
                int indexOf = lowerCase2.indexOf(46, 1);
                if ((indexOf < 0 || indexOf == lowerCase2.length() - 1) && !lowerCase2.equals(".local")) {
                    throw new CookieRestrictionViolationException("Domain attribute \"" + cookie.mo888d() + "\" violates RFC 2965: the value contains no embedded dots and the value is not .local");
                } else if (!m861a(lowerCase, lowerCase2)) {
                    throw new CookieRestrictionViolationException("Domain attribute \"" + cookie.mo888d() + "\" violates RFC 2965: effective host name does not domain-match domain attribute.");
                } else if (lowerCase.substring(0, lowerCase.length() - lowerCase2.length()).indexOf(46) != -1) {
                    throw new CookieRestrictionViolationException("Domain attribute \"" + cookie.mo888d() + "\" violates RFC 2965: effective host minus domain may not contain any dots");
                }
            } else {
                throw new CookieRestrictionViolationException("Domain attribute \"" + cookie.mo888d() + "\" violates RFC 2109: domain must start with a dot");
            }
        } else {
            throw new CookieRestrictionViolationException("Invalid cookie state: domain not specified");
        }
    }
}

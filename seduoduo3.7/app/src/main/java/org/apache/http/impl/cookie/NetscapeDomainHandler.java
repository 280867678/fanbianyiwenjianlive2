package org.apache.http.impl.cookie;

import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.util.Args;
import org.apache.http.util.TextUtils;

/* loaded from: classes3.dex */
public class NetscapeDomainHandler extends BasicDomainHandler {
    @Override // org.apache.http.impl.cookie.BasicDomainHandler, org.apache.http.cookie.CommonCookieAttributeHandler
    /* renamed from: a */
    public String mo853a() {
        return "domain";
    }

    @Override // org.apache.http.impl.cookie.BasicDomainHandler, org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo852a(SetCookie setCookie, String str) throws MalformedCookieException {
        Args.m475a(setCookie, "Cookie");
        if (!TextUtils.m426b(str)) {
            setCookie.mo895a(str);
            return;
        }
        throw new MalformedCookieException("Blank or null value for domain attribute");
    }

    @Override // org.apache.http.impl.cookie.BasicDomainHandler, org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: b */
    public boolean mo851b(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.m475a(cookie, "Cookie");
        Args.m475a(cookieOrigin, "Cookie origin");
        String a = cookieOrigin.m1758a();
        String d = cookie.mo888d();
        if (d == null) {
            return false;
        }
        return a.endsWith(d);
    }

    @Override // org.apache.http.impl.cookie.BasicDomainHandler, org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        String a = cookieOrigin.m1758a();
        String d = cookie.mo888d();
        if (!a.equals(d) && !BasicDomainHandler.m879a(d, a)) {
            throw new CookieRestrictionViolationException("Illegal domain attribute \"" + d + "\". Domain of origin: \"" + a + "\"");
        } else if (a.contains(".")) {
            int countTokens = new StringTokenizer(d, ".").countTokens();
            if (m870a(d)) {
                if (countTokens < 2) {
                    throw new CookieRestrictionViolationException("Domain attribute \"" + d + "\" violates the Netscape cookie specification for special domains");
                }
            } else if (countTokens < 3) {
                throw new CookieRestrictionViolationException("Domain attribute \"" + d + "\" violates the Netscape cookie specification");
            }
        }
    }

    /* renamed from: a */
    public static boolean m870a(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        return upperCase.endsWith(".COM") || upperCase.endsWith(".EDU") || upperCase.endsWith(".NET") || upperCase.endsWith(".GOV") || upperCase.endsWith(".MIL") || upperCase.endsWith(".ORG") || upperCase.endsWith(".INT");
    }
}

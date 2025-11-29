package org.apache.http.impl.cookie;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.CommonCookieAttributeHandler;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class PublicSuffixDomainFilter implements CommonCookieAttributeHandler {

    /* renamed from: a */
    public final CommonCookieAttributeHandler f43868a;

    /* renamed from: b */
    public final PublicSuffixMatcher f43869b;

    /* renamed from: c */
    public final Map<String, Boolean> f43870c = m866b();

    public PublicSuffixDomainFilter(CommonCookieAttributeHandler commonCookieAttributeHandler, PublicSuffixMatcher publicSuffixMatcher) {
        Args.m475a(commonCookieAttributeHandler, "Cookie handler");
        this.f43868a = commonCookieAttributeHandler;
        Args.m475a(publicSuffixMatcher, "Public suffix matcher");
        this.f43869b = publicSuffixMatcher;
    }

    /* renamed from: b */
    public static Map<String, Boolean> m866b() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(".localhost.", Boolean.TRUE);
        concurrentHashMap.put(".test.", Boolean.TRUE);
        concurrentHashMap.put(".local.", Boolean.TRUE);
        concurrentHashMap.put(".local", Boolean.TRUE);
        concurrentHashMap.put(".localdomain", Boolean.TRUE);
        return concurrentHashMap;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo852a(SetCookie setCookie, String str) throws MalformedCookieException {
        this.f43868a.mo852a(setCookie, str);
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        this.f43868a.mo840a(cookie, cookieOrigin);
    }

    @Override // org.apache.http.cookie.CommonCookieAttributeHandler
    /* renamed from: a */
    public String mo853a() {
        return this.f43868a.mo853a();
    }

    /* renamed from: a */
    public static CommonCookieAttributeHandler m867a(CommonCookieAttributeHandler commonCookieAttributeHandler, PublicSuffixMatcher publicSuffixMatcher) {
        Args.m475a(commonCookieAttributeHandler, "Cookie attribute handler");
        return publicSuffixMatcher != null ? new PublicSuffixDomainFilter(commonCookieAttributeHandler, publicSuffixMatcher) : commonCookieAttributeHandler;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: b */
    public boolean mo851b(Cookie cookie, CookieOrigin cookieOrigin) {
        String d = cookie.mo888d();
        if (d == null) {
            return false;
        }
        int indexOf = d.indexOf(46);
        if (indexOf >= 0) {
            if (!this.f43870c.containsKey(d.substring(indexOf)) && this.f43869b.m1768a(d)) {
                return false;
            }
        } else if (!d.equalsIgnoreCase(cookieOrigin.m1758a()) && this.f43869b.m1768a(d)) {
            return false;
        }
        return this.f43868a.mo851b(cookie, cookieOrigin);
    }
}

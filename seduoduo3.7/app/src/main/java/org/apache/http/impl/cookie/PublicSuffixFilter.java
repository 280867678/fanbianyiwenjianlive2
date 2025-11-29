package org.apache.http.impl.cookie;

import java.util.Collection;
import org.apache.http.conn.util.PublicSuffixMatcher;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

@Deprecated
/* loaded from: classes3.dex */
public class PublicSuffixFilter implements CookieAttributeHandler {

    /* renamed from: a */
    public final CookieAttributeHandler f43871a;

    /* renamed from: b */
    public Collection<String> f43872b;

    /* renamed from: c */
    public Collection<String> f43873c;

    /* renamed from: d */
    public PublicSuffixMatcher f43874d;

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo852a(SetCookie setCookie, String str) throws MalformedCookieException {
        this.f43871a.mo852a(setCookie, str);
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: b */
    public boolean mo851b(Cookie cookie, CookieOrigin cookieOrigin) {
        if (m865a(cookie)) {
            return false;
        }
        return this.f43871a.mo851b(cookie, cookieOrigin);
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    /* renamed from: a */
    public void mo840a(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        this.f43871a.mo840a(cookie, cookieOrigin);
    }

    /* renamed from: a */
    public final boolean m865a(Cookie cookie) {
        if (this.f43874d == null) {
            this.f43874d = new PublicSuffixMatcher(this.f43873c, this.f43872b);
        }
        return this.f43874d.m1768a(cookie.mo888d());
    }
}

package org.apache.http.cookie;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpRequest;
import org.apache.http.config.Lookup;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class CookieSpecRegistry implements Lookup<CookieSpecProvider> {

    /* renamed from: a */
    public final ConcurrentHashMap<String, CookieSpecFactory> f42929a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public void m1750a(String str, CookieSpecFactory cookieSpecFactory) {
        Args.m475a(str, "Name");
        Args.m475a(cookieSpecFactory, "Cookie spec factory");
        this.f42929a.put(str.toLowerCase(Locale.ENGLISH), cookieSpecFactory);
    }

    @Override // org.apache.http.config.Lookup
    public CookieSpecProvider lookup(final String str) {
        return new CookieSpecProvider() { // from class: org.apache.http.cookie.CookieSpecRegistry.1
            @Override // org.apache.http.cookie.CookieSpecProvider
            /* renamed from: a */
            public CookieSpec mo841a(HttpContext httpContext) {
                return CookieSpecRegistry.this.m1749a(str, ((HttpRequest) httpContext.getAttribute("http.request")).getParams());
            }
        };
    }

    /* renamed from: a */
    public CookieSpec m1749a(String str, HttpParams httpParams) throws IllegalStateException {
        Args.m475a(str, "Name");
        CookieSpecFactory cookieSpecFactory = this.f42929a.get(str.toLowerCase(Locale.ENGLISH));
        if (cookieSpecFactory != null) {
            return cookieSpecFactory.mo854a(httpParams);
        }
        throw new IllegalStateException("Unsupported cookie spec: " + str);
    }
}

package org.apache.http.auth;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpRequest;
import org.apache.http.config.Lookup;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class AuthSchemeRegistry implements Lookup<AuthSchemeProvider> {

    /* renamed from: a */
    public final ConcurrentHashMap<String, AuthSchemeFactory> f42585a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public void m2099a(String str, AuthSchemeFactory authSchemeFactory) {
        Args.m475a(str, "Name");
        Args.m475a(authSchemeFactory, "Authentication scheme factory");
        this.f42585a.put(str.toLowerCase(Locale.ENGLISH), authSchemeFactory);
    }

    @Override // org.apache.http.config.Lookup
    public AuthSchemeProvider lookup(final String str) {
        return new AuthSchemeProvider() { // from class: org.apache.http.auth.AuthSchemeRegistry.1
            @Override // org.apache.http.auth.AuthSchemeProvider
            /* renamed from: a */
            public AuthScheme mo1528a(HttpContext httpContext) {
                return AuthSchemeRegistry.this.m2098a(str, ((HttpRequest) httpContext.getAttribute("http.request")).getParams());
            }
        };
    }

    /* renamed from: a */
    public AuthScheme m2098a(String str, HttpParams httpParams) throws IllegalStateException {
        Args.m475a(str, "Name");
        AuthSchemeFactory authSchemeFactory = this.f42585a.get(str.toLowerCase(Locale.ENGLISH));
        if (authSchemeFactory != null) {
            return authSchemeFactory.mo1529a(httpParams);
        }
        throw new IllegalStateException("Unsupported authentication scheme: " + str);
    }
}

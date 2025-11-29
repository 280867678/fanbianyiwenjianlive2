package org.apache.http.impl.auth;

import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class NTLMSchemeFactory implements AuthSchemeFactory, AuthSchemeProvider {
    @Override // org.apache.http.auth.AuthSchemeFactory
    /* renamed from: a */
    public AuthScheme mo1529a(HttpParams httpParams) {
        return new NTLMScheme();
    }

    @Override // org.apache.http.auth.AuthSchemeProvider
    /* renamed from: a */
    public AuthScheme mo1528a(HttpContext httpContext) {
        return new NTLMScheme();
    }
}

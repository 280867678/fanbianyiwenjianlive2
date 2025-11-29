package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class BasicSchemeFactory implements AuthSchemeFactory, AuthSchemeProvider {

    /* renamed from: a */
    public final Charset f43079a;

    public BasicSchemeFactory(Charset charset) {
        this.f43079a = charset;
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    /* renamed from: a */
    public AuthScheme mo1529a(HttpParams httpParams) {
        return new BasicScheme();
    }

    @Override // org.apache.http.auth.AuthSchemeProvider
    /* renamed from: a */
    public AuthScheme mo1528a(HttpContext httpContext) {
        return new BasicScheme(this.f43079a);
    }

    public BasicSchemeFactory() {
        this(null);
    }
}

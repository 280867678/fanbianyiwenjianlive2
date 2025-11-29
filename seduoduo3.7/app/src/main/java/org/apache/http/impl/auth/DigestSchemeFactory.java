package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class DigestSchemeFactory implements AuthSchemeFactory, AuthSchemeProvider {

    /* renamed from: a */
    public final Charset f43087a;

    public DigestSchemeFactory(Charset charset) {
        this.f43087a = charset;
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    /* renamed from: a */
    public AuthScheme mo1529a(HttpParams httpParams) {
        return new DigestScheme();
    }

    @Override // org.apache.http.auth.AuthSchemeProvider
    /* renamed from: a */
    public AuthScheme mo1528a(HttpContext httpContext) {
        return new DigestScheme(this.f43087a);
    }

    public DigestSchemeFactory() {
        this(null);
    }
}

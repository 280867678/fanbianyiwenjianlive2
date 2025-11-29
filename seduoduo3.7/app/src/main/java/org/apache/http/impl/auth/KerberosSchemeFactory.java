package org.apache.http.impl.auth;

import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class KerberosSchemeFactory implements AuthSchemeFactory, AuthSchemeProvider {

    /* renamed from: a */
    public final boolean f43105a;

    /* renamed from: b */
    public final boolean f43106b;

    public KerberosSchemeFactory(boolean z, boolean z2) {
        this.f43105a = z;
        this.f43106b = z2;
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    /* renamed from: a */
    public AuthScheme mo1529a(HttpParams httpParams) {
        return new KerberosScheme(this.f43105a, this.f43106b);
    }

    @Override // org.apache.http.auth.AuthSchemeProvider
    /* renamed from: a */
    public AuthScheme mo1528a(HttpContext httpContext) {
        return new KerberosScheme(this.f43105a, this.f43106b);
    }

    public KerberosSchemeFactory() {
        this(true, true);
    }
}

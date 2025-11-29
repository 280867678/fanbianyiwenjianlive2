package org.apache.http.impl.auth;

import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class SPNegoSchemeFactory implements AuthSchemeFactory, AuthSchemeProvider {

    /* renamed from: a */
    public final boolean f43193a;

    /* renamed from: b */
    public final boolean f43194b;

    public SPNegoSchemeFactory(boolean z, boolean z2) {
        this.f43193a = z;
        this.f43194b = z2;
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    /* renamed from: a */
    public AuthScheme mo1529a(HttpParams httpParams) {
        return new SPNegoScheme(this.f43193a, this.f43194b);
    }

    @Override // org.apache.http.auth.AuthSchemeProvider
    /* renamed from: a */
    public AuthScheme mo1528a(HttpContext httpContext) {
        return new SPNegoScheme(this.f43193a, this.f43194b);
    }

    public SPNegoSchemeFactory() {
        this(true, true);
    }
}

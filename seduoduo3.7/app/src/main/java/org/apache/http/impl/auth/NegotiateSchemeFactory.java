package org.apache.http.impl.auth;

import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.params.HttpParams;

@Deprecated
/* loaded from: classes3.dex */
public class NegotiateSchemeFactory implements AuthSchemeFactory {

    /* renamed from: a */
    public final SpnegoTokenGenerator f43189a;

    /* renamed from: b */
    public final boolean f43190b;

    public NegotiateSchemeFactory(SpnegoTokenGenerator spnegoTokenGenerator, boolean z) {
        this.f43189a = spnegoTokenGenerator;
        this.f43190b = z;
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    /* renamed from: a */
    public AuthScheme mo1529a(HttpParams httpParams) {
        return new NegotiateScheme(this.f43189a, this.f43190b);
    }

    public NegotiateSchemeFactory() {
        this(null, false);
    }
}

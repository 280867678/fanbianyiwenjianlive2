package org.apache.http.impl.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.protocol.HttpContext;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.Oid;

/* loaded from: classes3.dex */
public class SPNegoScheme extends GGSSchemeBase {
    public SPNegoScheme(boolean z, boolean z2) {
        super(z, z2);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.ContextAwareAuthScheme
    /* renamed from: a */
    public Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        return super.mo1535a(credentials, httpRequest, httpContext);
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: c */
    public boolean mo1532c() {
        return true;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: d */
    public String mo1531d() {
        return null;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: e */
    public String mo1530e() {
        return "Negotiate";
    }

    public SPNegoScheme() {
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase
    /* renamed from: a */
    public byte[] mo1534a(byte[] bArr, String str) throws GSSException {
        return super.mo1534a(bArr, str);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase
    /* renamed from: a */
    public byte[] mo1533a(byte[] bArr, String str, Credentials credentials) throws GSSException {
        return m1648a(bArr, new Oid("1.3.6.1.5.5.2"), str, credentials);
    }
}

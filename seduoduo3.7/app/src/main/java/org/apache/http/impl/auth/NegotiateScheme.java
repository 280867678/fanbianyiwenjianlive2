package org.apache.http.impl.auth;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.protocol.HttpContext;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.Oid;

@Deprecated
/* loaded from: classes3.dex */
public class NegotiateScheme extends GGSSchemeBase {

    /* renamed from: h */
    public final Log f43187h;

    /* renamed from: i */
    public final SpnegoTokenGenerator f43188i;

    public NegotiateScheme(SpnegoTokenGenerator spnegoTokenGenerator, boolean z) {
        super(z);
        this.f43187h = LogFactory.m2191c(NegotiateScheme.class);
        this.f43188i = spnegoTokenGenerator;
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.auth.AuthScheme
    /* renamed from: a */
    public Header mo1541a(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException {
        return mo1535a(credentials, httpRequest, (HttpContext) null);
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

    @Override // org.apache.http.impl.auth.GGSSchemeBase, org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.ContextAwareAuthScheme
    /* renamed from: a */
    public Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        return super.mo1535a(credentials, httpRequest, httpContext);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase
    /* renamed from: a */
    public byte[] mo1534a(byte[] bArr, String str) throws GSSException {
        return super.mo1534a(bArr, str);
    }

    public NegotiateScheme() {
        this(null, false);
    }

    @Override // org.apache.http.impl.auth.GGSSchemeBase
    /* renamed from: a */
    public byte[] mo1533a(byte[] bArr, String str, Credentials credentials) throws GSSException {
        boolean z;
        SpnegoTokenGenerator spnegoTokenGenerator;
        try {
            bArr = m1648a(bArr, new Oid("1.3.6.1.5.5.2"), str, credentials);
            z = false;
        } catch (GSSException e) {
            if (e.getMajor() == 2) {
                this.f43187h.mo2143a("GSSException BAD_MECH, retry with Kerberos MECH");
                z = true;
            } else {
                throw e;
            }
        }
        if (!z) {
            return bArr;
        }
        this.f43187h.mo2143a("Using Kerberos MECH 1.2.840.113554.1.2.2");
        byte[] a = m1648a(bArr, new Oid("1.2.840.113554.1.2.2"), str, credentials);
        if (a == null || (spnegoTokenGenerator = this.f43188i) == null) {
            return a;
        }
        try {
            return spnegoTokenGenerator.m1527a(a);
        } catch (IOException e2) {
            this.f43187h.mo2142a(e2.getMessage(), e2);
            return a;
        }
    }
}

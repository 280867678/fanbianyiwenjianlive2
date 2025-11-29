package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.Consts;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.EncodingUtils;

/* loaded from: classes3.dex */
public class BasicScheme extends RFC2617Scheme {

    /* renamed from: d */
    public boolean f43078d;

    public BasicScheme(Charset charset) {
        super(charset);
        this.f43078d = false;
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.AuthScheme
    /* renamed from: a */
    public void mo1655a(Header header) throws MalformedChallengeException {
        super.mo1655a(header);
        this.f43078d = true;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: b */
    public boolean mo1542b() {
        return this.f43078d;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: c */
    public boolean mo1532c() {
        return false;
    }

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: e */
    public String mo1530e() {
        return "basic";
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase
    public String toString() {
        return "BASIC [complete=" + this.f43078d + "]";
    }

    public BasicScheme() {
        this(Consts.f42555b);
    }

    @Override // org.apache.http.auth.AuthScheme
    @Deprecated
    /* renamed from: a */
    public Header mo1541a(Credentials credentials, HttpRequest httpRequest) throws AuthenticationException {
        return mo1535a(credentials, httpRequest, new BasicHttpContext());
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.ContextAwareAuthScheme
    /* renamed from: a */
    public Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        Args.m475a(credentials, "Credentials");
        Args.m475a(httpRequest, "HTTP request");
        StringBuilder sb = new StringBuilder();
        sb.append(credentials.mo2077b().getName());
        sb.append(":");
        sb.append(credentials.getPassword() == null ? "null" : credentials.getPassword());
        byte[] c = new Base64(0).m2394c(EncodingUtils.m439a(sb.toString(), m1539a(httpRequest)));
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
        if (m1656f()) {
            charArrayBuffer.m450a("Proxy-Authorization");
        } else {
            charArrayBuffer.m450a("Authorization");
        }
        charArrayBuffer.m450a(": Basic ");
        charArrayBuffer.m447a(c, 0, c.length);
        return new BufferedHeader(charArrayBuffer);
    }
}

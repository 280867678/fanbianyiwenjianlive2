package org.apache.http.impl.auth;

import java.util.Locale;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.ContextAwareAuthScheme;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public abstract class AuthSchemeBase implements ContextAwareAuthScheme {

    /* renamed from: a */
    public ChallengeState f43077a;

    @Override // org.apache.http.auth.AuthScheme
    /* renamed from: a */
    public void mo1655a(Header header) throws MalformedChallengeException {
        int i;
        CharArrayBuffer charArrayBuffer;
        Args.m475a(header, "Header");
        String name = header.getName();
        if (name.equalsIgnoreCase("WWW-Authenticate")) {
            this.f43077a = ChallengeState.TARGET;
        } else if (name.equalsIgnoreCase("Proxy-Authenticate")) {
            this.f43077a = ChallengeState.PROXY;
        } else {
            throw new MalformedChallengeException("Unexpected header name: " + name);
        }
        if (header instanceof FormattedHeader) {
            FormattedHeader formattedHeader = (FormattedHeader) header;
            charArrayBuffer = formattedHeader.mo666m();
            i = formattedHeader.mo667d();
        } else {
            String value = header.getValue();
            if (value != null) {
                charArrayBuffer = new CharArrayBuffer(value.length());
                charArrayBuffer.m450a(value);
                i = 0;
            } else {
                throw new MalformedChallengeException("Header value is null");
            }
        }
        while (i < charArrayBuffer.length() && HTTP.m523a(charArrayBuffer.charAt(i))) {
            i++;
        }
        int i2 = i;
        while (i2 < charArrayBuffer.length() && !HTTP.m523a(charArrayBuffer.charAt(i2))) {
            i2++;
        }
        String a = charArrayBuffer.m452a(i, i2);
        if (a.equalsIgnoreCase(mo1530e())) {
            mo1538a(charArrayBuffer, i2, charArrayBuffer.length());
            return;
        }
        throw new MalformedChallengeException("Invalid scheme identifier: " + a);
    }

    /* renamed from: a */
    public abstract void mo1538a(CharArrayBuffer charArrayBuffer, int i, int i2) throws MalformedChallengeException;

    /* renamed from: f */
    public boolean m1656f() {
        ChallengeState challengeState = this.f43077a;
        return challengeState != null && challengeState == ChallengeState.PROXY;
    }

    public String toString() {
        String e = mo1530e();
        return e != null ? e.toUpperCase(Locale.ROOT) : super.toString();
    }

    @Override // org.apache.http.auth.ContextAwareAuthScheme
    /* renamed from: a */
    public Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        return mo1541a(credentials, httpRequest);
    }
}

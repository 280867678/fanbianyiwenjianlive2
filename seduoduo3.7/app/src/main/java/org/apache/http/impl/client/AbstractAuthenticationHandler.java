package org.apache.http.impl.client;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeRegistry;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.client.AuthenticationHandler;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Asserts;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractAuthenticationHandler implements AuthenticationHandler {

    /* renamed from: a */
    public static final List<String> f43220a = Collections.unmodifiableList(Arrays.asList("Negotiate", "NTLM", "Digest", "Basic"));

    /* renamed from: b */
    public final Log f43221b = LogFactory.m2191c(getClass());

    /* renamed from: a */
    public Map<String, Header> m1519a(Header[] headerArr) throws MalformedChallengeException {
        CharArrayBuffer charArrayBuffer;
        int i;
        HashMap hashMap = new HashMap(headerArr.length);
        for (Header header : headerArr) {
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
            hashMap.put(charArrayBuffer.m452a(i, i2).toLowerCase(Locale.ROOT), header);
        }
        return hashMap;
    }

    /* renamed from: c */
    public List<String> mo1472c(HttpResponse httpResponse, HttpContext httpContext) {
        return m1521a();
    }

    /* renamed from: a */
    public List<String> m1521a() {
        return f43220a;
    }

    @Override // org.apache.http.client.AuthenticationHandler
    /* renamed from: a */
    public AuthScheme mo1520a(Map<String, Header> map, HttpResponse httpResponse, HttpContext httpContext) throws AuthenticationException {
        AuthSchemeRegistry authSchemeRegistry = (AuthSchemeRegistry) httpContext.getAttribute("http.authscheme-registry");
        Asserts.m468a(authSchemeRegistry, "AuthScheme registry");
        List<String> c = mo1472c(httpResponse, httpContext);
        if (c == null) {
            c = f43220a;
        }
        if (this.f43221b.mo2133c()) {
            Log log = this.f43221b;
            log.mo2143a("Authentication schemes in the order of preference: " + c);
        }
        AuthScheme authScheme = null;
        for (String str : c) {
            if (map.get(str.toLowerCase(Locale.ENGLISH)) != null) {
                if (this.f43221b.mo2133c()) {
                    Log log2 = this.f43221b;
                    log2.mo2143a(str + " authentication scheme selected");
                }
                try {
                    authScheme = authSchemeRegistry.m2098a(str, httpResponse.getParams());
                    break;
                } catch (IllegalStateException unused) {
                    if (this.f43221b.mo2137b()) {
                        Log log3 = this.f43221b;
                        log3.mo2128d("Authentication scheme " + str + " not supported");
                    }
                }
            } else if (this.f43221b.mo2133c()) {
                Log log4 = this.f43221b;
                log4.mo2143a("Challenge for " + str + " authentication scheme not available");
            }
        }
        if (authScheme != null) {
            return authScheme;
        }
        throw new AuthenticationException("Unable to respond to any of these challenges: " + map);
    }
}

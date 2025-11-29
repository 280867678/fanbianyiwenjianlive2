package org.apache.http.impl.client;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthOption;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.client.AuthCache;
import org.apache.http.client.AuthenticationStrategy;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.config.Lookup;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public abstract class AuthenticationStrategyImpl implements AuthenticationStrategy {

    /* renamed from: a */
    public static final List<String> f43224a = Collections.unmodifiableList(Arrays.asList("Negotiate", "Kerberos", "NTLM", "CredSSP", "Digest", "Basic"));

    /* renamed from: b */
    public final Log f43225b = LogFactory.m2191c(getClass());

    /* renamed from: c */
    public final int f43226c;

    /* renamed from: d */
    public final String f43227d;

    public AuthenticationStrategyImpl(int i, String str) {
        this.f43226c = i;
        this.f43227d = str;
    }

    /* renamed from: a */
    public abstract Collection<String> mo1418a(RequestConfig requestConfig);

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: a */
    public Map<String, Header> mo1515a(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException {
        CharArrayBuffer charArrayBuffer;
        int i;
        Args.m475a(httpResponse, "HTTP response");
        Header[] a = httpResponse.mo740a(this.f43227d);
        HashMap hashMap = new HashMap(a.length);
        for (Header header : a) {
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

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: b */
    public boolean mo1512b(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) {
        Args.m475a(httpResponse, "HTTP response");
        return httpResponse.mo696f().mo679d() == this.f43226c;
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: b */
    public void mo1511b(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext) {
        Args.m475a(httpHost, "Host");
        Args.m475a(httpContext, "HTTP context");
        AuthCache f = HttpClientContext.m1981a(httpContext).m1978f();
        if (f != null) {
            if (this.f43225b.mo2133c()) {
                Log log = this.f43225b;
                log.mo2143a("Clearing cached auth scheme for " + httpHost);
            }
            f.mo1508b(httpHost);
        }
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: a */
    public Queue<AuthOption> mo1516a(Map<String, Header> map, HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException {
        Args.m475a(map, "Map of auth challenges");
        Args.m475a(httpHost, "Host");
        Args.m475a(httpResponse, "HTTP response");
        Args.m475a(httpContext, "HTTP context");
        HttpClientContext a = HttpClientContext.m1981a(httpContext);
        LinkedList linkedList = new LinkedList();
        Lookup<AuthSchemeProvider> g = a.m1977g();
        if (g == null) {
            this.f43225b.mo2143a("Auth scheme registry not set in the context");
            return linkedList;
        }
        CredentialsProvider l = a.m1972l();
        if (l == null) {
            this.f43225b.mo2143a("Credentials provider not set in the context");
            return linkedList;
        }
        Collection<String> a2 = mo1418a(a.m1968p());
        if (a2 == null) {
            a2 = f43224a;
        }
        if (this.f43225b.mo2133c()) {
            Log log = this.f43225b;
            log.mo2143a("Authentication schemes in the order of preference: " + a2);
        }
        for (String str : a2) {
            Header header = map.get(str.toLowerCase(Locale.ROOT));
            if (header != null) {
                AuthSchemeProvider lookup = g.lookup(str);
                if (lookup != null) {
                    AuthScheme a3 = lookup.mo1528a(httpContext);
                    a3.mo1655a(header);
                    Credentials a4 = l.mo1420a(new AuthScope(httpHost, a3.mo1531d(), a3.mo1530e()));
                    if (a4 != null) {
                        linkedList.add(new AuthOption(a3, a4));
                    }
                } else if (this.f43225b.mo2137b()) {
                    Log log2 = this.f43225b;
                    log2.mo2128d("Authentication scheme " + str + " not supported");
                }
            } else if (this.f43225b.mo2133c()) {
                Log log3 = this.f43225b;
                log3.mo2143a("Challenge for " + str + " authentication scheme not available");
            }
        }
        return linkedList;
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: a */
    public void mo1514a(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext) {
        Args.m475a(httpHost, "Host");
        Args.m475a(authScheme, "Auth scheme");
        Args.m475a(httpContext, "HTTP context");
        HttpClientContext a = HttpClientContext.m1981a(httpContext);
        if (m1513a(authScheme)) {
            AuthCache f = a.m1978f();
            if (f == null) {
                f = new BasicAuthCache();
                a.m1984a(f);
            }
            if (this.f43225b.mo2133c()) {
                Log log = this.f43225b;
                log.mo2143a("Caching '" + authScheme.mo1530e() + "' auth scheme for " + httpHost);
            }
            f.mo1509a(httpHost, authScheme);
        }
    }

    /* renamed from: a */
    public boolean m1513a(AuthScheme authScheme) {
        if (authScheme == null || !authScheme.mo1542b()) {
            return false;
        }
        return authScheme.mo1530e().equalsIgnoreCase("Basic");
    }
}

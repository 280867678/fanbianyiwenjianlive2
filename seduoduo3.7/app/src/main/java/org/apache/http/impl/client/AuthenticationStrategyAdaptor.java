package org.apache.http.impl.client;

import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthOption;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.client.AuthCache;
import org.apache.http.client.AuthenticationHandler;
import org.apache.http.client.AuthenticationStrategy;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class AuthenticationStrategyAdaptor implements AuthenticationStrategy {

    /* renamed from: a */
    public final Log f43222a = LogFactory.m2191c(AuthenticationStrategyAdaptor.class);

    /* renamed from: b */
    public final AuthenticationHandler f43223b;

    public AuthenticationStrategyAdaptor(AuthenticationHandler authenticationHandler) {
        this.f43223b = authenticationHandler;
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: a */
    public Map<String, Header> mo1515a(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException {
        return this.f43223b.mo1474a(httpResponse, httpContext);
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: b */
    public boolean mo1512b(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) {
        return this.f43223b.mo1473b(httpResponse, httpContext);
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: a */
    public Queue<AuthOption> mo1516a(Map<String, Header> map, HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException {
        Args.m475a(map, "Map of auth challenges");
        Args.m475a(httpHost, "Host");
        Args.m475a(httpResponse, "HTTP response");
        Args.m475a(httpContext, "HTTP context");
        LinkedList linkedList = new LinkedList();
        CredentialsProvider credentialsProvider = (CredentialsProvider) httpContext.getAttribute("http.auth.credentials-provider");
        if (credentialsProvider == null) {
            this.f43222a.mo2143a("Credentials provider not set in the context");
            return linkedList;
        }
        try {
            AuthScheme a = this.f43223b.mo1520a(map, httpResponse, httpContext);
            a.mo1655a(map.get(a.mo1530e().toLowerCase(Locale.ROOT)));
            Credentials a2 = credentialsProvider.mo1420a(new AuthScope(httpHost.m2113d(), httpHost.m2112e(), a.mo1531d(), a.mo1530e()));
            if (a2 != null) {
                linkedList.add(new AuthOption(a, a2));
            }
            return linkedList;
        } catch (AuthenticationException e) {
            if (this.f43222a.mo2137b()) {
                this.f43222a.mo2131c(e.getMessage(), e);
            }
            return linkedList;
        }
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: b */
    public void mo1511b(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext) {
        AuthCache authCache = (AuthCache) httpContext.getAttribute("http.auth.auth-cache");
        if (authCache != null) {
            if (this.f43222a.mo2133c()) {
                Log log = this.f43222a;
                log.mo2143a("Removing from cache '" + authScheme.mo1530e() + "' auth scheme for " + httpHost);
            }
            authCache.mo1508b(httpHost);
        }
    }

    @Override // org.apache.http.client.AuthenticationStrategy
    /* renamed from: a */
    public void mo1514a(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext) {
        AuthCache authCache = (AuthCache) httpContext.getAttribute("http.auth.auth-cache");
        if (m1517a(authScheme)) {
            if (authCache == null) {
                authCache = new BasicAuthCache();
                httpContext.mo488a("http.auth.auth-cache", authCache);
            }
            if (this.f43222a.mo2133c()) {
                Log log = this.f43222a;
                log.mo2143a("Caching '" + authScheme.mo1530e() + "' auth scheme for " + httpHost);
            }
            authCache.mo1509a(httpHost, authScheme);
        }
    }

    /* renamed from: a */
    public final boolean m1517a(AuthScheme authScheme) {
        if (authScheme == null || !authScheme.mo1542b()) {
            return false;
        }
        return authScheme.mo1530e().equalsIgnoreCase("Basic");
    }

    /* renamed from: a */
    public AuthenticationHandler m1518a() {
        return this.f43223b;
    }
}

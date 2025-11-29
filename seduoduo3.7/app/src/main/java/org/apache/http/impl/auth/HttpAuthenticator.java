package org.apache.http.impl.auth;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthOption;
import org.apache.http.auth.AuthProtocolState;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ContextAwareAuthScheme;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.client.AuthenticationStrategy;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public class HttpAuthenticator {

    /* renamed from: a */
    public final Log f43100a;

    /* renamed from: org.apache.http.impl.auth.HttpAuthenticator$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C53151 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43101a = new int[AuthProtocolState.values().length];

        static {
            try {
                f43101a[AuthProtocolState.CHALLENGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43101a[AuthProtocolState.HANDSHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43101a[AuthProtocolState.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43101a[AuthProtocolState.FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43101a[AuthProtocolState.UNCHALLENGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public HttpAuthenticator(Log log) {
        this.f43100a = log == null ? LogFactory.m2191c(getClass()) : log;
    }

    /* renamed from: a */
    public boolean m1646a(HttpHost httpHost, HttpResponse httpResponse, AuthenticationStrategy authenticationStrategy, AuthState authState, HttpContext httpContext) {
        Queue<AuthOption> a;
        try {
            if (this.f43100a.mo2133c()) {
                Log log = this.f43100a;
                log.mo2143a(httpHost.m2110g() + " requested authentication");
            }
            Map<String, Header> a2 = authenticationStrategy.mo1515a(httpHost, httpResponse, httpContext);
            if (a2.isEmpty()) {
                this.f43100a.mo2143a("Response contains no authentication challenges");
                return false;
            }
            AuthScheme b = authState.m2088b();
            int i = C53151.f43101a[authState.m2086d().ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    authState.m2084f();
                } else if (i == 4) {
                    return false;
                } else {
                    if (i != 5) {
                    }
                }
                a = authenticationStrategy.mo1516a(a2, httpHost, httpResponse, httpContext);
                if (a != null || a.isEmpty()) {
                    return false;
                }
                if (this.f43100a.mo2133c()) {
                    Log log2 = this.f43100a;
                    log2.mo2143a("Selected authentication options: " + a);
                }
                authState.m2090a(AuthProtocolState.CHALLENGED);
                authState.m2091a(a);
                return true;
            } else if (b == null) {
                this.f43100a.mo2143a("Auth scheme is null");
                authenticationStrategy.mo1511b(httpHost, (AuthScheme) null, httpContext);
                authState.m2084f();
                authState.m2090a(AuthProtocolState.FAILURE);
                return false;
            }
            if (b != null) {
                Header header = a2.get(b.mo1530e().toLowerCase(Locale.ROOT));
                if (header != null) {
                    this.f43100a.mo2143a("Authorization challenge processed");
                    b.mo1655a(header);
                    if (b.mo1542b()) {
                        this.f43100a.mo2143a("Authentication failed");
                        authenticationStrategy.mo1511b(httpHost, authState.m2088b(), httpContext);
                        authState.m2084f();
                        authState.m2090a(AuthProtocolState.FAILURE);
                        return false;
                    }
                    authState.m2090a(AuthProtocolState.HANDSHAKE);
                    return true;
                }
                authState.m2084f();
            }
            a = authenticationStrategy.mo1516a(a2, httpHost, httpResponse, httpContext);
            if (a != null) {
            }
            return false;
        } catch (MalformedChallengeException e) {
            if (this.f43100a.mo2137b()) {
                Log log3 = this.f43100a;
                log3.mo2128d("Malformed challenge: " + e.getMessage());
            }
            authState.m2084f();
            return false;
        }
    }

    /* renamed from: b */
    public boolean m1642b(HttpHost httpHost, HttpResponse httpResponse, AuthenticationStrategy authenticationStrategy, AuthState authState, HttpContext httpContext) {
        if (authenticationStrategy.mo1512b(httpHost, httpResponse, httpContext)) {
            this.f43100a.mo2143a("Authentication required");
            if (authState.m2086d() == AuthProtocolState.SUCCESS) {
                authenticationStrategy.mo1511b(httpHost, authState.m2088b(), httpContext);
            }
            return true;
        }
        int i = C53151.f43101a[authState.m2086d().ordinal()];
        if (i == 1 || i == 2) {
            this.f43100a.mo2143a("Authentication succeeded");
            authState.m2090a(AuthProtocolState.SUCCESS);
            authenticationStrategy.mo1514a(httpHost, authState.m2088b(), httpContext);
            return false;
        } else if (i == 3) {
            return false;
        } else {
            authState.m2090a(AuthProtocolState.UNCHALLENGED);
            return false;
        }
    }

    public HttpAuthenticator() {
        this(null);
    }

    /* renamed from: a */
    public void m1645a(HttpRequest httpRequest, AuthState authState, HttpContext httpContext) throws HttpException, IOException {
        AuthScheme b = authState.m2088b();
        Credentials c = authState.m2087c();
        int i = C53151.f43101a[authState.m2086d().ordinal()];
        if (i == 1) {
            Queue<AuthOption> a = authState.m2092a();
            if (a != null) {
                while (!a.isEmpty()) {
                    AuthOption remove = a.remove();
                    AuthScheme a2 = remove.m2101a();
                    Credentials b2 = remove.m2100b();
                    authState.m2089a(a2, b2);
                    if (this.f43100a.mo2133c()) {
                        Log log = this.f43100a;
                        log.mo2143a("Generating response to an authentication challenge using " + a2.mo1530e() + " scheme");
                    }
                    try {
                        httpRequest.mo738a(m1643a(a2, b2, httpRequest, httpContext));
                        return;
                    } catch (AuthenticationException e) {
                        if (this.f43100a.mo2137b()) {
                            Log log2 = this.f43100a;
                            log2.mo2128d(a2 + " authentication error: " + e.getMessage());
                        }
                    }
                }
                return;
            }
            m1644a(b);
        } else if (i == 3) {
            m1644a(b);
            if (b.mo1532c()) {
                return;
            }
        } else if (i == 4) {
            return;
        }
        if (b != null) {
            try {
                httpRequest.mo738a(m1643a(b, c, httpRequest, httpContext));
            } catch (AuthenticationException e2) {
                if (this.f43100a.mo2125f()) {
                    Log log3 = this.f43100a;
                    log3.mo2132c(b + " authentication error: " + e2.getMessage());
                }
            }
        }
    }

    /* renamed from: a */
    public final void m1644a(AuthScheme authScheme) {
        Asserts.m468a(authScheme, "Auth scheme");
    }

    /* renamed from: a */
    public final Header m1643a(AuthScheme authScheme, Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        return authScheme instanceof ContextAwareAuthScheme ? ((ContextAwareAuthScheme) authScheme).mo1535a(credentials, httpRequest, httpContext) : authScheme.mo1541a(credentials, httpRequest);
    }
}

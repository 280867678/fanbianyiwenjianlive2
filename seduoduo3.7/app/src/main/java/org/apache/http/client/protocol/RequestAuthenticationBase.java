package org.apache.http.client.protocol;

import java.util.Queue;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.auth.AuthOption;
import org.apache.http.auth.AuthProtocolState;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ContextAwareAuthScheme;
import org.apache.http.auth.Credentials;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public abstract class RequestAuthenticationBase implements HttpRequestInterceptor {

    /* renamed from: a */
    public final Log f42736a = LogFactory.m2191c(getClass());

    /* renamed from: org.apache.http.client.protocol.RequestAuthenticationBase$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C53061 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42737a = new int[AuthProtocolState.values().length];

        static {
            try {
                f42737a[AuthProtocolState.FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42737a[AuthProtocolState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42737a[AuthProtocolState.CHALLENGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public void m1962a(AuthState authState, HttpRequest httpRequest, HttpContext httpContext) {
        AuthScheme b = authState.m2088b();
        Credentials c = authState.m2087c();
        int i = C53061.f42737a[authState.m2086d().ordinal()];
        if (i != 1) {
            if (i == 2) {
                m1964a(b);
                if (b.mo1532c()) {
                    return;
                }
            } else if (i == 3) {
                Queue<AuthOption> a = authState.m2092a();
                if (a != null) {
                    while (!a.isEmpty()) {
                        AuthOption remove = a.remove();
                        AuthScheme a2 = remove.m2101a();
                        Credentials b2 = remove.m2100b();
                        authState.m2089a(a2, b2);
                        if (this.f42736a.mo2133c()) {
                            Log log = this.f42736a;
                            log.mo2143a("Generating response to an authentication challenge using " + a2.mo1530e() + " scheme");
                        }
                        try {
                            httpRequest.mo738a(m1963a(a2, b2, httpRequest, httpContext));
                            return;
                        } catch (AuthenticationException e) {
                            if (this.f42736a.mo2137b()) {
                                Log log2 = this.f42736a;
                                log2.mo2128d(a2 + " authentication error: " + e.getMessage());
                            }
                        }
                    }
                    return;
                }
                m1964a(b);
            }
            if (b != null) {
                try {
                    httpRequest.mo738a(m1963a(b, c, httpRequest, httpContext));
                } catch (AuthenticationException e2) {
                    if (this.f42736a.mo2125f()) {
                        Log log3 = this.f42736a;
                        log3.mo2132c(b + " authentication error: " + e2.getMessage());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m1964a(AuthScheme authScheme) {
        Asserts.m468a(authScheme, "Auth scheme");
    }

    /* renamed from: a */
    public final Header m1963a(AuthScheme authScheme, Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException {
        Asserts.m468a(authScheme, "Auth scheme");
        if (authScheme instanceof ContextAwareAuthScheme) {
            return ((ContextAwareAuthScheme) authScheme).mo1535a(credentials, httpRequest, httpContext);
        }
        return authScheme.mo1541a(credentials, httpRequest);
    }
}

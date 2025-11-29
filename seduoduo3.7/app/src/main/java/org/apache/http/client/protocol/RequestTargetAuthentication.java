package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthState;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class RequestTargetAuthentication extends RequestAuthenticationBase {
    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpContext, "HTTP context");
        if (!httpRequest.mo702h().getMethod().equalsIgnoreCase("CONNECT") && !httpRequest.mo729d("Authorization")) {
            AuthState authState = (AuthState) httpContext.getAttribute("http.auth.target-scope");
            if (authState == null) {
                this.f42736a.mo2143a("Target auth state not set in the context");
                return;
            }
            if (this.f42736a.mo2133c()) {
                Log log = this.f42736a;
                log.mo2143a("Target auth state: " + authState.m2086d());
            }
            m1962a(authState, httpRequest, httpContext);
        }
    }
}

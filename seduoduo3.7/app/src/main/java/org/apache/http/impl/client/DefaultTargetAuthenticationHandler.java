package org.apache.http.impl.client;

import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultTargetAuthenticationHandler extends AbstractAuthenticationHandler {
    @Override // org.apache.http.client.AuthenticationHandler
    /* renamed from: a */
    public Map<String, Header> mo1474a(HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException {
        Args.m475a(httpResponse, "HTTP response");
        return m1519a(httpResponse.mo740a("WWW-Authenticate"));
    }

    @Override // org.apache.http.client.AuthenticationHandler
    /* renamed from: b */
    public boolean mo1473b(HttpResponse httpResponse, HttpContext httpContext) {
        Args.m475a(httpResponse, "HTTP response");
        return httpResponse.mo696f().mo679d() == 401;
    }

    @Override // org.apache.http.impl.client.AbstractAuthenticationHandler
    /* renamed from: c */
    public List<String> mo1472c(HttpResponse httpResponse, HttpContext httpContext) {
        List<String> list = (List) httpResponse.getParams().getParameter("http.auth.target-scheme-pref");
        return list != null ? list : super.mo1472c(httpResponse, httpContext);
    }
}

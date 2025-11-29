package org.apache.http.client;

import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public interface AuthenticationHandler {
    /* renamed from: a */
    Map<String, Header> mo1474a(HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException;

    /* renamed from: a */
    AuthScheme mo1520a(Map<String, Header> map, HttpResponse httpResponse, HttpContext httpContext) throws AuthenticationException;

    /* renamed from: b */
    boolean mo1473b(HttpResponse httpResponse, HttpContext httpContext);
}

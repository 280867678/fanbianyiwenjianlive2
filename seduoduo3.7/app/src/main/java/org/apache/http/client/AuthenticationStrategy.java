package org.apache.http.client;

import java.util.Map;
import java.util.Queue;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthOption;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public interface AuthenticationStrategy {
    /* renamed from: a */
    Map<String, Header> mo1515a(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException;

    /* renamed from: a */
    Queue<AuthOption> mo1516a(Map<String, Header> map, HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) throws MalformedChallengeException;

    /* renamed from: a */
    void mo1514a(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext);

    /* renamed from: b */
    void mo1511b(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext);

    /* renamed from: b */
    boolean mo1512b(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext);
}

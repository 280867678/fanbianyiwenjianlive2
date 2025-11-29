package org.apache.http.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public interface ContextAwareAuthScheme extends AuthScheme {
    /* renamed from: a */
    Header mo1535a(Credentials credentials, HttpRequest httpRequest, HttpContext httpContext) throws AuthenticationException;
}

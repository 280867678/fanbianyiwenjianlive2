package org.apache.http.impl.client;

import org.apache.http.client.UserTokenHandler;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class NoopUserTokenHandler implements UserTokenHandler {

    /* renamed from: a */
    public static final NoopUserTokenHandler f43382a = new NoopUserTokenHandler();

    @Override // org.apache.http.client.UserTokenHandler
    /* renamed from: a */
    public Object mo1440a(HttpContext httpContext) {
        return null;
    }
}

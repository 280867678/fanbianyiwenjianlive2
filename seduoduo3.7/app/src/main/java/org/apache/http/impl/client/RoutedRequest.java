package org.apache.http.impl.client;

import org.apache.http.conn.routing.HttpRoute;

@Deprecated
/* loaded from: classes3.dex */
public class RoutedRequest {

    /* renamed from: a */
    public final RequestWrapper f43401a;

    /* renamed from: b */
    public final HttpRoute f43402b;

    public RoutedRequest(RequestWrapper requestWrapper, HttpRoute httpRoute) {
        this.f43401a = requestWrapper;
        this.f43402b = httpRoute;
    }

    /* renamed from: a */
    public final RequestWrapper m1427a() {
        return this.f43401a;
    }

    /* renamed from: b */
    public final HttpRoute m1426b() {
        return this.f43402b;
    }
}

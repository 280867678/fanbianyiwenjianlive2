package org.apache.http.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public interface HttpClientConnectionManager {
    /* renamed from: a */
    ConnectionRequest mo998a(HttpRoute httpRoute, Object obj);

    /* renamed from: a */
    void mo1009a();

    /* renamed from: a */
    void mo1006a(HttpClientConnection httpClientConnection, Object obj, long j, TimeUnit timeUnit);

    /* renamed from: a */
    void mo1005a(HttpClientConnection httpClientConnection, HttpRoute httpRoute, int i, HttpContext httpContext) throws IOException;

    /* renamed from: a */
    void mo1004a(HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpContext httpContext) throws IOException;

    /* renamed from: b */
    void mo994b(long j, TimeUnit timeUnit);

    /* renamed from: b */
    void mo993b(HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpContext httpContext) throws IOException;

    void shutdown();
}

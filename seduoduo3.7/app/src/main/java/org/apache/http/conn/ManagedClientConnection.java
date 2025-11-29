package org.apache.http.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public interface ManagedClientConnection extends HttpRoutedConnection, ManagedHttpClientConnection, ConnectionReleaseTrigger {
    /* renamed from: B */
    void mo1042B();

    /* renamed from: a */
    void mo1038a(long j, TimeUnit timeUnit);

    /* renamed from: a */
    void mo1037a(Object obj);

    /* renamed from: a */
    void mo1035a(HttpHost httpHost, boolean z, HttpParams httpParams) throws IOException;

    /* renamed from: a */
    void mo1033a(HttpRoute httpRoute, HttpContext httpContext, HttpParams httpParams) throws IOException;

    /* renamed from: a */
    void mo1032a(HttpContext httpContext, HttpParams httpParams) throws IOException;

    /* renamed from: a */
    void mo1031a(boolean z, HttpParams httpParams) throws IOException;

    /* renamed from: y */
    void mo1022y();

    @Override // org.apache.http.conn.HttpRoutedConnection
    /* renamed from: z */
    HttpRoute mo1021z();
}

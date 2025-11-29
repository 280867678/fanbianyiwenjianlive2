package org.apache.http.conn;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.SchemeRegistry;

@Deprecated
/* loaded from: classes3.dex */
public interface ClientConnectionManager {
    /* renamed from: a */
    ClientConnectionRequest mo911a(HttpRoute httpRoute, Object obj);

    /* renamed from: a */
    SchemeRegistry mo914a();

    /* renamed from: a */
    void mo912a(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit);

    void shutdown();
}

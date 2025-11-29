package org.apache.http.conn;

import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes3.dex */
public interface ClientConnectionRequest {
    /* renamed from: a */
    ManagedClientConnection mo906a(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException;

    /* renamed from: a */
    void mo907a();
}

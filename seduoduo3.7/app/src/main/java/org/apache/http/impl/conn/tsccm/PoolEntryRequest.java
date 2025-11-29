package org.apache.http.impl.conn.tsccm;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ConnectionPoolTimeoutException;

@Deprecated
/* loaded from: classes3.dex */
public interface PoolEntryRequest {
    /* renamed from: a */
    BasicPoolEntry mo929a(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException;

    /* renamed from: a */
    void mo930a();
}

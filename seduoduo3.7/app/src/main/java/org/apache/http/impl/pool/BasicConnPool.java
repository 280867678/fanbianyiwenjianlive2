package org.apache.http.impl.pool;

import java.util.concurrent.atomic.AtomicLong;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpHost;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.config.SocketConfig;
import org.apache.http.pool.AbstractConnPool;

/* loaded from: classes3.dex */
public class BasicConnPool extends AbstractConnPool<HttpHost, HttpClientConnection, BasicPoolEntry> {

    /* renamed from: m */
    public static final AtomicLong f44061m = new AtomicLong();

    public BasicConnPool() {
        super(new BasicConnFactory(SocketConfig.f42807a, ConnectionConfig.f42787a), 2, 20);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public BasicPoolEntry mo600a(HttpHost httpHost, HttpClientConnection httpClientConnection) {
        return new BasicPoolEntry(Long.toString(f44061m.getAndIncrement()), httpHost, httpClientConnection);
    }

    /* renamed from: a */
    public boolean mo580d(BasicPoolEntry basicPoolEntry) {
        return !basicPoolEntry.m570b().isStale();
    }
}

package org.apache.http.impl.client;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.client.HttpClient;

/* loaded from: classes3.dex */
public class FutureRequestExecutionService implements Closeable {

    /* renamed from: a */
    public final HttpClient f43293a;

    /* renamed from: b */
    public final ExecutorService f43294b;

    /* renamed from: c */
    public final AtomicBoolean f43295c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f43295c.set(true);
        this.f43294b.shutdownNow();
        HttpClient httpClient = this.f43293a;
        if (httpClient instanceof Closeable) {
            ((Closeable) httpClient).close();
        }
    }
}

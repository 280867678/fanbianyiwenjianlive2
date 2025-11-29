package org.apache.http.impl.client;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.concurrent.FutureCallback;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class HttpRequestTaskCallable<V> implements Callable<V> {

    /* renamed from: a */
    public final HttpUriRequest f43353a;

    /* renamed from: b */
    public final HttpClient f43354b;

    /* renamed from: c */
    public final AtomicBoolean f43355c;

    /* renamed from: d */
    public long f43356d;

    /* renamed from: e */
    public long f43357e;

    /* renamed from: f */
    public final HttpContext f43358f;

    /* renamed from: g */
    public final ResponseHandler<V> f43359g;

    /* renamed from: h */
    public final FutureCallback<V> f43360h;

    /* renamed from: i */
    public final FutureRequestExecutionMetrics f43361i;

    /* renamed from: a */
    public void m1452a() {
        this.f43355c.set(true);
        FutureCallback<V> futureCallback = this.f43360h;
        if (futureCallback != null) {
            futureCallback.m1889b();
        }
    }

    @Override // java.util.concurrent.Callable
    public V call() throws Exception {
        if (!this.f43355c.get()) {
            try {
                this.f43361i.m1469a().incrementAndGet();
                this.f43356d = System.currentTimeMillis();
                try {
                    this.f43361i.m1466d().decrementAndGet();
                    V v = (V) this.f43354b.execute(this.f43353a, (ResponseHandler<? extends Object>) this.f43359g, this.f43358f);
                    this.f43357e = System.currentTimeMillis();
                    this.f43361i.m1465e().m1462a(this.f43356d);
                    if (this.f43360h != null) {
                        this.f43360h.m1890a((FutureCallback<V>) v);
                    }
                    return v;
                } catch (Exception e) {
                    this.f43361i.m1468b().m1462a(this.f43356d);
                    this.f43357e = System.currentTimeMillis();
                    if (this.f43360h != null) {
                        this.f43360h.m1891a(e);
                    }
                    throw e;
                }
            } finally {
                this.f43361i.m1467c().m1462a(this.f43356d);
                this.f43361i.m1464f().m1462a(this.f43356d);
                this.f43361i.m1469a().decrementAndGet();
            }
        } else {
            throw new IllegalStateException("call has been cancelled for request " + this.f43353a.mo1433j());
        }
    }
}

package org.apache.http.impl.client;

import org.apache.http.HttpResponse;
import org.apache.http.client.ServiceUnavailableRetryStrategy;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultServiceUnavailableRetryStrategy implements ServiceUnavailableRetryStrategy {

    /* renamed from: a */
    public final int f43280a;

    /* renamed from: b */
    public final long f43281b;

    public DefaultServiceUnavailableRetryStrategy(int i, int i2) {
        Args.m471b(i, "Max retries");
        Args.m471b(i2, "Retry interval");
        this.f43280a = i;
        this.f43281b = i2;
    }

    @Override // org.apache.http.client.ServiceUnavailableRetryStrategy
    /* renamed from: a */
    public boolean mo1475a(HttpResponse httpResponse, int i, HttpContext httpContext) {
        return i <= this.f43280a && httpResponse.mo696f().mo679d() == 503;
    }

    @Override // org.apache.http.client.ServiceUnavailableRetryStrategy
    /* renamed from: a */
    public long mo1476a() {
        return this.f43281b;
    }

    public DefaultServiceUnavailableRetryStrategy() {
        this(1, 1000);
    }
}

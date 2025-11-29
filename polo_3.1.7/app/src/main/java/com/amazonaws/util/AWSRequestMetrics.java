package com.amazonaws.util;

import e.a.p.e;
import e.a.p.g;
import e.a.w.n;

@Deprecated
/* loaded from: classes.dex */
public class AWSRequestMetrics {

    /* renamed from: a  reason: collision with root package name */
    public final n f147a;

    /* loaded from: classes.dex */
    public enum Field implements g {
        AWSErrorCode,
        AWSRequestID,
        BytesProcessed,
        ClientExecuteTime,
        CredentialsRequestTime,
        Exception,
        HttpRequestTime,
        RedirectLocation,
        RequestMarshallTime,
        RequestSigningTime,
        ResponseProcessingTime,
        RequestCount,
        RetryCount,
        HttpClientRetryCount,
        HttpClientSendRequestTime,
        HttpClientReceiveResponseTime,
        HttpClientPoolAvailableCount,
        HttpClientPoolLeasedCount,
        HttpClientPoolPendingCount,
        RetryPauseTime,
        ServiceEndpoint,
        ServiceName,
        StatusCode
    }

    public AWSRequestMetrics() {
        this.f147a = n.i();
    }

    public final n a() {
        return this.f147a;
    }

    public void a(e eVar) {
    }

    public void a(e eVar, long j) {
    }

    public void a(e eVar, Object obj) {
    }

    public void b() {
    }

    public void b(e eVar) {
    }

    public void c(e eVar) {
    }

    public AWSRequestMetrics(n nVar) {
        this.f147a = nVar;
    }
}

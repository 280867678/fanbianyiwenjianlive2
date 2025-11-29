package com.amazonaws.util;

import p067e.p068a.p076p.MetricType;
import p067e.p068a.p076p.RequestMetricType;
import p067e.p068a.p097w.TimingInfo;

@Deprecated
/* loaded from: classes.dex */
public class AWSRequestMetrics {

    /* renamed from: a */
    public final TimingInfo f305a;

    /* loaded from: classes.dex */
    public enum Field implements RequestMetricType {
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
        this.f305a = TimingInfo.m10456i();
    }

    /* renamed from: a */
    public final TimingInfo m21375a() {
        return this.f305a;
    }

    /* renamed from: a */
    public void mo10523a(MetricType eVar) {
    }

    /* renamed from: a */
    public void mo10522a(MetricType eVar, long j) {
    }

    /* renamed from: a */
    public void mo10521a(MetricType eVar, Object obj) {
    }

    /* renamed from: b */
    public void mo10516b() {
    }

    /* renamed from: b */
    public void mo10515b(MetricType eVar) {
    }

    /* renamed from: c */
    public void mo10513c(MetricType eVar) {
    }

    public AWSRequestMetrics(TimingInfo nVar) {
        this.f305a = nVar;
    }
}

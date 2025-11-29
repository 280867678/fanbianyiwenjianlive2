package com.amazonaws.util;

import com.amazonaws.metrics.MetricType;
import com.amazonaws.metrics.RequestMetricType;
import java.util.Collections;
import java.util.List;

@Deprecated
/* loaded from: classes2.dex */
public class AWSRequestMetrics {

    /* renamed from: a */
    protected final TimingInfo f9102a;

    /* loaded from: classes2.dex */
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

    /* renamed from: a */
    public void mo62015a(MetricType metricType) {
    }

    /* renamed from: a */
    public void mo62014a(MetricType metricType, long j) {
    }

    /* renamed from: a */
    public void mo62013a(MetricType metricType, Object obj) {
    }

    /* renamed from: a */
    public void mo62011a(String str) {
    }

    /* renamed from: a */
    public void mo62010a(String str, long j) {
    }

    /* renamed from: a */
    public void mo62009a(String str, Object obj) {
    }

    /* renamed from: b */
    public void mo62007b(MetricType metricType) {
    }

    /* renamed from: b */
    public void mo62006b(String str) {
    }

    /* renamed from: b */
    public boolean mo62008b() {
        return false;
    }

    /* renamed from: c */
    public void mo62005c() {
    }

    /* renamed from: c */
    public void mo62004c(MetricType metricType) {
    }

    /* renamed from: c */
    public void mo62003c(String str) {
    }

    public AWSRequestMetrics() {
        this.f9102a = TimingInfo.m61886a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AWSRequestMetrics(TimingInfo timingInfo) {
        this.f9102a = timingInfo;
    }

    /* renamed from: a */
    public final TimingInfo m62016a() {
        return this.f9102a;
    }

    /* renamed from: d */
    public List<Object> mo62001d(String str) {
        return Collections.emptyList();
    }

    /* renamed from: d */
    public List<Object> mo62002d(MetricType metricType) {
        return Collections.emptyList();
    }
}

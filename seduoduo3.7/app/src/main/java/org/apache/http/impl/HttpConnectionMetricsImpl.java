package org.apache.http.impl;

import org.apache.http.HttpConnectionMetrics;
import org.apache.http.p396io.HttpTransportMetrics;

/* loaded from: classes3.dex */
public class HttpConnectionMetricsImpl implements HttpConnectionMetrics {

    /* renamed from: a */
    public final HttpTransportMetrics f43068a;

    /* renamed from: b */
    public final HttpTransportMetrics f43069b;

    /* renamed from: c */
    public long f43070c = 0;

    /* renamed from: d */
    public long f43071d = 0;

    public HttpConnectionMetricsImpl(HttpTransportMetrics httpTransportMetrics, HttpTransportMetrics httpTransportMetrics2) {
        this.f43068a = httpTransportMetrics;
        this.f43069b = httpTransportMetrics2;
    }

    /* renamed from: a */
    public void m1664a() {
        this.f43070c++;
    }

    /* renamed from: b */
    public void m1663b() {
        this.f43071d++;
    }
}

package com.amazonaws.metrics;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.TimingInfo;

/* loaded from: classes2.dex */
public class ServiceLatencyProvider {

    /* renamed from: a */
    private final long f6458a = System.nanoTime();

    /* renamed from: b */
    private long f6459b = this.f6458a;

    /* renamed from: c */
    private final ServiceMetricType f6460c;

    public ServiceLatencyProvider(ServiceMetricType serviceMetricType) {
        this.f6460c = serviceMetricType;
    }

    /* renamed from: a */
    public ServiceMetricType m65807a() {
        return this.f6460c;
    }

    /* renamed from: b */
    public ServiceLatencyProvider m65806b() {
        if (this.f6459b == this.f6458a) {
            this.f6459b = System.nanoTime();
            return this;
        }
        throw new IllegalStateException();
    }

    /* renamed from: c */
    public double m65805c() {
        if (this.f6459b == this.f6458a) {
            LogFactory.m65837a(getClass()).mo65850b("Likely to be a missing invocation of endTiming().");
        }
        return TimingInfo.m61879b(this.f6458a, this.f6459b);
    }

    /* renamed from: d */
    public String m65804d() {
        return super.toString();
    }

    public String toString() {
        return String.format("providerId=%s, serviceMetricType=%s, startNano=%d, endNano=%d", m65804d(), this.f6460c, Long.valueOf(this.f6458a), Long.valueOf(this.f6459b));
    }
}

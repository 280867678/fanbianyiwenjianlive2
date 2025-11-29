package com.amazonaws.metrics;

/* loaded from: classes2.dex */
public class SimpleServiceMetricType extends SimpleMetricType implements ServiceMetricType {

    /* renamed from: e */
    private final String f6466e;

    /* renamed from: f */
    private final String f6467f;

    public SimpleServiceMetricType(String str, String str2) {
        this.f6466e = str;
        this.f6467f = str2;
    }

    @Override // com.amazonaws.metrics.SimpleMetricType, com.amazonaws.metrics.MetricType
    public String name() {
        return this.f6466e;
    }

    @Override // com.amazonaws.metrics.ServiceMetricType
    public String getServiceName() {
        return this.f6467f;
    }
}

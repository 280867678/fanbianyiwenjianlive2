package com.amazonaws.metrics;

/* loaded from: classes2.dex */
public class SimpleThroughputMetricType extends SimpleServiceMetricType implements ThroughputMetricType {

    /* renamed from: e */
    private final ServiceMetricType f6468e;

    public SimpleThroughputMetricType(String str, String str2, String str3) {
        super(str, str2);
        this.f6468e = new SimpleServiceMetricType(str3, str2);
    }

    @Override // com.amazonaws.metrics.ThroughputMetricType
    /* renamed from: a */
    public ServiceMetricType mo62964a() {
        return this.f6468e;
    }
}

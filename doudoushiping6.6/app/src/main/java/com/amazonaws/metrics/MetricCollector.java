package com.amazonaws.metrics;

/* loaded from: classes2.dex */
public abstract class MetricCollector {

    /* renamed from: a */
    public static final MetricCollector f6453a = new MetricCollector() { // from class: com.amazonaws.metrics.MetricCollector.1
        @Override // com.amazonaws.metrics.MetricCollector
        /* renamed from: a */
        public boolean mo65818a() {
            return true;
        }

        @Override // com.amazonaws.metrics.MetricCollector
        /* renamed from: b */
        public boolean mo65817b() {
            return true;
        }

        @Override // com.amazonaws.metrics.MetricCollector
        /* renamed from: c */
        public boolean mo65816c() {
            return false;
        }

        @Override // com.amazonaws.metrics.MetricCollector
        /* renamed from: d */
        public RequestMetricCollector mo65815d() {
            return RequestMetricCollector.f6457a;
        }

        @Override // com.amazonaws.metrics.MetricCollector
        /* renamed from: e */
        public ServiceMetricCollector mo65814e() {
            return ServiceMetricCollector.f6461a;
        }
    };

    /* loaded from: classes2.dex */
    public interface Factory {
        /* renamed from: a */
        MetricCollector m65813a();
    }

    /* renamed from: a */
    public abstract boolean mo65818a();

    /* renamed from: b */
    public abstract boolean mo65817b();

    /* renamed from: c */
    public abstract boolean mo65816c();

    /* renamed from: d */
    public abstract RequestMetricCollector mo65815d();

    /* renamed from: e */
    public abstract ServiceMetricCollector mo65814e();
}

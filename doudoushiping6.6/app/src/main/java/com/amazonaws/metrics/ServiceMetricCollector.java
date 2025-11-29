package com.amazonaws.metrics;

/* loaded from: classes2.dex */
public abstract class ServiceMetricCollector {

    /* renamed from: a */
    public static final ServiceMetricCollector f6461a = new ServiceMetricCollector() { // from class: com.amazonaws.metrics.ServiceMetricCollector.1
        @Override // com.amazonaws.metrics.ServiceMetricCollector
        /* renamed from: a */
        public void mo65802a(ByteThroughputProvider byteThroughputProvider) {
        }

        @Override // com.amazonaws.metrics.ServiceMetricCollector
        /* renamed from: a */
        public void mo65801a(ServiceLatencyProvider serviceLatencyProvider) {
        }

        @Override // com.amazonaws.metrics.ServiceMetricCollector
        /* renamed from: a */
        public boolean mo65803a() {
            return false;
        }
    };

    /* loaded from: classes2.dex */
    public interface Factory {
        /* renamed from: a */
        ServiceMetricCollector m65800a();
    }

    /* renamed from: a */
    public abstract void mo65802a(ByteThroughputProvider byteThroughputProvider);

    /* renamed from: a */
    public abstract void mo65801a(ServiceLatencyProvider serviceLatencyProvider);

    /* renamed from: a */
    public boolean mo65803a() {
        return true;
    }
}

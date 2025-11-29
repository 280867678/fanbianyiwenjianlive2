package com.amazonaws.metrics;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class ByteThroughputHelper extends ByteThroughputProvider {

    /* renamed from: a */
    private static final int f6449a = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteThroughputHelper(ThroughputMetricType throughputMetricType) {
        super(throughputMetricType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public long m65826a() {
        if (TimeUnit.NANOSECONDS.toSeconds(m65821e()) > 10) {
            m65825b();
        }
        return System.nanoTime();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m65825b() {
        if (m65822d() > 0) {
            AwsSdkMetrics.getServiceMetricCollector().mo65802a(this);
            m65819g();
        }
    }

    @Override // com.amazonaws.metrics.ByteThroughputProvider
    /* renamed from: a */
    public void mo65824a(int i, long j) {
        super.mo65824a(i, j);
    }
}

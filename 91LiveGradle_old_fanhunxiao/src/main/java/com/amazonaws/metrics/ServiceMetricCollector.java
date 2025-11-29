package com.amazonaws.metrics;

public abstract class ServiceMetricCollector {
    public static final ServiceMetricCollector NONE = new ServiceMetricCollector() {
        /* class com.amazonaws.metrics.ServiceMetricCollector.C10631 */

        @Override // com.amazonaws.metrics.ServiceMetricCollector
        public void collectByteThroughput(ByteThroughputProvider byteThroughputProvider) {
        }
    };

    public abstract void collectByteThroughput(ByteThroughputProvider byteThroughputProvider);
}

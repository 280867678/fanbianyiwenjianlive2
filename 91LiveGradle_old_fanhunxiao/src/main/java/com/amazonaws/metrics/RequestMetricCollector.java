package com.amazonaws.metrics;

import com.amazonaws.Request;
import com.amazonaws.Response;

public abstract class RequestMetricCollector {
    public static final RequestMetricCollector NONE = new RequestMetricCollector() {
        /* class com.amazonaws.metrics.RequestMetricCollector.C10621 */

        @Override // com.amazonaws.metrics.RequestMetricCollector
        public void collectMetrics(Request<?> request, Response<?> response) {
        }

        @Override // com.amazonaws.metrics.RequestMetricCollector
        public boolean isEnabled() {
            return false;
        }
    };

    public abstract void collectMetrics(Request<?> request, Response<?> response);

    public abstract boolean isEnabled();
}

package com.amazonaws.metrics;

import com.amazonaws.Request;
import com.amazonaws.Response;

/* loaded from: classes2.dex */
public abstract class RequestMetricCollector {

    /* renamed from: a */
    public static final RequestMetricCollector f6457a = new RequestMetricCollector() { // from class: com.amazonaws.metrics.RequestMetricCollector.1
        @Override // com.amazonaws.metrics.RequestMetricCollector
        /* renamed from: a */
        public void mo65809a(Request<?> request, Response<?> response) {
        }

        @Override // com.amazonaws.metrics.RequestMetricCollector
        /* renamed from: a */
        public boolean mo65810a() {
            return false;
        }
    };

    /* loaded from: classes2.dex */
    public interface Factory {
        /* renamed from: a */
        RequestMetricCollector m65808a();
    }

    /* renamed from: a */
    public abstract void mo65809a(Request<?> request, Response<?> response);

    /* renamed from: a */
    public boolean mo65810a() {
        return true;
    }
}

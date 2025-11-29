package com.amazonaws.services.p092s3.metrics;

import com.amazonaws.metrics.ServiceMetricType;
import com.amazonaws.metrics.SimpleMetricType;
import com.amazonaws.metrics.ThroughputMetricType;
import com.amazonaws.services.p092s3.internal.Constants;

/* renamed from: com.amazonaws.services.s3.metrics.S3ServiceMetric */
/* loaded from: classes2.dex */
public class S3ServiceMetric extends SimpleMetricType implements ServiceMetricType {

    /* renamed from: e */
    static final String f8586e = "S3";

    /* renamed from: f */
    public static final S3ThroughputMetric f8587f = new S3ThroughputMetric(m62965b(ServiceMetricType.f6464c)) { // from class: com.amazonaws.services.s3.metrics.S3ServiceMetric.1
        @Override // com.amazonaws.metrics.ThroughputMetricType
        /* renamed from: a */
        public ServiceMetricType mo62964a() {
            return f8588g;
        }
    };

    /* renamed from: g */
    public static final S3ServiceMetric f8588g = new S3ServiceMetric(m62965b(ServiceMetricType.f6465d));

    /* renamed from: h */
    public static final S3ThroughputMetric f8589h = new S3ThroughputMetric(m62965b(ServiceMetricType.f6462a)) { // from class: com.amazonaws.services.s3.metrics.S3ServiceMetric.2
        @Override // com.amazonaws.metrics.ThroughputMetricType
        /* renamed from: a */
        public ServiceMetricType mo62964a() {
            return f8590i;
        }
    };

    /* renamed from: i */
    public static final S3ServiceMetric f8590i = new S3ServiceMetric(m62965b(ServiceMetricType.f6463b));

    /* renamed from: j */
    private static final S3ServiceMetric[] f8591j = {f8587f, f8588g, f8589h, f8590i};

    /* renamed from: k */
    private final String f8592k;

    @Override // com.amazonaws.metrics.ServiceMetricType
    public String getServiceName() {
        return Constants.f8356i;
    }

    /* renamed from: b */
    private static final String m62965b(String str) {
        return f8586e + str;
    }

    private S3ServiceMetric(String str) {
        this.f8592k = str;
    }

    @Override // com.amazonaws.metrics.SimpleMetricType, com.amazonaws.metrics.MetricType
    public String name() {
        return this.f8592k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.amazonaws.services.s3.metrics.S3ServiceMetric$S3ThroughputMetric */
    /* loaded from: classes2.dex */
    public static abstract class S3ThroughputMetric extends S3ServiceMetric implements ThroughputMetricType {
        private S3ThroughputMetric(String str) {
            super(str);
        }
    }

    /* renamed from: b */
    public static S3ServiceMetric[] m62966b() {
        return (S3ServiceMetric[]) f8591j.clone();
    }

    /* renamed from: a */
    public static S3ServiceMetric m62967a(String str) {
        S3ServiceMetric[] b;
        for (S3ServiceMetric s3ServiceMetric : m62966b()) {
            if (s3ServiceMetric.name().equals(str)) {
                return s3ServiceMetric;
            }
        }
        throw new IllegalArgumentException("No S3ServiceMetric defined for the name " + str);
    }
}

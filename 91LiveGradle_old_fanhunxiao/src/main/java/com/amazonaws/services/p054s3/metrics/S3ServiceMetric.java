package com.amazonaws.services.p054s3.metrics;

import com.amazonaws.metrics.ServiceMetricType;
import com.amazonaws.metrics.SimpleMetricType;
import com.amazonaws.metrics.ThroughputMetricType;

/* renamed from: com.amazonaws.services.s3.metrics.S3ServiceMetric */
public class S3ServiceMetric extends SimpleMetricType implements ServiceMetricType {
    public static final S3ThroughputMetric S3_DOWLOAD_THROUGHPUT = new S3ThroughputMetric(metricName("DownloadThroughput")) {
        /* class com.amazonaws.services.p054s3.metrics.S3ServiceMetric.C10801 */
    };
    public static final S3ServiceMetric S3_DOWNLOAD_BYTE_COUNT = new S3ServiceMetric(metricName("DownloadByteCount"));
    public static final S3ServiceMetric S3_UPLOAD_BYTE_COUNT = new S3ServiceMetric(metricName("UploadByteCount"));
    public static final S3ThroughputMetric S3_UPLOAD_THROUGHPUT = new S3ThroughputMetric(metricName("UploadThroughput")) {
        /* class com.amazonaws.services.p054s3.metrics.S3ServiceMetric.C10812 */
    };
    private static final S3ServiceMetric[] VALUES = {S3_DOWLOAD_THROUGHPUT, S3_DOWNLOAD_BYTE_COUNT, S3_UPLOAD_THROUGHPUT, S3_UPLOAD_BYTE_COUNT};
    private final String name;

    private static final String metricName(String str) {
        return "S3" + str;
    }

    private S3ServiceMetric(String str) {
        this.name = str;
    }

    @Override // com.amazonaws.metrics.MetricType, com.amazonaws.metrics.SimpleMetricType
    public String name() {
        return this.name;
    }

    /* access modifiers changed from: private */
    /* renamed from: com.amazonaws.services.s3.metrics.S3ServiceMetric$S3ThroughputMetric */
    public static abstract class S3ThroughputMetric extends S3ServiceMetric implements ThroughputMetricType {
        private S3ThroughputMetric(String str) {
            super(str);
        }
    }

    public static S3ServiceMetric[] values() {
        return (S3ServiceMetric[]) VALUES.clone();
    }
}

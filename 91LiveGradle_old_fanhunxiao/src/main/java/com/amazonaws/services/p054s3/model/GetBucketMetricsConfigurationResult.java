package com.amazonaws.services.p054s3.model;

import com.amazonaws.services.p054s3.model.metrics.MetricsConfiguration;
import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.GetBucketMetricsConfigurationResult */
public class GetBucketMetricsConfigurationResult implements Serializable {
    private MetricsConfiguration metricsConfiguration;

    public MetricsConfiguration getMetricsConfiguration() {
        return this.metricsConfiguration;
    }

    public void setMetricsConfiguration(MetricsConfiguration metricsConfiguration2) {
        this.metricsConfiguration = metricsConfiguration2;
    }

    public GetBucketMetricsConfigurationResult withMetricsConfiguration(MetricsConfiguration metricsConfiguration2) {
        setMetricsConfiguration(metricsConfiguration2);
        return this;
    }
}

package com.amazonaws.services.s3.model.metrics;

/* loaded from: classes.dex */
public interface MetricsPredicateVisitor {
    void a(MetricsAndOperator metricsAndOperator);

    void a(MetricsPrefixPredicate metricsPrefixPredicate);

    void a(MetricsTagPredicate metricsTagPredicate);
}

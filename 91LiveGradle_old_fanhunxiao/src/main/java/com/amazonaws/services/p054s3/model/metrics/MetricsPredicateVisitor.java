package com.amazonaws.services.p054s3.model.metrics;

/* renamed from: com.amazonaws.services.s3.model.metrics.MetricsPredicateVisitor */
public interface MetricsPredicateVisitor {
    void visit(MetricsAndOperator metricsAndOperator);

    void visit(MetricsPrefixPredicate metricsPrefixPredicate);

    void visit(MetricsTagPredicate metricsTagPredicate);
}

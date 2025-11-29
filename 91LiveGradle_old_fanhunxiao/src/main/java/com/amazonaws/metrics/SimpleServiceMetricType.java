package com.amazonaws.metrics;

public class SimpleServiceMetricType extends SimpleMetricType implements ServiceMetricType {
    private final String name;

    public SimpleServiceMetricType(String str, String str2) {
        this.name = str;
    }

    @Override // com.amazonaws.metrics.MetricType, com.amazonaws.metrics.SimpleMetricType
    public String name() {
        return this.name;
    }
}

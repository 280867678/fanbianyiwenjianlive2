package com.amazonaws.services.p054s3.model.analytics;

import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.analytics.AnalyticsNAryOperator */
abstract class AnalyticsNAryOperator extends AnalyticsFilterPredicate {
    private final List<AnalyticsFilterPredicate> operands;

    public AnalyticsNAryOperator(List<AnalyticsFilterPredicate> list) {
        this.operands = list;
    }

    public List<AnalyticsFilterPredicate> getOperands() {
        return this.operands;
    }
}

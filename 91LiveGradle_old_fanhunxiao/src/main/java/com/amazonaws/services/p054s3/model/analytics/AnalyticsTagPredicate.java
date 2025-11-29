package com.amazonaws.services.p054s3.model.analytics;

import com.amazonaws.services.p054s3.model.Tag;

/* renamed from: com.amazonaws.services.s3.model.analytics.AnalyticsTagPredicate */
public final class AnalyticsTagPredicate extends AnalyticsFilterPredicate {
    private final Tag tag;

    public AnalyticsTagPredicate(Tag tag2) {
        this.tag = tag2;
    }

    public Tag getTag() {
        return this.tag;
    }

    @Override // com.amazonaws.services.p054s3.model.analytics.AnalyticsFilterPredicate
    public void accept(AnalyticsPredicateVisitor analyticsPredicateVisitor) {
        analyticsPredicateVisitor.visit(this);
    }
}

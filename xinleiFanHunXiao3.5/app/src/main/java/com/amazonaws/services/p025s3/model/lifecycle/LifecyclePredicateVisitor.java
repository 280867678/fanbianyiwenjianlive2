package com.amazonaws.services.p025s3.model.lifecycle;

/* renamed from: com.amazonaws.services.s3.model.lifecycle.LifecyclePredicateVisitor */
/* loaded from: classes7.dex */
public interface LifecyclePredicateVisitor {
    void visit(LifecycleAndOperator lifecycleAndOperator);

    void visit(LifecyclePrefixPredicate lifecyclePrefixPredicate);

    void visit(LifecycleTagPredicate lifecycleTagPredicate);
}

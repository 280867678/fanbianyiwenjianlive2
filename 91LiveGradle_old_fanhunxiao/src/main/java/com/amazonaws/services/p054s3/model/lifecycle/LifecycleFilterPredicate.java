package com.amazonaws.services.p054s3.model.lifecycle;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.lifecycle.LifecycleFilterPredicate */
public abstract class LifecycleFilterPredicate implements Serializable {
    public abstract void accept(LifecyclePredicateVisitor lifecyclePredicateVisitor);
}

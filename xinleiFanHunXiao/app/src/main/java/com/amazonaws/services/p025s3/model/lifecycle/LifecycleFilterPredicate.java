package com.amazonaws.services.p025s3.model.lifecycle;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.lifecycle.LifecycleFilterPredicate */
/* loaded from: classes6.dex */
public abstract class LifecycleFilterPredicate implements Serializable {
    public abstract void accept(LifecyclePredicateVisitor lifecyclePredicateVisitor);
}

package io.reactivex.internal.operators.flowable;

/* loaded from: classes2.dex */
public enum FlowableInternalHelper$RequestMax implements fs<tw> {
    INSTANCE;

    public void accept(tw twVar) throws Exception {
        twVar.request(Long.MAX_VALUE);
    }
}

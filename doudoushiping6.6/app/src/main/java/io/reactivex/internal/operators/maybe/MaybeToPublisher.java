package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18587w;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20359b;

/* loaded from: classes.dex */
public enum MaybeToPublisher implements AbstractC17774h<AbstractC18587w<Object>, AbstractC20359b<Object>> {
    INSTANCE;

    public static <T> AbstractC17774h<AbstractC18587w<T>, AbstractC20359b<T>> instance() {
        return INSTANCE;
    }

    public AbstractC20359b<Object> apply(AbstractC18587w<Object> wVar) throws Exception {
        return new MaybeToFlowable(wVar);
    }
}

package io.reactivex.flowables;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;

/* loaded from: classes2.dex */
public abstract class GroupedFlowable<K, T> extends Flowable<T> {

    /* renamed from: b */
    public final K f35564b;

    public GroupedFlowable(@Nullable K k) {
        this.f35564b = k;
    }
}

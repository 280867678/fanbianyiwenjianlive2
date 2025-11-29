package io.reactivex.observables;

import io.reactivex.Observable;
import io.reactivex.annotations.Nullable;

/* loaded from: classes2.dex */
public abstract class GroupedObservable<K, T> extends Observable<T> {

    /* renamed from: a */
    public final K f39839a;

    public GroupedObservable(@Nullable K k) {
        this.f39839a = k;
    }
}

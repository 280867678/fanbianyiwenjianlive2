package io.reactivex;

import io.reactivex.annotations.NonNull;

/* loaded from: classes11.dex */
public interface FlowableConverter<T, R> {
    @NonNull
    R apply(@NonNull Flowable<T> flowable);
}

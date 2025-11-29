package io.reactivex;

import io.reactivex.annotations.NonNull;

/* loaded from: classes11.dex */
public interface MaybeConverter<T, R> {
    @NonNull
    R apply(@NonNull Maybe<T> maybe);
}

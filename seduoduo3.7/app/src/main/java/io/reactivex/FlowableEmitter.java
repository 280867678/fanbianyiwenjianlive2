package io.reactivex;

import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public interface FlowableEmitter<T> extends Emitter<T> {
    /* renamed from: a */
    void mo5478a(@Nullable Disposable disposable);

    boolean isCancelled();
}

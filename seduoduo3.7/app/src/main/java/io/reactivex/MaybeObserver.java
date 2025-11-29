package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public interface MaybeObserver<T> {
    /* renamed from: a */
    void mo4502a(@NonNull Disposable disposable);

    /* renamed from: a */
    void mo4500a(@NonNull Throwable th);

    /* renamed from: c */
    void mo4497c();

    /* renamed from: c */
    void mo4496c(@NonNull T t);
}

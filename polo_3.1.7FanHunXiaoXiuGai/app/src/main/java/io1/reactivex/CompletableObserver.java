package io1.reactivex;

import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b */
/* loaded from: classes2.dex */
public interface CompletableObserver {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(Disposable bVar);
}

package io1.reactivex;

/* renamed from: f.a.e */
/* loaded from: classes2.dex */
public interface Emitter<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);
}

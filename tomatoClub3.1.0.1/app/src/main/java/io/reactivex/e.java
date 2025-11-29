package io.reactivex;

/* compiled from: Emitter.java */
/* loaded from: classes2.dex */
public interface e<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);
}

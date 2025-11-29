package org.p551b;

/* renamed from: org.b.c */
/* loaded from: classes3.dex */
public interface AbstractC20360c<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(AbstractC20361d dVar);
}

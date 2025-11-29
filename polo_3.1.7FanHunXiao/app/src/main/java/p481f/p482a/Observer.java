package p481f.p482a;

import p481f.p482a.p507y.Disposable;

/* renamed from: f.a.r */
/* loaded from: classes2.dex */
public interface Observer<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(Disposable bVar);
}

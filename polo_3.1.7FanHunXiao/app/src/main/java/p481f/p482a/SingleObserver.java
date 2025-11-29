package p481f.p482a;

import p481f.p482a.p507y.Disposable;

/* renamed from: f.a.u */
/* loaded from: classes2.dex */
public interface SingleObserver<T> {
    void onError(Throwable th);

    void onSubscribe(Disposable bVar);

    void onSuccess(T t);
}

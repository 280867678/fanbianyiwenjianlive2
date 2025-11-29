package f.a;

import f.a.y.b;

/* compiled from: Observer.java */
/* loaded from: classes2.dex */
public interface r<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(b bVar);
}

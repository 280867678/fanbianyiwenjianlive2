package f.a;

import f.a.y.b;

/* compiled from: SingleObserver.java */
/* loaded from: classes2.dex */
public interface u<T> {
    void onError(Throwable th);

    void onSubscribe(b bVar);

    void onSuccess(T t);
}

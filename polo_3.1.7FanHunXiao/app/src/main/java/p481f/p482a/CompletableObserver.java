package p481f.p482a;

import p481f.p482a.p507y.Disposable;

/* renamed from: f.a.b */
/* loaded from: classes2.dex */
public interface CompletableObserver {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(Disposable bVar);
}

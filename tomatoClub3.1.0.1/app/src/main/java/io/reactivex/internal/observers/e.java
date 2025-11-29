package io.reactivex.internal.observers;

/* compiled from: BlockingLastObserver.java */
/* loaded from: classes2.dex */
public final class e<T> extends c<T> {
    @Override // io.reactivex.u
    public void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }

    @Override // io.reactivex.u
    public void onNext(T t) {
        this.a = t;
    }
}

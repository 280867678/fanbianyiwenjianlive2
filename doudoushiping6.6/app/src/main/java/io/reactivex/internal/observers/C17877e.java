package io.reactivex.internal.observers;

/* renamed from: io.reactivex.internal.observers.e */
/* loaded from: classes2.dex */
public final class C17877e<T> extends AbstractC17875c<T> {
    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        this.f56514a = t;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        this.f56514a = null;
        this.f56515b = th;
        countDown();
    }
}

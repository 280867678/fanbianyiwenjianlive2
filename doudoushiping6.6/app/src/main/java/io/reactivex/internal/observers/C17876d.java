package io.reactivex.internal.observers;

/* renamed from: io.reactivex.internal.observers.d */
/* loaded from: classes2.dex */
public final class C17876d<T> extends AbstractC17875c<T> {
    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (this.f56514a == null) {
            this.f56514a = t;
            this.f56516c.dispose();
            countDown();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        if (this.f56514a == null) {
            this.f56515b = th;
        }
        countDown();
    }
}

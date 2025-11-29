package io.reactivex.internal.subscribers;

/* renamed from: io.reactivex.internal.subscribers.e */
/* loaded from: classes3.dex */
public final class C18510e<T> extends AbstractC18508c<T> {
    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        this.f58920a = t;
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        this.f58920a = null;
        this.f58921b = th;
        countDown();
    }
}

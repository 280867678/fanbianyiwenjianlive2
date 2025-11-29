package io.reactivex.internal.observers;

/* loaded from: classes2.dex */
public final class BlockingLastObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        this.f35624a = t;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        this.f35624a = null;
        this.f35625b = th;
        countDown();
    }
}

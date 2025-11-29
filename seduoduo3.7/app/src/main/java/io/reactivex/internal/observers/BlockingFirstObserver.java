package io.reactivex.internal.observers;

/* loaded from: classes2.dex */
public final class BlockingFirstObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (this.f35624a == null) {
            this.f35624a = t;
            this.f35626c.mo124a();
            countDown();
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        if (this.f35624a == null) {
            this.f35625b = th;
        }
        countDown();
    }
}

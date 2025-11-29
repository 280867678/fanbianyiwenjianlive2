package e.t.a.f;

import f.a.d0.a;

/* compiled from: FileDownLoadObserver.java */
/* loaded from: classes2.dex */
public abstract class j<T> extends a<T> {
    public abstract void a(T t);

    public abstract void a(Throwable th);

    @Override // f.a.r
    public void onComplete() {
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        a(th);
    }

    @Override // f.a.r
    public void onNext(T t) {
        a((j<T>) t);
    }
}

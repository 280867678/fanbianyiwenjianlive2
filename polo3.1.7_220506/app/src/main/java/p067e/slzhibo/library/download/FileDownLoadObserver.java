package p067e.slzhibo.library.download;

import io1.reactivex.p499d0.DefaultObserver;

/* renamed from: e.t.a.f.j */
/* loaded from: classes2.dex */
public abstract class FileDownLoadObserver<T> extends DefaultObserver<T> {
    /* renamed from: a */
    public abstract void mo4377a(T t);

    /* renamed from: a */
    public abstract void mo4376a(Throwable th);

    @Override // p481f.p482a.Observer
    public void onComplete() {
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        mo4376a(th);
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        mo4377a((FileDownLoadObserver<T>) t);
    }
}
